package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.Scene;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.ContainerAbilityType;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxHolderReleaseExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985250bdY extends AbstractC977140bQT implements InterfaceC983900bbN {
    public static final /* synthetic */ int LJIIJ = 0;
    public final C1988107jo LIZIZ;
    public final NearbyPageType LIZJ;
    public final int LIZLLL;
    public GuessLikeRecyclerView LJ;
    public int LJFF;
    public int LJI;
    public final CopyOnWriteArrayList<InterfaceC985390bdm> LJII;
    public C985280bdb LJIIIIZZ;
    public FeedPrerenderManager LJIIIZ;

    @Override // X.AbstractC977140bQT
    public final void LJFF() {
        C984830bcs c984830bcs = NearbyC2FeedLynxHolderReleaseExp.LIZ;
        if (NearbyC2FeedLynxHolderReleaseExp.LIZ(this.LIZJ)) {
            CrashlyticsWrapper.log("NearbyC2FeedMemory", "handlePauseP: release when change tab");
            LIZJ("change_tab");
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJI() {
        C984830bcs c984830bcs = NearbyC2FeedLynxHolderReleaseExp.LIZ;
        if (NearbyC2FeedLynxHolderReleaseExp.LIZ(this.LIZJ) && ((C984830bcs) NearbyC2FeedLynxHolderReleaseExp.LIZIZ.getValue()).LIZ() == 1) {
            if (this.LJFF > 0) {
                CrashlyticsWrapper.log("NearbyC2FeedMemory", "handleResumeP: prerender when back");
                FeedPrerenderManager feedPrerenderManager = this.LJIIIZ;
                if (feedPrerenderManager != null) {
                    feedPrerenderManager.LIZJ(Scene.RELEASE_BACK_TO_FEED, Direction.DOWN);
                }
            }
            this.LJFF = 0;
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJIIIIZZ() {
        InterfaceC985750beM interfaceC985750beM;
        RecyclerView.Adapter adapter;
        GuessLikeAdapter guessLikeAdapter;
        this.LJIIIZ = null;
        this.LJII.clear();
        C985280bdb c985280bdb = this.LJIIIIZZ;
        if (c985280bdb != null) {
            RecyclerView recyclerView = c985280bdb.LIZIZ;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            } else {
                adapter = null;
            }
            if ((adapter instanceof GuessLikeAdapter) && (guessLikeAdapter = (GuessLikeAdapter) adapter) != null) {
                ArrayList<InterfaceC991690bnw> arrayList = guessLikeAdapter.l;
                if (arrayList.contains(c985280bdb)) {
                    Intrinsics.checkNotNull(c985280bdb);
                    arrayList.remove(c985280bdb);
                }
            }
            c985280bdb.LJI = null;
        }
        C991430bnW c991430bnW = this.LIZ.LJ;
        if (c991430bnW != null && (interfaceC985750beM = c991430bnW.h) != null) {
            interfaceC985750beM.SA(InterfaceC983900bbN.class);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:6|(1:44)(1:12)|13|(1:15)(1:43)|16|(1:45)(2:20|(0)(2:23|(0)(2:30|(22:(5:32|(1:34)(1:42)|35|(1:39)|(1:41)(0))|46|(1:48)|49|52|(1:54)|55|(4:57|(6:60|(1:68)(1:64)|65|(3:146|67|150)(1:149)|148|58)|147|69)(1:70)|140|71|(1:73)(1:75)|74|78|(1:80)|81|(4:83|(6:86|(1:94)(1:90)|91|(3:152|93|155)(1:154)|153|84)|151|95)(1:96)|97|(1:116)(4:103|(6:106|(1:114)(1:110)|111|(3:156|113|160)(1:159)|158|104)|157|115)|117|(1:137)(3:121|1c1|133)|138|139)(0))))|142|46|(0)|49|52|(0)|55|(0)(0)|140|71|(0)(0)|74|78|(0)|81|(0)(0)|97|(2:99|116)(0)|117|(2:119|137)(0)|138|139) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.lo.aw.groupon.gue.per1.mem.saa2", "gcacvie", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = kotlin.ResultKt.createFailure(r6);
        kotlin.Result.m1866constructorimpl(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0120, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0121, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.lo.aw.groupon.gue.per1.mem.saa2", "grec7vpoohol3", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = kotlin.ResultKt.createFailure(r6);
        kotlin.Result.m1866constructorimpl(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad A[Catch: all -> 0x00c2, TryCatch #1 {all -> 0x00c2, blocks: (B:46:0x00a9, B:48:0x00ad, B:49:0x00bc), top: B:142:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:71:0x0110, B:73:0x0116, B:74:0x011a), top: B:140:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016d  */
    @Override // X.InterfaceC983900bbN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C985290bdc LIZ() {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C985250bdY.LIZ():X.0bdc");
    }

    @Override // X.InterfaceC983900bbN
    public final int LIZJ(String releaseType) {
        Object recycledViewPool;
        int iLIZIZ;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(releaseType, "releaseType");
        Iterator<InterfaceC985390bdm> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        GuessLikeRecyclerView guessLikeRecyclerView = this.LJ;
        String string = null;
        if (guessLikeRecyclerView != null) {
            recycledViewPool = guessLikeRecyclerView.getRecycledViewPool();
        } else {
            recycledViewPool = null;
        }
        if (recycledViewPool instanceof InterfaceC985370bdk) {
            iLIZIZ = ((InterfaceC985370bdk) recycledViewPool).LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release cost = ");
        sb.append(jCurrentTimeMillis2);
        CrashlyticsWrapper.log("NearbyC2FeedMemory", StringBuilderCache.release(sb));
        C985360bdj c985360bdj = new C985360bdj();
        NearbyPageType nearbyPageType = this.LIZJ;
        String str = ProfileManager.VERSION;
        String str2 = "0";
        if (nearbyPageType == null || !C975920bOV.LIZ(nearbyPageType)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        NearbyPageType nearbyPageType2 = this.LIZJ;
        if (nearbyPageType2 == null || !C975920bOV.LIZ(nearbyPageType2) || !NearbyC2MultiTabOptExperiment.LIZLLL()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        NearbyPageType nearbyPageType3 = this.LIZJ;
        if (nearbyPageType3 != null) {
            if (!C975920bOV.LIZ(nearbyPageType3) || !NearbyC2MultiTabOptExperiment.LIZJ().LJI()) {
                str = "0";
            }
            str2 = str;
        }
        Pair[] pairArr = new Pair[9];
        NearbyPageType nearbyPageType4 = this.LIZJ;
        if (nearbyPageType4 != null) {
            string = Integer.valueOf(nearbyPageType4.getServerCode()).toString();
        }
        pairArr[0] = TuplesKt.to("page_type", string);
        pairArr[1] = TuplesKt.to("release_type", releaseType);
        pairArr[2] = TuplesKt.to("release_count", String.valueOf(iLIZIZ));
        pairArr[3] = TuplesKt.to("release_cost", String.valueOf(jCurrentTimeMillis2));
        pairArr[4] = TuplesKt.to("lynx_count", String.valueOf(iLIZIZ));
        pairArr[5] = TuplesKt.to("tab_id", String.valueOf(this.LIZLLL));
        pairArr[6] = TuplesKt.to("is_multi_tab", obj);
        pairArr[7] = TuplesKt.to("is_share_recycled_pool", obj2);
        pairArr[8] = TuplesKt.to("is_share_prerender_pool", str2);
        c985360bdj.LIZLLL(MapsKt__MapsKt.mutableMapOf(pairArr), NearbyMonitorParameterType.CATEGORY);
        c985360bdj.report();
        Iterator<InterfaceC985390bdm> it2 = this.LJII.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(releaseType);
        }
        this.LJI += iLIZIZ;
        this.LJFF = iLIZIZ;
        return iLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C985250bdY(C977370bQq containerPerfContext, C1988107jo config) {
        NearbyPageType pageType;
        int i;
        C991020bmr c991020bmr;
        C991430bnW c991430bnW;
        InterfaceC985750beM interfaceC985750beM;
        super(containerPerfContext);
        Intrinsics.checkNotNullParameter(containerPerfContext, "containerPerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        C977220bQb c977220bQb = containerPerfContext.LIZIZ;
        if (c977220bQb != null && (c991430bnW = c977220bQb.LJFF) != null && (interfaceC985750beM = c991430bnW.h) != null) {
            pageType = interfaceC985750beM.getPageType();
        } else {
            pageType = null;
        }
        this.LIZJ = pageType;
        this.LJFF = -1;
        this.LJII = new CopyOnWriteArrayList<>();
        C991430bnW c991430bnW2 = containerPerfContext.LJ;
        if (c991430bnW2 != null && (c991020bmr = c991430bnW2.e) != null) {
            i = c991020bmr.LJI;
        } else {
            i = 0;
        }
        this.LIZLLL = i;
    }

    @Override // X.AbstractC977140bQT
    public final void LJ(C991430bnW guessLikeContext, GuessLikeRecyclerView guessLikeRecyclerView) {
        C985740beL c985740beL;
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LJ = guessLikeRecyclerView;
        if (this.LIZIZ.LIZ() == 1) {
            Object obj = ((LinkedHashMap) this.LIZ.LIZJ).get(ContainerAbilityType.SCROLL_PRERENDER);
            FeedPrerenderManager feedPrerenderManager = null;
            if ((obj instanceof C985740beL) && (c985740beL = (C985740beL) obj) != null) {
                feedPrerenderManager = c985740beL.LIZJ;
            }
            this.LJIIIZ = feedPrerenderManager;
            C985280bdb c985280bdb = new C985280bdb(guessLikeRecyclerView, guessLikeContext);
            this.LJIIIIZZ = c985280bdb;
            c985280bdb.LJIIIIZZ = this.LJIIIZ;
            InterfaceC985750beM interfaceC985750beM = guessLikeContext.h;
            if (interfaceC985750beM != null) {
                interfaceC985750beM.TQ(InterfaceC983900bbN.class, this);
            }
        }
    }
}
