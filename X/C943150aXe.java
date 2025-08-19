package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.xsearch.livereplay.SearchLiveReplayCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS64S0301000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943150aXe extends FrameLayout implements C0Y8S, InterfaceC942950aXK, InterfaceC942990aXO, InterfaceC873680Y9b, InterfaceC889180Ynh {
    public boolean a;
    public int b;
    public boolean c;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> d;
    public String e;
    public final List<String> f;
    public C943170aXg g;
    public final Lazy h;
    public C0Y4L i;
    public C943070aXW j;
    public final Lazy k;

    @Override // X.InterfaceC942950aXK
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZJ() {
    }

    @Override // X.InterfaceC942950aXK
    public final void LJ() {
    }

    @Override // X.InterfaceC942990aXO
    public final void LJI() {
    }

    @Override // X.InterfaceC942950aXK
    public final void LJIIL(long j, boolean z) {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC942950aXK
    public final void onBind() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onDestroy() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onIdle() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onInit() {
    }

    public final boolean getOutCorner() {
        return this.a;
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return this.b;
    }

    @Override // X.InterfaceC942990aXO
    public final void LIZ() {
        LJIJI(1);
    }

    @Override // X.InterfaceC942950aXK
    public final void LJFF() {
        getLiveReplayCore().LIZJ();
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return getLiveReplayCore();
    }

    @Override // X.InterfaceC942990aXO
    public final void LJIIJJI() {
        LJIJI(2);
    }

    @Override // X.InterfaceC942990aXO
    public final void LJIILJJIL() {
        LJIJI(0);
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-replay-video", null);
    }

    public final Aweme getMAweme() {
        return getDataProvider().f;
    }

    public final a0 getMScrollStateManager() {
        return getDataProvider().b;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        return getDataProvider().c;
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return getMScrollStateObserver();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    public final void LJIJ() {
        getMediaPlayHelper().LJLJLLL(50L);
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJJLI();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        getMediaPlayHelper().LJLJLLL(0L);
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return getLiveReplayCore().LJJLIIIJLLLLLLLZ();
    }

    public final C942930aXI getDataProvider() {
        return (C942930aXI) this.h.getValue();
    }

    public final SearchLiveReplayCore getLiveReplayCore() {
        return (SearchLiveReplayCore) this.k.getValue();
    }

    @Override // X.InterfaceC942950aXK
    public final void onFinish() {
        LJIILLIIL("ended", new HashMap());
    }

    @Override // X.InterfaceC942950aXK
    public final void onFirstFrame() {
        LJIILLIIL("play", new HashMap());
    }

    @Override // X.InterfaceC942950aXK
    public final void onPause() {
        LJIILLIIL("pause", new HashMap());
    }

    @Override // X.InterfaceC942950aXK
    public final void onPlaying() {
        LJIILLIIL("play", new HashMap());
    }

    @Override // X.InterfaceC942950aXK
    public final void onStop() {
        LJIILLIIL("stop", new HashMap());
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.onDestroy();
        }
    }

    private final InterfaceC872110Y3a getMediaPlayHelper() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a == null) {
            ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(this, 681);
            C0Y9O c0y9o = new C0Y9O();
            aLambdaS906S0100000_22.invoke(c0y9o);
            LJIILL(c0y9o);
            return c0y9o;
        }
        return interfaceC872110Y3a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String aid;
        int iHashCode;
        C872320Y3v c872320Y3v;
        super.onAttachedToWindow();
        if (this.c) {
            releaseMedia();
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
            if (c0yssLIZ != null) {
                a0 a0Var = c0yssLIZ.LIZ;
                a0Var.LJIJI(getMScrollStateObserver());
                setMScrollStateManager(a0Var);
                C942930aXI dataProvider = getDataProvider();
                InterfaceC872300Y3t interfaceC872300Y3t = c0yssLIZ.LIZIZ;
                dataProvider.f2744m = interfaceC872300Y3t;
                C0Y4L c0y4l = dataProvider.o;
                Fragment containerFragment = null;
                if (c0y4l != null) {
                    if (interfaceC872300Y3t != null) {
                        containerFragment = interfaceC872300Y3t.getContainerFragment();
                    }
                    c0y4l.LIZIZ = containerFragment;
                }
                C0Y11 c0y11 = getDataProvider().a;
                if ((c0y11 instanceof C872320Y3v) && (c872320Y3v = (C872320Y3v) c0y11) != null) {
                    c872320Y3v.b = c0yssLIZ.LIZJ;
                }
            }
            SearchMediaCenter.LIZ.LJIILJJIL(getLiveReplayCore());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(" register ");
            ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
            if (mScrollStateObserver != null) {
                iHashCode = mScrollStateObserver.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            StringBuilderCache.release(sb);
        }
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        Aweme mAweme = getMAweme();
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        concurrentHashMap.put(aid, new WeakReference<>(getDataProvider().g));
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.d = function2;
    }

    public final void setOutCorner(boolean z) {
        this.a = z;
    }

    private final void setMAweme(Aweme aweme) {
        getDataProvider().f = aweme;
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (this.b == i) {
            this.b = -1;
        }
    }

    public final void setMScrollStateManager(a0 a0Var) {
        getDataProvider().b = a0Var;
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        getDataProvider().c = scrollStateObserver;
    }

    public void setMuted(boolean z) {
        getLiveReplayCore().setMute(z);
    }

    public void setRepeat(boolean z) {
        getLiveReplayCore().setRepeat(z);
    }

    public void setStartPosition(long j) {
        getLiveReplayCore().setStartPosition(j);
    }

    public final void setZoomingEnable(boolean z) {
        getLiveReplayCore().setZoomingEnable$search_release(z);
    }

    public final void LJIILL(C0Y9O c0y9o) {
        C0YD0 c0yd0LIZIZ;
        getDataProvider().d = c0y9o;
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null && (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b)) != null) {
            c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
        }
    }

    @Override // X.InterfaceC942950aXK
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LJIILLIIL("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", info)));
    }

    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        getLiveReplayCore().setFitType(Intrinsics.areEqual(objectFit, "fill") ? 1 : 0);
    }

    public final void LJIJI(int i) {
        ReplayPaidInfo replayPaidInfo;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        Aweme mAweme = getMAweme();
        if (mAweme != null && (episodeStruct = mAweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null) {
            replayPaidInfo = episode.replayPaidInfo;
        } else {
            replayPaidInfo = null;
        }
        if (i == 0) {
            if (replayPaidInfo != null) {
                replayPaidInfo.mockViewRight(true);
            }
        } else if (replayPaidInfo != null) {
            replayPaidInfo.mockViewRight(false);
        }
        LJIILLIIL("paidstatusupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("paidStatus", Integer.valueOf(i))));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.liv101.SearchLiveReplayForLynx", "com_ss_android_ugc_aweme_xsearch_livereplay_SearchLiveReplayForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Fragment containerFragment;
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        C0Y4L c0y4l = new C0Y4L();
        this.i = c0y4l;
        c0y4l.LIZIZ(btmInfo);
        C942930aXI dataProvider = getDataProvider();
        C0Y4L c0y4l2 = this.i;
        dataProvider.o = c0y4l2;
        if (c0y4l2 != null) {
            c0y4l2.LIZ = dataProvider.n;
            InterfaceC872300Y3t interfaceC872300Y3t = dataProvider.f2744m;
            if (interfaceC872300Y3t != null) {
                containerFragment = interfaceC872300Y3t.getContainerFragment();
            } else {
                containerFragment = null;
            }
            c0y4l2.LIZIZ = containerFragment;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C943150aXe(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.c = true;
        this.f = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"timeupdate", "paidstatusupdate"});
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 787));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS64S0301000_22(context, (AttributeSet) null, 0, this, 0));
        C942930aXI dataProvider = getDataProvider();
        ItemMobParam.LJLIL.getClass();
        dataProvider.g = new ItemMobParam();
        setMScrollStateObserver(C0Y9P.LIZ(new ALambdaS906S0100000_22(this, 682)));
        getDataProvider().a = new C872320Y3v(getLiveReplayCore());
    }

    public void setAutoPlay(boolean z) {
        int iHashCode;
        this.c = z;
        if (!z) {
            InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
            if (interfaceC872110Y3a != null) {
                interfaceC872110Y3a.onDestroy();
            }
            SearchMediaCenter.LIZ.LJIJ(getLiveReplayCore());
            a0 mScrollStateManager = getMScrollStateManager();
            if (mScrollStateManager != null) {
                mScrollStateManager.LJIJJ(getMScrollStateObserver());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(" unregister ");
            ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
            if (mScrollStateObserver != null) {
                iHashCode = mScrollStateObserver.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            StringBuilderCache.release(sb);
        }
    }

    public void setAwemeIndex(C943170aXg awemeIndex) {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        ItemMobParam itemMobParam;
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        this.g = awemeIndex;
        getDataProvider().e = awemeIndex.LIZ;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && awemeIndex.LIZIZ < awemeList.size()) {
            Aweme aweme = awemeList.get(awemeIndex.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
            Aweme aweme2 = aweme;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            releaseMedia();
            getLiveReplayCore().LIZLLL(aweme2);
            getLiveReplayCore().LIZJ();
            C878160YQh.LIZ.getClass();
            ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            C942930aXI dataProvider = getDataProvider();
            if (dataProvider != null) {
                itemMobParam = dataProvider.g;
            } else {
                itemMobParam = null;
            }
            concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
            setMAweme(aweme2);
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0aXh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ScrollStateObserver mScrollStateObserver = this.a.getMScrollStateObserver();
                    if (mScrollStateObserver != null) {
                        mScrollStateObserver.LJIIIZ();
                    }
                    a0 mScrollStateManager = this.a.getMScrollStateManager();
                    if (mScrollStateManager != null) {
                        mScrollStateManager.LJII();
                    }
                }
            });
        }
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map = new HashMap();
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            if (entry.getValue() != null) {
                if (entry.getValue() instanceof JavaOnlyMap) {
                    map.put(entry.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue()));
                } else {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        ItemMobParam itemMobParam = getDataProvider().g;
        if (itemMobParam != null) {
            itemMobParam.LJJIIJZLJL = map;
        }
    }

    public void setSessionId(int i) {
        ItemMobParam itemMobParam;
        this.b = i;
        C943070aXW c943070aXW = this.j;
        if (c943070aXW != null) {
            c943070aXW.b = i;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            if (c0yd0LIZIZ != null) {
                c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
                c0yd0LIZIZ.LJIIIZ(new WeakReference<>(getLiveReplayCore()));
            }
        } else if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(getLiveReplayCore()));
        }
        Map<String, String> map = null;
        if (c0yd0LIZIZ != null) {
            itemMobParam = c0yd0LIZIZ.LIZLLL;
        } else {
            itemMobParam = null;
        }
        ItemMobParam itemMobParam2 = getDataProvider().g;
        if (itemMobParam2 != null) {
            map = itemMobParam2.LJJIIJZLJL;
        }
        if (itemMobParam != null) {
            if (map != null) {
                itemMobParam.LJJIIJZLJL = map;
            }
            getDataProvider().g = itemMobParam;
        }
        C943170aXg c943170aXg = this.g;
        if (c943170aXg != null) {
            setAwemeIndex(c943170aXg);
        }
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZLLL(long j, long j2) {
        LJIILLIIL("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Long.valueOf(j))));
    }

    public final void LJIILLIIL(String str, Map<String, ? extends Object> map) {
        C0YD0 c0yd0LIZIZ;
        InterfaceC872170Y3g interfaceC872170Y3g;
        InterfaceC872170Y3g interfaceC872170Y3g2;
        C0YD0 c0yd0LIZIZ2;
        InterfaceC872170Y3g interfaceC872170Y3g3;
        if ((!TextUtils.equals(this.e, str)) || this.f.contains(str)) {
            this.e = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.d;
            if (function2 != null) {
                function2.invoke(str, map);
            }
            String aid = null;
            switch (str.hashCode()) {
                case 3443508:
                    if (!str.equals("play") || (c0yd0LIZIZ2 = C876030YIc.LIZ.LIZIZ(this.b)) == null || (interfaceC872170Y3g3 = c0yd0LIZIZ2.LJIJJLI) == null) {
                        return;
                    }
                    Aweme mAweme = getMAweme();
                    if (mAweme != null) {
                        aid = mAweme.getAid();
                    }
                    interfaceC872170Y3g3.LIZ(aid);
                    return;
                case 3540994:
                    if (!str.equals("stop")) {
                        return;
                    }
                    break;
                case 96651962:
                    if (!str.equals("ended") || (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b)) == null || (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) == null) {
                        return;
                    }
                    Aweme mAweme2 = getMAweme();
                    if (mAweme2 != null) {
                        aid = mAweme2.getAid();
                    }
                    interfaceC872170Y3g.LIZJ(aid);
                    return;
                case 106440182:
                    if (!str.equals("pause")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            C0YD0 c0yd0LIZIZ3 = C876030YIc.LIZ.LIZIZ(this.b);
            if (c0yd0LIZIZ3 == null || (interfaceC872170Y3g2 = c0yd0LIZIZ3.LJIJJLI) == null) {
                return;
            }
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null) {
                mAweme3.getAid();
            }
            interfaceC872170Y3g2.onPlayPause();
        }
    }
}
