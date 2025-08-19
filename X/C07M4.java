package X;

import Y.ACListenerS239S0200000_3;
import Y.ACListenerS56S1200000_3;
import Y.ADListenerS697S0100000_3;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastEducationDialog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07M4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07M4 {
    public final Context LIZ;
    public final AbstractC1450820nkT LIZIZ;
    public LiveBroadcastEducationDialog LIZJ;
    public Map<String, String> LIZLLL;

    public C07M4(Context context, AbstractC1450820nkT mLiveIllegalPresenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mLiveIllegalPresenter, "mLiveIllegalPresenter");
        this.LIZ = context;
        this.LIZIZ = mLiveIllegalPresenter;
    }

    public final void LIZ(String schema, CharSequence confirmButtonText, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        if (z) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema(this.LIZ, Uri.parse(schema));
            }
            LiveBroadcastEducationDialog liveBroadcastEducationDialog = this.LIZJ;
            if (liveBroadcastEducationDialog != null) {
                liveBroadcastEducationDialog.dismiss("auto", this.LIZLLL);
                return;
            }
            return;
        }
        this.LIZIZ.LJJJJLL(1);
        LiveBroadcastEducationDialog liveBroadcastEducationDialog2 = this.LIZJ;
        if (liveBroadcastEducationDialog2 == null) {
            return;
        }
        liveBroadcastEducationDialog2.dismiss("abandon", this.LIZLLL);
    }

    public final void LIZIZ(CharSequence charSequence, CharSequence charSequence2, CharSequence confirmButtonText, CharSequence cancelButtonText, String actionSchema, Map logExtra) {
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(cancelButtonText, "cancelButtonText");
        Intrinsics.checkNotNullParameter(actionSchema, "actionSchema");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.LIZLLL = logExtra;
        C07M5 c07m5 = new C07M5(this.LIZ);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4);
        C07M3 c07m3 = c07m5.LIZ;
        c07m3.LIZIZ = drawableLJIIJJI;
        c07m3.LJIIIZ = false;
        c07m3.LJIIJ = false;
        c07m3.LIZLLL = charSequence2;
        c07m3.LIZJ = charSequence;
        ACListenerS56S1200000_3 aCListenerS56S1200000_3 = new ACListenerS56S1200000_3(this, actionSchema, logExtra, 2);
        C07M3 c07m32 = c07m5.LIZ;
        c07m32.LJ = confirmButtonText;
        c07m32.LJFF = aCListenerS56S1200000_3;
        ACListenerS239S0200000_3 aCListenerS239S0200000_3 = new ACListenerS239S0200000_3(this, logExtra, 12);
        C07M3 c07m33 = c07m5.LIZ;
        c07m33.LJI = cancelButtonText;
        c07m33.LJII = aCListenerS239S0200000_3;
        c07m33.LJIIIIZZ = new ADListenerS697S0100000_3(this, 21);
        c07m33.LJIIJ = false;
        Context context = c07m5.LIZ.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        LiveBroadcastEducationDialog liveBroadcastEducationDialog = new LiveBroadcastEducationDialog(context, c07m5.LIZ);
        this.LIZJ = liveBroadcastEducationDialog;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveBroadcastEducationDialog);
        C2359291HGy.LIZLLL().sendLog("livesdk_violate_learn_pop_show");
    }
}
