package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.IMCardLeavePhoneNumberDialog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030980cpJ extends AbstractC1506330pC0 {
    public static final /* synthetic */ int b = 0;
    public final String a;

    static {
        new C1030990cpK();
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1030980cpJ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "im_card_leave_phone_number";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("to_uid");
        String strOptString2 = params.optString("phone_mask");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("card_id", params.optString("card_id")), new Pair("sec_from_uid", params.optString("sec_from_uid")), new Pair("conv_short_id", params.optString("conv_short_id")), new Pair("message_id", params.optString("message_id")));
        String strOptString3 = params.optString("phone_token");
        String strOptString4 = params.optString("from");
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() > 0 && StringUtilsKt.isNonNullOrEmpty(strOptString3) && StringUtilsKt.isNonNullOrEmpty(strOptString4)) {
            String strLIZ = C1030990cpK.LIZ("local_phone_no", null, strOptString2, strOptString3, strOptString4, 2);
            Intrinsics.checkNotNull(strOptString);
            C1030990cpK.LIZIZ(strOptString, mapMutableMapOf, strLIZ, strOptString2, iReturn);
            return;
        }
        if (!params.optString("action_type").equals("phone_leads_window")) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112baa).show();
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        Intrinsics.checkNotNull(strOptString);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new IMCardLeavePhoneNumberDialog(currentActivity, strOptString, mapMutableMapOf, iReturn));
    }
}
