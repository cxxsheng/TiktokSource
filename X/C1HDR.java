package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HDR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDR implements DialogInterface.OnShowListener, DialogInterface.OnKeyListener, InterfaceC2358441HDr, DialogInterface.OnDismissListener {
    public final Context a;
    public AlertDialog b;
    public C1HDQ c;
    public C1HDW d;
    public boolean e;

    public final void LIZ() {
        Activity activityLIZ = C0PLD.LIZ(this.a);
        if (activityLIZ == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activityLIZ, R.style.Theme.Translucent.NoTitleBar);
        builder.setView(this.c);
        AlertDialog alertDialogCreate = builder.create();
        this.b = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.setOnShowListener(this);
            this.b.setOnKeyListener(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.b, this);
        }
        try {
            C846970X4i.LIZJ(this.b.getWindow());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.tra37", "imm1di", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        InterfaceC2358371HDk interfaceC2358371HDk;
        C1HDW c1hdw = this.d;
        if (c1hdw != null && (interfaceC2358371HDk = c1hdw.LJIIZILJ) != null) {
            interfaceC2358371HDk.LIZ(this.c, this.b);
        }
    }

    public C1HDR(Context context) {
        this.a = context;
        if (this.c == null) {
            this.c = new C1HDQ(context);
        }
        this.c.setOnLayoutResetListener(this);
        LIZ();
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) throws Resources.NotFoundException {
        InterfaceC2358371HDk interfaceC2358371HDk;
        C2358461HDt c2358461HDtLIZ;
        List<String> list;
        C1HDQ c1hdq = this.c;
        if (c1hdq != null) {
            C1HDW c1hdw = c1hdq.d;
            if (c1hdw != null && (list = c1hdw.LJII) != null) {
                C1HDS c1hds = new C1HDS(c1hdq, list.size(), c1hdq.d.LIZ);
                c1hdq.c = c1hds;
                c1hds.b = c1hdq.n;
                BounceBackViewPager bounceBackViewPager = new BounceBackViewPager(c1hdq.g);
                c1hdq.b = bounceBackViewPager;
                bounceBackViewPager.setOverScrollMode(2);
                c1hdq.setBackgroundColor(c1hdq.LIZJ(0.0f));
                c1hdq.b.setVisibility(4);
                c1hdq.b.setOffscreenPageLimit(c1hdq.h + 1);
                c1hdq.b.setAdapter(c1hdq.c);
                c1hdq.b.setCurrentItem(c1hdq.d.LIZ);
                c1hdq.addView(c1hdq.b, new FrameLayout.LayoutParams(-1, -1));
            }
            C1HDW c1hdw2 = c1hdq.d;
            if (c1hdw2 != null) {
                int i = c1hdw2.LIZ;
                if (i < 0) {
                    i = 0;
                }
                C1HDV c1hdv = new C1HDV(c1hdq);
                C1HDW transConfig = c1hdq.getTransConfig();
                if (transConfig == null) {
                    c2358461HDtLIZ = null;
                } else {
                    List arrayList = transConfig.LJI;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    c2358461HDtLIZ = c1hdv.LIZ((ImageView) arrayList.get(i));
                    c1hdv.LIZJ(transConfig.LJIIIIZZ.get(i), c2358461HDtLIZ, true);
                    c1hdq.addView(c2358461HDtLIZ, 1);
                }
                c1hdq.a = c2358461HDtLIZ;
            }
        }
        C1HDW c1hdw3 = this.d;
        if (c1hdw3 != null && (interfaceC2358371HDk = c1hdw3.LJIIZILJ) != null) {
            interfaceC2358371HDk.LIZIZ(this.c, this.b);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        C1HDQ c1hdq;
        C1HDW c1hdw;
        if (i == 4 && keyEvent.getAction() == 1 && !keyEvent.isCanceled() && this.e && (c1hdq = this.c) != null && (c1hdw = this.d) != null && c1hdq.LIZIZ(c1hdw.LIZ)) {
            this.e = false;
        }
        return true;
    }
}
