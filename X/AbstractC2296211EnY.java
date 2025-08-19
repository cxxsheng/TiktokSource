package X;

import Y.ADListenerS728S0100000_49;
import Y.ATListenerS653S0100000_49;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1EnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2296211EnY {
    public final Context a;
    public ViewGroup b;
    public ViewGroup c;
    public InterfaceC2296241Enb d;
    public Dialog e;
    public View f;
    public boolean g;
    public final ViewOnKeyListenerC2296221EnZ h = new View.OnKeyListener() { // from class: X.1EnZ
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i == 4 && keyEvent.getAction() == 0) {
                this.a.LJ();
                return false;
            }
            return false;
        }
    };
    public final ATListenerS653S0100000_49 i = new ATListenerS653S0100000_49(this, 20);

    public abstract void LJ();

    public abstract C2296161EnT LJFF();

    public final void LJI() {
    }

    public final void LIZ() {
        LJ();
        Dialog dialog = this.e;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void LIZJ() throws Resources.NotFoundException {
        AnimationUtils.loadAnimation(this.a, R.anim.__res_0x7f01020e);
        AnimationUtils.loadAnimation(this.a, R.anim.__res_0x7f01020f);
    }

    public final void LIZLLL() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        LJ();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d239c, null, false);
        this.c = viewGroup;
        viewGroup.setBackgroundColor(0);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.content_container);
        this.b = viewGroup2;
        layoutParams.leftMargin = 30;
        layoutParams.rightMargin = 30;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        if (this.c != null) {
            Dialog dialog = new Dialog(this.a, R.style.__res_0x7f120715);
            this.e = dialog;
            LJFF().getClass();
            dialog.setCancelable(true);
            this.e.setContentView(this.c);
            Window window = this.e.getWindow();
            if (window != null) {
                window.setWindowAnimations(R.style.__res_0x7f120954);
                window.setGravity(17);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.e, new ADListenerS728S0100000_49(this, 2));
        }
        LJ();
        ViewGroup viewGroup3 = this.c;
        viewGroup3.setFocusable(true);
        viewGroup3.setFocusableInTouchMode(true);
        viewGroup3.setOnKeyListener(this.h);
        this.d = new C2296231Ena(this);
    }

    public final View LIZIZ(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EnZ] */
    public AbstractC2296211EnY(Context context) {
        this.a = context;
    }

    public final void LJII(View view) {
        LJ();
        Dialog dialog = this.e;
        if (dialog != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setWindowAnimations(R.style.__res_0x7f120955);
                window.setGravity(80);
                window.setDimAmount(0.3f);
            }
        }
        this.f = view;
        LJ();
        Dialog dialog2 = this.e;
        if (dialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
            WindowManager.LayoutParams attributes = this.e.getWindow().getAttributes();
            attributes.width = -1;
            this.e.getWindow().setAttributes(attributes);
        }
    }
}
