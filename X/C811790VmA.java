package X;

import Y.ACListenerS103S0300000_19;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.bridge.PhoneNumInputDialog;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811790VmA extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C811790VmA(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "orderApp";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            return;
        }
        String strOptString = params.optString(MiPushMessage.KEY_TITLE, "");
        String strOptString2 = params.optString(MiPushMessage.KEY_CONTENT, "");
        final boolean zOptBoolean = params.optBoolean("bindPhone", false);
        final JSONObject jSONObjectOptJSONObject = params.optJSONObject("logParams");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setTitle(strOptString);
        builder.setMessage(strOptString2);
        builder.setPositiveButton("订阅", new DialogInterface.OnClickListener() { // from class: X.0Vm9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                if (zOptBoolean) {
                    InterfaceC537170KvI interfaceC537170KvI = iReturn;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 0);
                    jSONObject.put("type", "subscribe");
                    interfaceC537170KvI.onSuccess(jSONObject);
                } else {
                    final C811790VmA c811790VmA = this;
                    JSONObject jSONObject2 = params;
                    final InterfaceC537170KvI interfaceC537170KvI2 = iReturn;
                    Context context2 = c811790VmA.getContext();
                    if (context2 == null) {
                        interfaceC537170KvI2.onFailed(1, "context finish");
                    } else {
                        String strOptString3 = jSONObject2.optString("secondTitle", "");
                        String strOptString4 = jSONObject2.optString("secondContent", "");
                        final JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("logParams");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                        }
                        C811770Vm8 c811770Vm8 = new C811770Vm8();
                        c811770Vm8.LIZ = strOptString3;
                        c811770Vm8.LIZIZ = strOptString4;
                        InterfaceC562850Lvc interfaceC562850Lvc = new InterfaceC562850Lvc() { // from class: X.0VmB
                            @Override // X.InterfaceC562850Lvc
                            public final void LIZ(PhoneNumInputDialog phoneNumInputDialog, String str) throws JSONException {
                                InterfaceC537170KvI interfaceC537170KvI3 = interfaceC537170KvI2;
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("code", 0);
                                jSONObject3.put("type", "subscribe");
                                jSONObject3.put("phoneNumber", str);
                                interfaceC537170KvI3.onSuccess(jSONObject3);
                                if (phoneNumInputDialog != null) {
                                    phoneNumInputDialog.dismiss();
                                }
                                c811790VmA.LIZIZ("gc_order_selfinfo_action", jSONObjectOptJSONObject2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "confirm"), TuplesKt.to("result_type", "success")));
                            }
                        };
                        c811770Vm8.LIZJ = "确认";
                        c811770Vm8.LJ = interfaceC562850Lvc;
                        InterfaceC562850Lvc interfaceC562850Lvc2 = new InterfaceC562850Lvc() { // from class: X.0VmC
                            @Override // X.InterfaceC562850Lvc
                            public final void LIZ(PhoneNumInputDialog phoneNumInputDialog, String str) throws JSONException {
                                InterfaceC537170KvI interfaceC537170KvI3 = interfaceC537170KvI2;
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("code", 0);
                                jSONObject3.put("type", "cancel");
                                interfaceC537170KvI3.onSuccess(jSONObject3);
                                if (phoneNumInputDialog != null) {
                                    phoneNumInputDialog.dismiss();
                                }
                                c811790VmA.LIZIZ("gc_order_selfinfo_action", jSONObjectOptJSONObject2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "cancel")));
                            }
                        };
                        c811770Vm8.LIZLLL = "取消";
                        c811770Vm8.LJFF = interfaceC562850Lvc2;
                        c811770Vm8.LJI = jSONObjectOptJSONObject2;
                        PhoneNumInputDialog phoneNumInputDialog = new PhoneNumInputDialog(context2, 0);
                        phoneNumInputDialog.builder = c811770Vm8;
                        phoneNumInputDialog.setCanceledOnTouchOutside(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(phoneNumInputDialog);
                        c811790VmA.LIZIZ("gc_order_selfinfo_show", jSONObjectOptJSONObject2, new LinkedHashMap());
                    }
                }
                dialogInterface.dismiss();
                this.LIZIZ("gc_sub_pop_action", jSONObjectOptJSONObject, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "subscribe")));
            }
        });
        builder.setNegativeButton("取消", new ACListenerS103S0300000_19(this, jSONObjectOptJSONObject, iReturn, 1));
        builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
        LIZIZ("gc_sub_pop_show", jSONObjectOptJSONObject, new LinkedHashMap());
    }

    public final void LIZIZ(final String str, final JSONObject jSONObject, final Map<String, String> map) {
        Task.call(new Callable() { // from class: X.01aV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next, ""));
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.bridge.OrderAppMethod", "com.ss.android.ugc.aweme.bridge.OrderAppMethod$sendMobEvent$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
