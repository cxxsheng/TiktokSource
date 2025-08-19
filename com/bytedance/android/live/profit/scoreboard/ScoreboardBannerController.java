package com.bytedance.android.live.profit.scoreboard;

import X.C07VH;
import X.C1478970oTs;
import X.C17Y0;
import X.C17YG;
import X.C21210417sh;
import X.C21210517si;
import X.C21210817sl;
import X.C21210917sm;
import X.C21211017sn;
import X.C21211317sq;
import X.C21223317um;
import X.InterfaceC1642330sjM;
import X.InterfaceC21088117Xo;
import X.InterfaceC21088717Xu;
import X.InterfaceC21211717su;
import X.InterfaceC21211817sv;
import Y.AActionS602S0100000_43;
import Y.ACListenerS79S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.scoreboard.RegionId;
import com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes39.dex */
public final class ScoreboardBannerController implements C07VH, InterfaceC21088117Xo {
    public final InterfaceC1642330sjM a;
    public final C17Y0 b;
    public final IRevFloatingBannerManager c;
    public final InterfaceC21088717Xu d;
    public C21211017sn e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LJIJ();
    }

    @Override // X.InterfaceC21088117Xo
    public final boolean LJIJI() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21088117Xo
    public final ViewGroup getContainer() {
        C21211017sn c21211017sn = this.e;
        if (c21211017sn != null) {
            return c21211017sn.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21088117Xo
    public final void LIZIZ() {
        ScoreboardBannerView scoreboardBannerView;
        C21211017sn c21211017sn = this.e;
        if (c21211017sn != null && (scoreboardBannerView = c21211017sn.LIZIZ) != null) {
            scoreboardBannerView.setVisibility(0);
        }
        this.b.LJIIIIZZ().LIZJ(Boolean.TRUE);
    }

    @Override // X.InterfaceC21088117Xo
    public final void LJIJ() {
        C21211017sn c21211017sn = this.e;
        if (c21211017sn == null) {
            return;
        }
        c21211017sn.LJFF.dispose();
        this.c.gj(c21211017sn.LIZ);
        this.e = null;
        this.b.LJIIIIZZ().LIZJ(Boolean.FALSE);
    }

    @Override // X.InterfaceC21088117Xo
    public final void LIZ() throws Throwable {
        if (LJIJI()) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d4130, null, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vuo);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.htz);
        ScoreboardBannerView scoreboardBannerView = (ScoreboardBannerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bo7);
        IRevFloatingBannerManager iRevFloatingBannerManager = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        iRevFloatingBannerManager.v5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        IRevFloatingBannerManager iRevFloatingBannerManager2 = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        iRevFloatingBannerManager2.gT0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, IRevFloatingBannerManager.Element.EntryAnim);
        C21211317sq c21211317sq = new C21211317sq();
        RegionId regionId = RegionId.A;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c21211317sq.LIZ.add(new C21210917sm(regionId, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
        RegionId regionId2 = RegionId.B;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        c21211317sq.LIZ.add(new C21210917sm(regionId2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
        View view = new View(scoreboardBannerView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS79S0100000_42(this, 1));
        scoreboardBannerView.addView(view, -1, -1);
        Intrinsics.checkNotNull(scoreboardBannerView);
        C21211017sn c21211017sn = new C21211017sn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, scoreboardBannerView, new C21210817sl(scoreboardBannerView), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c21211317sq);
        this.e = c21211017sn;
        boolean zIsAnchor = this.a.isAnchor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAnchor = ");
        sb.append(zIsAnchor);
        C21223317um.LIZLLL("ScoreboardBannerController", StringBuilderCache.release(sb));
        if (zIsAnchor) {
            ScoreboardBannerView scoreboardBannerView2 = c21211017sn.LIZIZ;
            final InterfaceC21211717su interfaceC21211717su = c21211017sn.LIZJ;
            final C21211317sq<C21210917sm> c21211317sq2 = c21211017sn.LJ;
            final C17Y0 c17y0 = this.b;
            scoreboardBannerView2.setDragCallback(new InterfaceC21211817sv(interfaceC21211717su, c21211317sq2, c17y0) { // from class: X.17sk
                public final InterfaceC21211717su LIZ;
                public final C21211317sq<C21210917sm> LIZIZ;
                public final C17Y0 LIZJ;
                public C1478970oTs LIZLLL;
                public final Rect LJ;
                public Pair<? extends RegionId, C1478970oTs> LJFF;

                @Override // X.InterfaceC21211817sv
                public final void LIZIZ() {
                    this.LIZJ.LJIIJJI().LIZJ(Boolean.FALSE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC21211817sv
                public final void LIZ() {
                    C21210817sl c21210817sl;
                    InterfaceC21211717su interfaceC21211717su2 = this.LIZ;
                    if ((interfaceC21211717su2 instanceof C21210817sl) && (c21210817sl = (C21210817sl) interfaceC21211717su2) != null) {
                        c21210817sl.LIZLLL = C21210517si.LIZ(c21210817sl.LIZ);
                    }
                    this.LIZLLL = this.LIZ.getPos();
                    Iterator it = this.LIZIZ.LIZ.iterator();
                    while (it.hasNext()) {
                        C21210917sm c21210917sm = (C21210917sm) it.next();
                        C17YG.LIZIZ(c21210917sm.LIZJ, c21210917sm.LIZIZ);
                    }
                    this.LJFF = (Pair) this.LIZJ.LJIIIZ().c;
                    this.LIZJ.LJIIJJI().LIZJ(Boolean.TRUE);
                }

                @Override // X.InterfaceC21211817sv
                public final void LIZJ(C1478970oTs offset) {
                    float f;
                    Object next;
                    Intrinsics.checkNotNullParameter(offset, "offset");
                    this.LIZLLL = C21210417sh.LJ(this.LIZLLL, offset);
                    this.LIZ.LIZIZ(this.LJ);
                    Rect rect = new Rect(this.LJ);
                    C21210517si.LIZLLL(rect, C21210417sh.LJFF(this.LIZLLL));
                    Rect currentRect = this.LJ;
                    Intrinsics.checkNotNullParameter(currentRect, "currentRect");
                    float fLIZLLL = C21210417sh.LIZLLL(C21210417sh.LJII(C21210417sh.LIZJ(C21210517si.LIZIZ(rect), C21210517si.LIZIZ(currentRect))));
                    C21211317sq<C21210917sm> c21211317sq3 = this.LIZIZ;
                    c21211317sq3.getClass();
                    HashSet hashSet = c21211317sq3.LIZ;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        if (((InterfaceC21212017sx) next2).LIZ().contains(currentRect)) {
                            arrayList.add(next2);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    float f2 = Float.MIN_VALUE;
                    Pair pair = null;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C21210917sm c21210917sm = (C21210917sm) it2.next();
                        if (c21210917sm.LIZJ.contains(rect)) {
                            pair = TuplesKt.to(c21210917sm, new Rect(rect));
                            break;
                        }
                        Rect rectLIZIZ = c21210917sm.LIZIZ(rect);
                        float fLJI = C21210417sh.LJI(C21210417sh.LIZJ(C21210517si.LIZIZ(rectLIZIZ), C21210517si.LIZIZ(currentRect)), r7) / fLIZLLL;
                        if (fLJI > f2) {
                            pair = TuplesKt.to(c21210917sm, rectLIZIZ);
                            f2 = fLJI;
                        }
                    }
                    if (pair == null) {
                        C1478970oTs c1478970oTsLJII = C21210417sh.LJII(C21210517si.LIZIZ(currentRect));
                        HashSet hashSet2 = this.LIZIZ.LIZ;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            C21210917sm c21210917sm2 = (C21210917sm) it3.next();
                            arrayList2.add(TuplesKt.to(c21210917sm2, c21210917sm2.LIZIZ(currentRect)));
                        }
                        Iterator it4 = arrayList2.iterator();
                        if (!it4.hasNext()) {
                            next = null;
                        } else {
                            next = it4.next();
                            if (it4.hasNext()) {
                                float fLIZ = C21210417sh.LIZ(c1478970oTsLJII, C21210417sh.LJII(C21210517si.LIZIZ((Rect) ((Pair) next).getSecond())));
                                do {
                                    Object next3 = it4.next();
                                    float fLIZ2 = C21210417sh.LIZ(c1478970oTsLJII, C21210417sh.LJII(C21210517si.LIZIZ((Rect) ((Pair) next3).getSecond())));
                                    if (Float.compare(fLIZ, fLIZ2) > 0) {
                                        next = next3;
                                        fLIZ = fLIZ2;
                                    }
                                } while (it4.hasNext());
                            }
                        }
                        Pair pair2 = (Pair) next;
                        if (pair2 == null || (pair = TuplesKt.to(pair2.getFirst(), pair2.getSecond())) == null) {
                            return;
                        }
                    }
                    C21210917sm c21210917sm3 = (C21210917sm) pair.getFirst();
                    Rect objectRect = (Rect) pair.getSecond();
                    C1478970oTs c1478970oTsLJII2 = C21210417sh.LJII(C21210517si.LIZIZ(objectRect));
                    c21210917sm3.getClass();
                    Intrinsics.checkNotNullParameter(objectRect, "objectRect");
                    float fWidth = c21210917sm3.LIZJ.width() - objectRect.width();
                    float fHeight = c21210917sm3.LIZJ.height() - objectRect.height();
                    float f3 = 0.0f;
                    if (fWidth == 0.0f) {
                        f = 0.0f;
                    } else {
                        f = (objectRect.left - c21210917sm3.LIZJ.left) / fWidth;
                    }
                    if (fHeight != 0.0f) {
                        f3 = (objectRect.top - c21210917sm3.LIZJ.top) / fHeight;
                    }
                    C1478970oTs c1478970oTs = new C1478970oTs(f, f3);
                    this.LIZ.LIZ(c1478970oTsLJII2);
                    Pair pair3 = TuplesKt.to(c21210917sm3.LIZ, c1478970oTs);
                    this.LIZJ.LJIIIZ().LIZJ(pair3);
                    Pair<? extends RegionId, C1478970oTs> pair4 = this.LJFF;
                    if (pair4 != null) {
                        this.LIZJ.LJIILL().onNext(TuplesKt.to(pair4, pair3));
                    }
                    this.LJFF = null;
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC21211717su, "bannerView");
                    Intrinsics.checkNotNullParameter(c21211317sq2, "regionManager");
                    Intrinsics.checkNotNullParameter(c17y0, "repository");
                    this.LIZ = interfaceC21211717su;
                    this.LIZIZ = c21211317sq2;
                    this.LIZJ = c17y0;
                    this.LIZLLL = new C1478970oTs(0.0f, 0.0f);
                    this.LJ = new Rect();
                }
            });
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS602S0100000_43(c21211017sn, 11)), c21211017sn.LJFF);
            RxUtilKt.LIZIZ(RxUtilKt.getOnGlobalLayoutObservable(c21211017sn.LIZIZ, true).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c21211017sn, 46), 134)), c21211017sn.LJFF);
        } else {
            RxUtilKt.LIZIZ(RxUtilKt.getOnGlobalLayoutObservable(c21211017sn.LIZIZ, true).switchMap(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 236), 34)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c21211017sn, 47), 134)), c21211017sn.LJFF);
        }
        this.b.LJIIIIZZ().LIZJ(Boolean.FALSE);
        RxUtilKt.LIZIZ(RxUtilKt.getOnGlobalLayoutObservable(scoreboardBannerView, true).map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(scoreboardBannerView, 234), 34)).distinctUntilChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 235), 134)), c21211017sn.LJFF);
        c21211017sn.LIZIZ.setVisibility(8);
    }

    public ScoreboardBannerController(InterfaceC1642330sjM roomDataService, C17Y0 repository, IRevFloatingBannerManager floatingBannerManager, InterfaceC21088717Xu gameService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(floatingBannerManager, "floatingBannerManager");
        Intrinsics.checkNotNullParameter(gameService, "gameService");
        this.a = roomDataService;
        this.b = repository;
        this.c = floatingBannerManager;
        this.d = gameService;
    }

    public static C1478970oTs LIZJ(C21211317sq c21211317sq, ScoreboardBannerView scoreboardBannerView, RegionId regionId, C1478970oTs pos) {
        Object next;
        Iterator it = c21211317sq.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C21210917sm) next).LIZ == regionId) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C21210917sm c21210917sm = (C21210917sm) next;
        if (c21210917sm == null) {
            return C21210517si.LIZ(scoreboardBannerView);
        }
        C17YG.LIZIZ(c21210917sm.LIZJ, c21210917sm.LIZIZ);
        Rect rect = new Rect();
        C17YG.LIZIZ(rect, scoreboardBannerView);
        Intrinsics.checkNotNullParameter(pos, "pos");
        rect.offsetTo(MathKt__MathJVMKt.roundToInt(c21210917sm.LIZJ.left + ((c21210917sm.LIZJ.width() - rect.width()) * pos.LIZIZ().floatValue())), MathKt__MathJVMKt.roundToInt(c21210917sm.LIZJ.top + ((c21210917sm.LIZJ.height() - rect.height()) * pos.LIZJ().floatValue())));
        return C21210417sh.LJII(C21210517si.LIZIZ(rect));
    }
}
