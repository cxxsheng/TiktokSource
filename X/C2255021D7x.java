package X;

import Y.ACListenerS16S0200000_2;
import android.content.DialogInterface;
import android.text.Html;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.views.AwemeCommonDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1D7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255021D7x extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openConfirmAlert";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2255021D7x(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString(MiPushMessage.KEY_TITLE);
            String strOptString2 = params.optString(MiPushMessage.KEY_CONTENT);
            String strOptString3 = params.optString("cancelText");
            String strOptString4 = params.optString("confirmText");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            LIZIZ(strOptString, strOptString2, strOptString3, strOptString4, iReturn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.ope58", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "DisableInterceptMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, InterfaceC537170KvI interfaceC537170KvI) {
        try {
            C2255001D7v c2255001D7v = new C2255001D7v();
            c2255001D7v.LIZ = str;
            c2255001D7v.LIZIZ = Html.fromHtml(str2);
            c2255001D7v.LIZJ = true;
            c2255001D7v.LIZLLL = 16;
            c2255001D7v.LJ = 3;
            c2255001D7v.LJFF = str3;
            c2255001D7v.LJI = str4;
            c2255001D7v.LJII = true;
            AwemeCommonDialog awemeCommonDialog = new AwemeCommonDialog(ActivityStack.getTopActivity());
            awemeCommonDialog.setBuilder(c2255001D7v);
            awemeCommonDialog.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(awemeCommonDialog, new DialogInterface.OnDismissListener() { // from class: X.1D7y
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                }
            });
            awemeCommonDialog.setRightButtonListener(new ACListenerS16S0200000_2(interfaceC537170KvI, awemeCommonDialog, 435));
            awemeCommonDialog.setLeftButtonListener(new ACListenerS16S0200000_2(interfaceC537170KvI, awemeCommonDialog, 436));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeCommonDialog);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.bul.ope58", "opaledi", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
