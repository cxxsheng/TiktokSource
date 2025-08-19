package X;

import Y.ACListenerS10S0301000_29;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import t.TimonTransmit;

/* renamed from: X.0lVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364790lVi extends FrameLayout {
    public InterfaceC1364780lVh a;
    public final LinearLayout b;
    public ViewPager c;
    public final View d;
    public final List<C1364810lVk> e;
    public final C1364800lVj f;

    public final InterfaceC1364780lVh getActionListener() {
        return this.a;
    }

    private final int getCurrentPosition() {
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            return viewPager.getCurrentItem();
        }
        return 0;
    }

    public final void LIZIZ() {
        for (C1364810lVk c1364810lVk : this.e) {
            int unreadCount = c1364810lVk.LIZ.getUnreadCount();
            if (unreadCount >= 0) {
                C1364830lVm c1364830lVm = c1364810lVk.LIZIZ;
                c1364830lVm.g = unreadCount;
                c1364830lVm.LIZ();
            }
        }
    }

    public final void setActionListener(InterfaceC1364780lVh interfaceC1364780lVh) {
        this.a = interfaceC1364780lVh;
    }

    public final void LIZLLL(final int i) {
        if (i < 0) {
            i = getCurrentPosition();
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lVl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1364790lVi c1364790lVi = this.a;
                int i2 = i;
                c1364790lVi.LIZ(0.0f, i2, i2 + 1);
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.InteractiveCompositePageViewIndicatorV2", "com_ss_android_ugc_aweme_socialnotice_view_diyview_InteractiveCompositePageViewIndicatorV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lVj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1364790lVi(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4 = 0
            r3 = -1
            r5.<init>(r6, r4, r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.e = r0
            r0 = 2131559757(0x7f0d054d, float:1.8744867E38)
            android.view.View r2 = android.widget.FrameLayout.inflate(r6, r0, r5)
            if (r2 == 0) goto L50
            r0 = 2131406688(0x7f0aaf60, float:1.8434406E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            if (r1 == 0) goto L30
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L2b
            r0.width = r3
        L2b:
            if (r1 == 0) goto L30
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r0)
        L30:
            if (r2 == 0) goto L50
            r0 = 2131406765(0x7f0aafad, float:1.8434562E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
        L3b:
            r5.b = r0
            if (r2 == 0) goto L46
            r0 = 2131404902(0x7f0aa866, float:1.8430784E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L46:
            r5.d = r4
            X.0lVj r0 = new X.0lVj
            r0.<init>()
            r5.f = r0
            return
        L50:
            r0 = r4
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1364790lVi.<init>(android.content.Context):void");
    }

    public final void LIZJ(int i) {
        DuxBadgeView duxBadgeView;
        DmtTextView dmtTextView;
        Iterator it = ((ArrayList) this.e).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1364810lVk c1364810lVk = (C1364810lVk) next;
            C1364830lVm c1364830lVm = c1364810lVk.LIZIZ;
            C1364960lVz c1364960lVz = c1364810lVk.LIZ;
            boolean z = true;
            if (i == i2) {
                c1364830lVm.LIZIZ();
                c1364830lVm.h = true;
                if (c1364810lVk.LIZ.LIZLLL) {
                    C1364830lVm c1364830lVm2 = c1364810lVk.LIZIZ;
                    if (c1364830lVm2.h) {
                        DuxImageView duxImageView = c1364830lVm2.f;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(0);
                        }
                        DmtTextView dmtTextView2 = c1364830lVm2.e;
                        if (dmtTextView2 != null && dmtTextView2.getVisibility() == 0 && (dmtTextView = c1364830lVm2.e) != null) {
                            dmtTextView.setVisibility(8);
                        }
                        DuxBadgeView duxBadgeView2 = c1364830lVm2.d;
                        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0 && (duxBadgeView = c1364830lVm2.d) != null) {
                            duxBadgeView.setVisibility(8);
                        }
                    }
                }
            } else {
                c1364830lVm.LIZJ();
                DuxImageView duxImageView2 = c1364830lVm.f;
                if (duxImageView2 != null) {
                    duxImageView2.setVisibility(8);
                }
                c1364830lVm.LIZ();
                c1364830lVm.h = false;
            }
            C1364830lVm c1364830lVm3 = c1364810lVk.LIZIZ;
            if (c1364810lVk.LIZ.LJ == -1) {
                z = false;
            }
            View view = c1364830lVm3.b;
            if (view != null) {
                ViewExtentionKt.LIZIZ(view, z);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1364830lVm, new ACListenerS10S0301000_29(this, c1364960lVz, c1364830lVm, i2, 1));
            i2 = i3;
        }
    }

    public final void LIZ(float f, int i, int i2) {
        C1364830lVm c1364830lVm;
        View view;
        C1364810lVk c1364810lVk = (C1364810lVk) CollectionsKt___CollectionsKt.getOrNull(this.e, i);
        if (c1364810lVk == null) {
            return;
        }
        C1364830lVm c1364830lVm2 = c1364810lVk.LIZIZ;
        List<C1364810lVk> list = this.e;
        C1364810lVk c1364810lVk2 = (C1364810lVk) CollectionsKt___CollectionsKt.getOrNull(list, i2 % ((ArrayList) list).size());
        if (c1364810lVk2 != null && (c1364830lVm = c1364810lVk2.LIZIZ) != null) {
            int width = (c1364830lVm.getWidth() + c1364830lVm2.getWidth()) / 2;
            View view2 = this.d;
            if (view2 != null) {
                view2.setTranslationX((width * f) + c1364830lVm2.getLeft() + ((c1364830lVm2.getWidth() - view2.getWidth()) / 2));
            }
            View view3 = this.d;
            if ((view3 != null && view3.getVisibility() == 0) || (view = this.d) == null) {
                return;
            }
            view.setVisibility(0);
        }
    }
}
