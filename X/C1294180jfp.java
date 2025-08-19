package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.widget.XrtcSecurityDialog;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294180jfp extends BaseCommonJavaMethod {
    public static final TransmitHandler a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SecurityDialogBridgeMethod_<clinit>_mainHandler");
        a = transmitHandler;
    }

    public C1294180jfp(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        if (jSONObject != null) {
            final C824480WFv c824480WFv = (C824480WFv) GsonUtil.LJ(C824480WFv.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            a.post(new Runnable() { // from class: X.0WJ3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                    C824480WFv c824480WFv2 = c824480WFv;
                    Intrinsics.checkNotNull(c824480WFv2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XrtcSecurityDialog(validTopActivity, c824480WFv2));
                }
            });
        }
    }
}
