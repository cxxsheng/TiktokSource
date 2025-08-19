package com.bytedance.android.gamecp.common.ui.dailog;

import X.C0WVI;
import X.C0WVN;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public class AlertDialog extends Dialog implements DialogInterface {
    public static C0WVN sNightMode;
    public C0WVI mAlert;

    public static int resolveDialogTheme(Context context, int i) {
        return R.style.__res_0x7f1207f6;
    }

    public void com_bytedance_android_gamecp_common_ui_dailog_AlertDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_common_ui_dailog_AlertDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_common_ui_dailog_AlertDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public ListView getListView() {
        this.mAlert.getClass();
        return null;
    }

    public static void setNightMode(C0WVN c0wvn) {
        sNightMode = c0wvn;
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

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AlertDialog alertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(alertDialog, false);
        }
        alertDialog.com_bytedance_android_gamecp_common_ui_dailog_AlertDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AlertDialog alertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(alertDialog, true);
        }
        alertDialog.com_bytedance_android_gamecp_common_ui_dailog_AlertDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_common_ui_dailog_AlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AlertDialog alertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(alertDialog, false);
        }
        alertDialog.com_bytedance_android_gamecp_common_ui_dailog_AlertDialog__onStop$___twin___();
    }

    public void setMessage(CharSequence charSequence) {
        C0WVI c0wvi = this.mAlert;
        c0wvi.LJ = charSequence;
        TextView textView = c0wvi.LJJII;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C0WVI c0wvi = this.mAlert;
        c0wvi.LIZLLL = charSequence;
        TextView textView = c0wvi.LJJIFFI;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        C0WVI c0wvi = this.mAlert;
        c0wvi.LJFF = view;
        c0wvi.LJI = 0;
        c0wvi.LJIIJJI = false;
    }

    public Button getButton(int i) {
        C0WVI c0wvi = this.mAlert;
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    c0wvi.getClass();
                    return null;
                }
                return c0wvi.LJIIL;
            }
            return c0wvi.LJIILL;
        }
        return c0wvi.LJIJ;
    }

    public void setIcon(Drawable drawable) {
        C0WVI c0wvi = this.mAlert;
        c0wvi.LJJ = drawable;
        c0wvi.LJIL = 0;
        ImageView imageView = c0wvi.LJJI;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIcon(int i) {
        C0WVI c0wvi = this.mAlert;
        c0wvi.LJJ = null;
        c0wvi.LJIL = i;
        ImageView imageView = c0wvi.LJJI;
        if (imageView != null) {
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIconAttribute(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        C0WVI c0wvi = this.mAlert;
        int i2 = typedValue.resourceId;
        c0wvi.LJJ = null;
        c0wvi.LJIL = i2;
        ImageView imageView = c0wvi.LJJI;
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
    /* JADX WARN: Removed duplicated region for block: B:39:0x0129 A[PHI: r3
      0x0129: PHI (r3v3 android.view.View) = (r3v2 android.view.View), (r3v9 android.view.View) binds: [B:34:0x0115, B:38:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017d A[PHI: r3 r11
      0x017d: PHI (r3v4 android.view.View) = (r3v3 android.view.View), (r3v6 android.view.View) binds: [B:40:0x012e, B:42:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r11v2 boolean) = (r11v1 boolean), (r11v4 boolean) binds: [B:40:0x012e, B:42:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.ui.dailog.AlertDialog.onCreate(android.os.Bundle):void");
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
        this.mAlert = new C0WVI(getContext(), this, getWindow());
        if (sNightMode != null) {
        } else {
            throw new IllegalArgumentException("NightMode is NUll");
        }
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
        C0WVI c0wvi = this.mAlert;
        c0wvi.LJFF = view;
        c0wvi.LJI = 0;
        c0wvi.LJIIJJI = true;
        c0wvi.LJII = i;
        c0wvi.LJIIIIZZ = i2;
        c0wvi.LJIIIZ = i3;
        c0wvi.LJIIJ = i4;
    }
}
