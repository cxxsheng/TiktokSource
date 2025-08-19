package X;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;

/* renamed from: X.0nuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1456850nuC {
    public final C1456860nuD LIZ;

    public final RoomCenterDialog LJIIIZ() {
        RoomCenterDialog roomCenterDialogLIZ = LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialogLIZ);
        return roomCenterDialogLIZ;
    }

    public final RoomCenterDialog LIZ() {
        C1456860nuD c1456860nuD = this.LIZ;
        return new RoomCenterDialog(c1456860nuD.LIZ, c1456860nuD, null);
    }

    public final void LJII(Drawable drawable) {
        C1456860nuD c1456860nuD = this.LIZ;
        c1456860nuD.LIZLLL = drawable;
        c1456860nuD.LJ = null;
    }

    public final void LIZIZ(int i) {
        this.LIZ.LJI = this.LIZ.LIZ.getText(i);
    }

    public final void LJI(int i) {
        this.LIZ.LJFF = this.LIZ.LIZ.getText(i);
    }

    public final void LIZLLL(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C1456860nuD c1456860nuD = this.LIZ;
        c1456860nuD.LJIIJ = charSequence;
        c1456860nuD.LJIIJJI = onClickListener;
    }

    public final void LJFF(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C1456860nuD c1456860nuD = this.LIZ;
        c1456860nuD.LJIIL = charSequence;
        c1456860nuD.LJIILIIL = onClickListener;
    }

    public final void LJIIIIZZ(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C1456860nuD c1456860nuD = this.LIZ;
        c1456860nuD.LJIIIIZZ = charSequence;
        c1456860nuD.LJIIIZ = onClickListener;
    }

    public C1456850nuC(Context context, int i) {
        C1456860nuD c1456860nuD = new C1456860nuD();
        this.LIZ = c1456860nuD;
        c1456860nuD.LIZ = context;
        c1456860nuD.LIZIZ = i;
    }

    public final void LIZJ(int i, DialogInterface.OnClickListener onClickListener) {
        C1456860nuD c1456860nuD = this.LIZ;
        c1456860nuD.LJIIJ = c1456860nuD.LIZ.getText(i);
        this.LIZ.LJIIJJI = onClickListener;
    }

    public final void LJ(int i, DialogInterface.OnClickListener onClickListener) {
        C1456860nuD c1456860nuD = this.LIZ;
        c1456860nuD.LJIIL = c1456860nuD.LIZ.getText(i);
        this.LIZ.LJIILIIL = onClickListener;
    }
}
