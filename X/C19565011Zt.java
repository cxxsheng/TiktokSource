package X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder;
import org.json.JSONObject;

/* renamed from: X.11Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19565011Zt implements IDownloadAlertDialogBuilder {
    public final C19565911a2 LIZ;
    public DialogInterface.OnClickListener LIZIZ;
    public DialogInterface.OnClickListener LIZJ;
    public DialogInterface.OnCancelListener LIZLLL;
    public final /* synthetic */ Context LJ;

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setIcon(int i) {
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialog show() {
        this.LIZ.LJII = new InterfaceC19573911bK() { // from class: X.11a3
            @Override // X.InterfaceC19573911bK
            public final void onCancel(DialogInterface dialogInterface) {
                DialogInterface.OnCancelListener onCancelListener = this.LIZ.LIZLLL;
                if (onCancelListener != null && dialogInterface != null) {
                    onCancelListener.onCancel(dialogInterface);
                }
            }

            @Override // X.InterfaceC19573911bK
            public final void onNegativeBtnClick(DialogInterface dialogInterface) {
                DialogInterface.OnClickListener onClickListener = this.LIZ.LIZJ;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, -2);
                }
            }

            @Override // X.InterfaceC19573911bK
            public final void onPositiveBtnClick(DialogInterface dialogInterface) {
                DialogInterface.OnClickListener onClickListener = this.LIZ.LIZIZ;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, -1);
                }
            }
        };
        String str = C19557311Wu.a;
        JSONObject jSONObject = C11XO.LIZ;
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
        if (interfaceC19564511Zo != null) {
            C19565911a2 c19565911a2 = this.LIZ;
            c19565911a2.getClass();
            final Dialog dialogLIZIZ = interfaceC19564511Zo.LIZIZ(new DownloadAlertDialogInfo(c19565911a2));
            return new IDownloadAlertDialog(dialogLIZIZ) { // from class: X.11Wv
                public final Dialog LIZ;

                @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog
                public final Button getButton(int i) {
                    return null;
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog
                public final void dismiss() {
                    Dialog dialog = this.LIZ;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog
                public final void show() {
                    Dialog dialog = this.LIZ;
                    if (dialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                    }
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialog
                public final boolean isShowing() {
                    Dialog dialog = this.LIZ;
                    if (dialog != null) {
                        return dialog.isShowing();
                    }
                    return false;
                }

                {
                    if (dialogLIZIZ != null) {
                        this.LIZ = dialogLIZIZ;
                        show();
                    }
                }
            };
        }
        C11W1.LJFF(str, "show", "未获取到UI相关能力,无法展示Dialog");
        return null;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.LIZLLL = onCancelListener;
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setCanceledOnTouchOutside(boolean z) {
        this.LIZ.LJFF = z;
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setIcon(Drawable drawable) {
        this.LIZ.LJI = drawable;
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setMessage(String str) {
        this.LIZ.LIZJ = str;
        return this;
    }

    public C19565011Zt(Context context) {
        this.LJ = context;
        this.LIZ = new C19565911a2(context);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setTitle(int i) {
        this.LIZ.LIZIZ = this.LJ.getResources().getString(i);
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.LIZ.LJ = (String) charSequence;
        this.LIZJ = onClickListener;
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.LIZ.LIZLLL = (String) charSequence;
        this.LIZIZ = onClickListener;
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        this.LIZ.LJ = this.LJ.getResources().getString(i);
        this.LIZJ = onClickListener;
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAlertDialogBuilder
    public final IDownloadAlertDialogBuilder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        this.LIZ.LIZLLL = this.LJ.getResources().getString(i);
        this.LIZIZ = onClickListener;
        return this;
    }
}
