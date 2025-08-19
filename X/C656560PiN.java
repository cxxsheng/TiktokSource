package X;

import Y.ACListenerS40S0100000_2;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656560PiN extends FrameLayout {
    public IMVTab a;
    public final LinearLayout b;
    public final FrameLayout c;
    public final InterfaceC656580PiP<C656510PiI> d;
    public InterfaceC654650PfI<C656510PiI> e;
    public MvSelectViewModel f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.interactivesong.pa.MvSelectListView", "com_bytedance_android_live_liveinteract_interactivesong_panel_MvSelectListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0PfM] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PfJ, X.0PfL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C656560PiN(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 0
            r0 = 0
            r5.<init>(r6, r3, r0)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.model.interact.IMVTab> r0 = com.bytedance.android.livesdk.chatroom.model.interact.IMVTab.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.android.livesdk.chatroom.model.interact.IMVTab r0 = (com.bytedance.android.livesdk.chatroom.model.interact.IMVTab) r0
            r5.a = r0
            X.0PfL r2 = new X.0PfL
            r2.<init>()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r6)
            r0 = 2131574705(0x7f0d3fb1, float:1.8775185E38)
            r1.inflate(r0, r5)
            r0 = 2131373108(0x7f0a2c34, float:1.8366298E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r5.b = r0
            r0 = 2131365774(0x7f0a0f8e, float:1.8351423E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r5.c = r0
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            X.0PiP r4 = r0.createMvPreviewList(r6, r2)
            r5.d = r4
            if (r4 == 0) goto La8
            android.view.View r0 = r4.LIZJ()
            if (r0 == 0) goto L74
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L72
            if (r4 == 0) goto La6
            android.view.View r0 = r4.LIZJ()
            if (r0 == 0) goto La6
            android.view.ViewParent r1 = r0.getParent()
        L61:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L72
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L72
            if (r4 == 0) goto La4
            android.view.View r0 = r4.LIZJ()
        L6f:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
        L72:
            if (r4 == 0) goto La8
        L74:
            r4.LIZLLL(r2)
            X.0PfM r0 = new X.0PfM
            r0.<init>()
            r4.LIZ(r0)
            android.view.View r2 = r4.LIZJ()
        L83:
            boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L94
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L94
            Y.ASListenerS5S0000000_15 r1 = new Y.ASListenerS5S0000000_15
            r0 = 0
            r1.<init>(r0)
            r2.addOnScrollListener(r1)
        L94:
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            if (r4 == 0) goto La0
            android.view.View r3 = r4.LIZJ()
        La0:
            r5.addView(r3, r1)
            return
        La4:
            r0 = r3
            goto L6f
        La6:
            r1 = r3
            goto L61
        La8:
            r2 = r3
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C656560PiN.<init>(android.content.Context):void");
    }

    public final void LIZ(final List<C656510PiI> mvList, String tabName, final boolean z, Function0<Unit> function0) {
        View viewLIZJ;
        View viewLIZJ2;
        Intrinsics.checkNotNullParameter(mvList, "mvList");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!Intrinsics.areEqual(this.a.getName(), tabName)) {
            return;
        }
        InterfaceC656580PiP<C656510PiI> interfaceC656580PiP = this.d;
        if (interfaceC656580PiP != null) {
            interfaceC656580PiP.LIZIZ(mvList);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0PiO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C656510PiI c656510PiI;
                RecyclerView recyclerView;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                View view;
                MvSelectViewModel mvSelectViewModel = this.a.f;
                View viewLIZJ3 = null;
                if (mvSelectViewModel != null && mvSelectViewModel.c != null && z) {
                    List<C656510PiI> list = mvList;
                    if (mvSelectViewModel != null) {
                        c656510PiI = mvSelectViewModel.c;
                    } else {
                        c656510PiI = null;
                    }
                    int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C656510PiI>) list, c656510PiI);
                    InterfaceC656580PiP<C656510PiI> interfaceC656580PiP2 = this.a.d;
                    if (interfaceC656580PiP2 != null) {
                        viewLIZJ3 = interfaceC656580PiP2.LIZJ();
                    }
                    if ((viewLIZJ3 instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLIZJ3) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIndexOf)) != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        view.performClick();
                    }
                }
            }
        });
        if (mvList.isEmpty()) {
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            InterfaceC656580PiP<C656510PiI> interfaceC656580PiP2 = this.d;
            if (interfaceC656580PiP2 != null && (viewLIZJ2 = interfaceC656580PiP2.LIZJ()) != null) {
                viewLIZJ2.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout2 = this.b;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            InterfaceC656580PiP<C656510PiI> interfaceC656580PiP3 = this.d;
            if (interfaceC656580PiP3 != null && (viewLIZJ = interfaceC656580PiP3.LIZJ()) != null) {
                viewLIZJ.setVisibility(0);
            }
        }
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(function0, 386));
        }
    }
}
