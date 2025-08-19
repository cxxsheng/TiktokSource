package com.bytedance.android.live.uikit.dialog;

import X.C0WVX;
import X.C1261570ipE;
import X.C818860VxZ;
import X.C828450WVc;
import X.InterfaceC828440WVb;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public class AlertDialog extends Dialog implements DialogInterface {
    public static InterfaceC828440WVb sNightMode;
    public C0WVX mAlert;

    public void com_bytedance_android_live_uikit_dialog_AlertDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_uikit_dialog_AlertDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_uikit_dialog_AlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_uikit_dialog_AlertDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_uikit_dialog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_uikit_dialog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_uikit_dialog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public ListView getListView() {
        this.mAlert.getClass();
        return null;
    }

    public static class Builder {
        public final C828450WVc LIZ;
        public final int LIZIZ = 0;

        public final AlertDialog LIZ() {
            AlertDialog alertDialog = new AlertDialog(this.LIZ.LIZ, this.LIZIZ);
            C828450WVc c828450WVc = this.LIZ;
            C0WVX c0wvx = alertDialog.mAlert;
            CharSequence charSequence = c828450WVc.LIZIZ;
            if (charSequence != null) {
                c0wvx.LIZLLL = charSequence;
                TextView textView = c0wvx.LJJIFFI;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            CharSequence charSequence2 = c828450WVc.LIZJ;
            if (charSequence2 != null) {
                c0wvx.LJ = charSequence2;
                TextView textView2 = c0wvx.LJJII;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = c828450WVc.LIZLLL;
            if (charSequence3 != null) {
                c0wvx.LIZJ(-1, charSequence3, c828450WVc.LJ, null);
            }
            CharSequence charSequence4 = c828450WVc.LJFF;
            if (charSequence4 != null) {
                c0wvx.LIZJ(-2, charSequence4, c828450WVc.LJI, null);
            }
            c828450WVc.getClass();
            alertDialog.setCancelable(this.LIZ.LJII);
            if (this.LIZ.LJII) {
                alertDialog.setCanceledOnTouchOutside(true);
            }
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialog, this.LIZ.LJIIIIZZ);
            this.LIZ.getClass();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialog, null);
            DialogInterface.OnKeyListener onKeyListener = this.LIZ.LJIIIZ;
            if (onKeyListener != null) {
                alertDialog.setOnKeyListener(onKeyListener);
            }
            return alertDialog;
        }

        public Builder(Context context) {
            this.LIZ = new C828450WVc(new ContextThemeWrapper(context, AlertDialog.resolveDialogTheme(context, 0)));
        }

        public final void LIZIZ(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C828450WVc c828450WVc = this.LIZ;
            c828450WVc.LIZLLL = charSequence;
            c828450WVc.LJ = onClickListener;
        }

        public Builder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C828450WVc c828450WVc = this.LIZ;
            c828450WVc.LJFF = charSequence;
            c828450WVc.LJI = onClickListener;
            return this;
        }
    }

    public static void setNightMode(InterfaceC828440WVb interfaceC828440WVb) {
        sNightMode = interfaceC828440WVb;
    }

    public AlertDialog(Context context) {
        this(context, 0);
    }

    public void setCustomTitle(View view) {
        this.mAlert.LJJIII = view;
    }

    public void setInverseBackgroundForced(boolean z) {
        this.mAlert.getClass();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_uikit_dialog_AlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_uikit_dialog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AlertDialog alertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(alertDialog, false);
        }
        alertDialog.com_bytedance_android_live_uikit_dialog_AlertDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_uikit_dialog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AlertDialog alertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(alertDialog, true);
        }
        alertDialog.com_bytedance_android_live_uikit_dialog_AlertDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_uikit_dialog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AlertDialog alertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(alertDialog, false);
        }
        alertDialog.com_bytedance_android_live_uikit_dialog_AlertDialog__onStop$___twin___();
    }

    public void setMessage(CharSequence charSequence) {
        C0WVX c0wvx = this.mAlert;
        c0wvx.LJ = charSequence;
        TextView textView = c0wvx.LJJII;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C0WVX c0wvx = this.mAlert;
        c0wvx.LIZLLL = charSequence;
        TextView textView = c0wvx.LJJIFFI;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        C0WVX c0wvx = this.mAlert;
        c0wvx.LJFF = view;
        c0wvx.LJI = 0;
        c0wvx.LJIIJJI = false;
    }

    public Button getButton(int i) {
        C0WVX c0wvx = this.mAlert;
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    c0wvx.getClass();
                    return null;
                }
                return c0wvx.LJIIL;
            }
            return c0wvx.LJIILL;
        }
        return c0wvx.LJIJ;
    }

    public void setIcon(int i) {
        C0WVX c0wvx = this.mAlert;
        c0wvx.LJJ = null;
        c0wvx.LJIL = i;
        ImageView imageView = c0wvx.LJJI;
        if (imageView != null) {
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        C0WVX c0wvx = this.mAlert;
        c0wvx.LJJ = drawable;
        c0wvx.LJIL = 0;
        ImageView imageView = c0wvx.LJJI;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIconAttribute(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        C0WVX c0wvx = this.mAlert;
        int i2 = typedValue.resourceId;
        c0wvx.LJJ = null;
        c0wvx.LJIL = i2;
        ImageView imageView = c0wvx.LJJI;
        if (imageView != null) {
            if (i2 != 0) {
                imageView.setImageResource(i2);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0129 A[PHI: r10
      0x0129: PHI (r10v2 android.view.View) = (r10v1 android.view.View), (r10v8 android.view.View) binds: [B:34:0x0115, B:38:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a0 A[PHI: r8 r10
      0x01a0: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:40:0x012d, B:42:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r10v3 android.view.View) = (r10v2 android.view.View), (r10v5 android.view.View) binds: [B:40:0x012d, B:42:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.dialog.AlertDialog.onCreate(android.os.Bundle):void");
    }

    public void setButton2(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-2, charSequence, onClickListener);
    }

    public void setButton3(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-3, charSequence, onClickListener);
    }

    public void setButton2(CharSequence charSequence, Message message) {
        setButton(-2, charSequence, message);
    }

    public void setButton3(CharSequence charSequence, Message message) {
        setButton(-3, charSequence, message);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mAlert.LJIJJLI;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.mAlert.LJIJJLI;
        if (scrollView != null && scrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public void setButton(CharSequence charSequence, Message message) {
        setButton(-1, charSequence, message);
    }

    public AlertDialog(Context context, int i) {
        super(context, resolveDialogTheme(context, i));
        this.mAlert = new C0WVX(getContext(), this, getWindow());
        if (sNightMode != null) {
        } else {
            throw new IllegalArgumentException("NightMode is NUll");
        }
    }

    public static int resolveDialogTheme(Context context, int i) {
        if (i == 1) {
            return R.style.__res_0x7f12050f;
        }
        if (i == 2) {
            return R.style.__res_0x7f120510;
        }
        if (i >= 16777216) {
            return i;
        }
        InterfaceC828440WVb interfaceC828440WVb = sNightMode;
        if (interfaceC828440WVb == null || !interfaceC828440WVb.isToggled()) {
            return R.style.__res_0x7f12050f;
        }
        return R.style.__res_0x7f120510;
    }

    public void setButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        setButton(-1, charSequence, onClickListener);
    }

    public void setButton(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.LIZJ(i, charSequence, onClickListener, null);
    }

    public void setButton(int i, CharSequence charSequence, Message message) {
        this.mAlert.LIZJ(i, charSequence, null, message);
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        C0WVX c0wvx = this.mAlert;
        c0wvx.LJFF = view;
        c0wvx.LJI = 0;
        c0wvx.LJIIJJI = true;
        c0wvx.LJII = i;
        c0wvx.LJIIIIZZ = i2;
        c0wvx.LJIIIZ = i3;
        c0wvx.LJIIJ = i4;
    }
}
