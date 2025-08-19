package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.bdpplatform.service.ui.picker.framework.popup.PopupDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;

/* renamed from: X.1ESN, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1ESN<V extends View> implements DialogInterface.OnKeyListener, DialogInterface.OnDismissListener {
    public PopupDialog a;
    public Activity activity;
    public FrameLayout b;
    public boolean c;
    public int screenHeightPixels;
    public int screenWidthPixels;

    public void afterDismiss() {
    }

    public abstract V makeContentView();

    public void setContentViewAfter(V v) {
    }

    public void setContentViewBefore() {
    }

    public void showAfter() {
    }

    public ViewGroup getRootView() {
        return this.b;
    }

    public int getScreenHeightPixels() {
        return this.screenHeightPixels;
    }

    public int getScreenWidthPixels() {
        return this.screenWidthPixels;
    }

    public void dismiss() {
        dismissImmediately();
        afterDismiss();
    }

    public final void dismissImmediately() {
        this.a.dismiss();
    }

    public View getContentView() {
        return this.b.getChildAt(0);
    }

    public Context getContext() {
        return this.a.getContext();
    }

    public Window getWindow() {
        return this.a.getWindow();
    }

    public boolean isShowing() {
        return this.a.isShowing();
    }

    public boolean onBackPress() {
        dismiss();
        return false;
    }

    public final void show() {
        InputMethodUtil.hideSoftKeyboard(this.activity);
        if (this.c && !this.activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
            showAfter();
            return;
        }
        setContentViewBefore();
        View viewMakeContentView = makeContentView();
        setContentView(viewMakeContentView);
        setContentViewAfter(viewMakeContentView);
        this.c = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
        showAfter();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        dismiss();
    }

    public void setPrepared(boolean z) {
        this.c = z;
    }

    public void setCancelable(boolean z) {
        this.a.setCancelable(z);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.a.setCanceledOnTouchOutside(z);
    }

    public void setFitsSystemWindows(boolean z) {
        this.b.setFitsSystemWindows(z);
    }

    public void setHeight(int i) {
        this.a.setHeight(i);
    }

    public void setWidth(int i) {
        this.a.setWidth(i);
    }

    public void setAnimationStyle(int i) {
        Window window = this.a.getWindow();
        if (window != null) {
            window.setWindowAnimations(i);
        }
    }

    public void setContentView(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        this.b.addView(view);
    }

    public void setOnDismissListener(final DialogInterface.OnDismissListener onDismissListener) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.a, new DialogInterface.OnDismissListener() { // from class: X.1ESO
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.b.onDismiss(dialogInterface);
                onDismissListener.onDismiss(dialogInterface);
            }
        });
    }

    public void setOnKeyListener(final DialogInterface.OnKeyListener onKeyListener) {
        this.a.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1ESP
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                this.b.onKey(dialogInterface, i, keyEvent);
                return onKeyListener.onKey(dialogInterface, i, keyEvent);
            }
        });
    }

    public void setFillScreen(boolean z) {
        if (z) {
            this.a.setWidth(this.screenWidthPixels);
            this.a.setHeight((int) (this.screenHeightPixels * 0.85f));
        }
    }

    public void setGravity(int i) {
        Window window = this.a.getWindow();
        if (window != null) {
            window.setGravity(i);
        }
        if (i == 17) {
            setWidth((int) (this.screenWidthPixels * 0.7f));
        }
    }

    public void setHalfScreen(boolean z) {
        if (z) {
            this.a.setWidth(this.screenWidthPixels);
            this.a.setHeight(this.screenHeightPixels / 2);
        }
    }

    public C1ESN(Activity activity) {
        this.activity = activity;
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        this.screenWidthPixels = WindowAdapterUtil.getScreenAvailableWidth(activity);
        this.screenHeightPixels = displayMetrics.heightPixels;
        int iDip2Px = (int) UIUtils.dip2Px(activity, 280.0f);
        FrameLayout frameLayout = new FrameLayout(this.activity);
        this.b = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        PopupDialog popupDialog = new PopupDialog(this.activity, this.screenWidthPixels, iDip2Px, this.b);
        this.a = popupDialog;
        popupDialog.setCanceledOnTouchOutside(true);
        this.a.setCancelable(true);
        this.a.setOnKeyListener(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.a, this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 4) {
            onBackPress();
            return false;
        }
        return false;
    }
}
