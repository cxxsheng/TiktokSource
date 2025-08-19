package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch;

import X.C1456350ntO;
import X.C1457080nuZ;
import X.C1458660nx7;
import X.C1458720nxD;
import X.C1458830nxO;
import X.C1458850nxQ;
import X.C1459060nxl;
import X.C1459070nxm;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1458260nwT;
import Y.ACListenerS67S0100000_30;
import Y.ATListenerS636S0100000_30;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view.FullPanelView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FullPanelTouchListener {
    public final C1458850nxQ LIZ;
    public final C1458660nx7 LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public boolean LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public final C1457080nuZ LJIIIZ;
    public final MoveWindowChecker LJIIJ;

    public final void LIZ() {
        C1458660nx7 c1458660nx7 = this.LIZIZ;
        C1458720nxD c1458720nxD = c1458660nx7.d;
        ViewSize viewSize = c1458660nx7.e;
        int i = C1458830nxO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Full handleMoveTouchUp x:");
        sb.append(c1458720nxD.LIZ);
        C1458830nxO.LJIIL(StringBuilderCache.release(sb), this.LIZIZ.a);
        float f = 3;
        if (c1458720nxD.LIZ < C1458830nxO.LJIIJ(this.LIZIZ.a) - (viewSize.LIZIZ() / f)) {
            C1456350ntO.LJIILLIIL(this.LIZ.LIZ());
            this.LIZ.LIZIZ(this, new C1459060nxl(this.LIZIZ.a, c1458720nxD, viewSize));
            return;
        }
        if (c1458720nxD.LIZ > C1458830nxO.LJII(this.LIZIZ.a) - ((viewSize.LIZIZ() * 2) / f)) {
            C1456350ntO.LJIILLIIL(this.LIZ.LIZ());
            this.LIZ.LIZIZ(this, new C1459060nxl(this.LIZIZ.a.against(), c1458720nxD, viewSize));
            return;
        }
        if (c1458720nxD.LIZ > C1458830nxO.LJ(this.LIZIZ.a) - viewSize.LIZIZ()) {
            if (FloatWindowSetting.LJI()) {
                C1456350ntO.LJIILLIIL(this.LIZ.LIZ());
                this.LIZ.LIZIZ(this, new C1459060nxl(this.LIZIZ.a, c1458720nxD, viewSize));
                return;
            } else {
                this.LIZ.LIZIZ(this, new C1459070nxm(c1458720nxD, new C1458720nxD((int) (C1458830nxO.LJ(this.LIZIZ.a) - viewSize.LIZIZ()), c1458720nxD.LIZIZ)));
                return;
            }
        }
        if (c1458720nxD.LIZ >= C1458830nxO.LJIIIIZZ(this.LIZIZ.a)) {
            return;
        }
        if (FloatWindowSetting.LJI()) {
            C1456350ntO.LJIILLIIL(this.LIZ.LIZ());
            this.LIZ.LIZIZ(this, new C1459060nxl(this.LIZIZ.a, c1458720nxD, viewSize));
        } else {
            this.LIZ.LIZIZ(this, new C1459070nxm(c1458720nxD, new C1458720nxD(C1458830nxO.LJIIIIZZ(this.LIZIZ.a), c1458720nxD.LIZIZ)));
        }
    }

    public FullPanelTouchListener(C1458850nxQ stateMachine, C1458660nx7 view) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = stateMachine;
        this.LIZIZ = view;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.LJIIIZ = (C1457080nuZ) c1627510sLSLJFF;
        View view2 = (View) view.h.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-closeView>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS67S0100000_30(this, 3));
        if (!FloatWindowSetting.LJI()) {
            view.LJII().setDoubleFingerZoomListener(new ALambdaS861S0100000_30(this, 80));
            view.LJII().setDoubleTabListener(new ALambdaS861S0100000_30(this, 81));
        } else {
            View view3 = (View) view.j.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-ballView>(...)");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS636S0100000_30(this, 0));
        }
        List<InterfaceC1458260nwT> list = view.g.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1458260nwT) it.next()).LLLLII());
        }
        FullPanelView fullPanelView = this.LIZIZ.g;
        fullPanelView.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) fullPanelView.h).iterator();
        while (it2.hasNext()) {
            List<View> listE1 = ((InterfaceC1458260nwT) it2.next()).e1();
            if (listE1 != null) {
                arrayList2.addAll(listE1);
            }
        }
        MoveWindowChecker moveWindowChecker = new MoveWindowChecker(arrayList, arrayList2);
        this.LJIIJ = moveWindowChecker;
        this.LIZIZ.LJII().setMoveWindowChecker(moveWindowChecker);
        this.LIZIZ.LJII().setMoveWindowListener(new ALambdaS1015S0100000_30(this, 3));
    }
}
