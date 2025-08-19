package X;

import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KC {
    public final Context LIZ;
    public String LIZIZ;
    public DialogInterface.OnClickListener LIZJ;
    public String LIZLLL;
    public DialogInterface.OnClickListener LJ;
    public String LJFF;
    public boolean LJI;

    public final LiveAlertDialog LIZJ() {
        LiveAlertDialog liveAlertDialog = new LiveAlertDialog(this.LIZ, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveAlertDialog);
        return liveAlertDialog;
    }

    public C07KC(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
        this.LJI = true;
    }

    public final void LIZ(String leftText, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        this.LIZJ = onClickListener;
        this.LIZLLL = leftText;
    }

    public final void LIZIZ(String rightText, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        this.LJ = onClickListener;
        this.LJFF = rightText;
    }
}
