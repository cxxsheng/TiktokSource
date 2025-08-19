package X;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatSpinner;
import com.GlobalProxyLancet;

/* renamed from: X.1CJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class DialogInterfaceOnClickListenerC2232641CJv implements InterfaceC2233061CLl, DialogInterface.OnClickListener {
    public AlertDialog a;
    public ListAdapter b;
    public CharSequence c;
    public final /* synthetic */ AppCompatSpinner d;

    @Override // X.InterfaceC2233061CLl
    public final int P8() {
        return 0;
    }

    @Override // X.InterfaceC2233061CLl
    public final void Q8(int i) {
    }

    @Override // X.InterfaceC2233061CLl
    public final void S8(int i) {
    }

    @Override // X.InterfaceC2233061CLl
    public final void T8(int i) {
    }

    @Override // X.InterfaceC2233061CLl
    public final int V8() {
        return 0;
    }

    @Override // X.InterfaceC2233061CLl
    public final Drawable getBackground() {
        return null;
    }

    @Override // X.InterfaceC2233061CLl
    public final void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // X.InterfaceC2233061CLl
    public final CharSequence getHintText() {
        return this.c;
    }

    @Override // X.InterfaceC2233061CLl
    public final void dismiss() {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.a = null;
        }
    }

    @Override // X.InterfaceC2233061CLl
    public final boolean isShowing() {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    @Override // X.InterfaceC2233061CLl
    public final void R8(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // X.InterfaceC2233061CLl
    public final void W8(ListAdapter listAdapter) {
        this.b = listAdapter;
    }

    public DialogInterfaceOnClickListenerC2232641CJv(AppCompatSpinner appCompatSpinner) {
        this.d = appCompatSpinner;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.d.setSelection(i);
        if (this.d.getOnItemClickListener() != null) {
            this.d.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // X.InterfaceC2233061CLl
    public final void U8(int i, int i2) {
        if (this.b == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.d.getPopupContext());
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            builder.setTitle(charSequence);
        }
        builder.setSingleChoiceItems(this.b, this.d.getSelectedItemPosition(), this);
        AlertDialog alertDialogCreate = builder.create();
        this.a = alertDialogCreate;
        ListView listView = alertDialogCreate.getListView();
        listView.setTextDirection(i);
        listView.setTextAlignment(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
    }
}
