package X;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687670QrS implements InterfaceC428000Gjb {
    public final Dialog LIZ;
    public final Context LIZIZ;
    public final /* synthetic */ AlertDialog LIZJ;

    @Override // X.InterfaceC428000Gjb
    public final TextView LIZ() {
        return null;
    }

    @Override // X.InterfaceC428000Gjb
    public final Button LIZJ() {
        return null;
    }

    @Override // X.InterfaceC428000Gjb
    public final Button LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC428000Gjb
    public final Dialog LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC428000Gjb
    public final Context getContext() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC428000Gjb
    public final void dismiss() {
        this.LIZJ.dismiss();
    }

    @Override // X.InterfaceC428000Gjb
    public final boolean isShowing() {
        return this.LIZJ.isShowing();
    }

    @Override // X.InterfaceC428000Gjb
    public final void show() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZJ);
    }

    public C687670QrS(C1DRD c1drd, AlertDialog alertDialog, Context context) {
        this.LIZJ = alertDialog;
        Intrinsics.checkNotNull(alertDialog);
        this.LIZ = alertDialog;
        this.LIZIZ = context;
    }
}
