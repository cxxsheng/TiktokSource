package X;

import X.C0YBA;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Outline;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.metrics.SearchLivePatchMonitorEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.settings.SearchLynxVideoBtmEnableSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.xsearch.abtest.FixSearchLynxAutoPlayBug;
import com.ss.android.ugc.aweme.xsearch.live.SearchLiveCoreForLynxWithPatch;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Y9B, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9B extends SearchPatchDataCardForLynx implements InterfaceC909250Zey, InterfaceC873680Y9b, C0Y8S, InterfaceC889180Ynh {
    public boolean d;
    public int e;
    public boolean f;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> g;
    public String h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public C0YBA l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2548m;
    public C0Y9F n;
    public boolean o;
    public float p;
    public boolean q;
    public final TransmitHandler r;
    public final C0Y9E s;

    /* renamed from: t, reason: collision with root package name */
    public C0Y4L f2549t;

    @Override // X.InterfaceC909250Zey
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZJ() {
    }

    @Override // X.InterfaceC909250Zey
    public final void LJ() {
        this.f2548m = true;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LLJJ(Bundle bundle) {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC909250Zey
    public final void onBind() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onInit() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onPlaying() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onStop() {
    }

    public final void setPaidStatus(Integer num) {
    }

    public final void setStartPlayTime(float f) {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public int getLynxSessionId() {
        return this.e;
    }

    public final boolean getOutCorner() {
        return this.d;
    }

    @Override // X.InterfaceC909250Zey
    public final void LJFF() {
        getLiveCore().LIZIZ();
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return getLiveCore();
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-live", null);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public InterfaceC872350Y3y<Aweme> getDataObserver() {
        return getLiveCore();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public View getItemView() {
        return getDataProvider().r;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public Aweme getMAweme() {
        return getDataProvider().f;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public a0 getMScrollStateManager() {
        return getDataProvider().b;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        return getDataProvider().c;
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return getMScrollStateObserver();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIZILJ();
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return getLynxSessionId();
    }

    private final C0X38 getCustomCover() {
        return (C0X38) this.k.getValue();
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

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJJLI();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(0L);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return getLiveCore().LJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public Integer getAwemeIndex() {
        C0Y9F c0y9f = this.n;
        if (c0y9f != null) {
            return Integer.valueOf(c0y9f.LIZIZ);
        }
        return null;
    }

    public final C0Y9M getDataProvider() {
        return (C0Y9M) this.j.getValue();
    }

    public final SearchLiveCoreForLynxWithPatch getLiveCore() {
        return (SearchLiveCoreForLynxWithPatch) this.i.getValue();
    }

    public final Integer getPaidStatus() {
        return getLiveCore().getPaidLiveStatus();
    }

    @Override // X.InterfaceC909250Zey
    public final void onDestroy() {
        if (this.o) {
            QmiHandler.removeCallbacks2(this.r, this.s);
            this.q = true;
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onLoading() {
        LJIJI("loading", new HashMap());
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.onDestroy();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFinish() {
        this.f2548m = true;
        getLiveCore().LJJIJ(true);
        LJIJI("ended", new HashMap());
    }

    @Override // X.InterfaceC909250Zey
    public final void onIdle() {
        if (!this.d && getContext() != null) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: X.0Y9D
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(this.LIZ.getContext(), 2.0f));
                }
            });
            setClipToOutline(true);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPause() {
        this.f2548m = true;
        getLiveCore().LJJIJ(false);
        LJIJI("stop", new HashMap());
        if (this.o) {
            QmiHandler.removeCallbacks2(this.r, this.s);
        }
    }

    public final void LJIIZILJ() {
        int iHashCode;
        SearchMediaCenter.LIZ.LJIJ(getLiveCore());
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.onDestroy();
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
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        Room roomLIZ;
        Aweme aweme = getDataProvider().f;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        if ((roomLIZ == null || !roomLIZ.isOfficialChannelRoom) && this.f2548m) {
            this.f2548m = false;
            getLiveCore().LJIILLIIL(true);
        }
        LJIJI("play", new HashMap());
        if (this.o) {
            if (!this.q) {
                LJIIIZ();
            } else {
                this.r.postDelayed(this.s, (long) (this.p * 1000));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String aid;
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        int iHashCode;
        Fragment containerFragment;
        super.onAttachedToWindow();
        if (this.f) {
            releaseMedia();
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
            C0Y11 c0y11 = null;
            if (c0yssLIZ != null) {
                a0Var = c0yssLIZ.LIZ;
            } else {
                a0Var = null;
            }
            setMScrollStateManager(a0Var);
            C0Y9M dataProvider = getDataProvider();
            if (c0yssLIZ != null) {
                interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            } else {
                interfaceC872300Y3t = null;
            }
            dataProvider.q = interfaceC872300Y3t;
            C0Y4L c0y4l = dataProvider.s;
            if (c0y4l != null) {
                if (interfaceC872300Y3t != null) {
                    containerFragment = interfaceC872300Y3t.getContainerFragment();
                } else {
                    containerFragment = null;
                }
                c0y4l.LIZIZ = containerFragment;
            }
            if (getDataProvider().a instanceof C872320Y3v) {
                C0Y11 c0y112 = getDataProvider().a;
                Intrinsics.checkNotNull(c0y112, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.dynamic.SearchLynxPlayObserver");
                C872320Y3v c872320Y3v = (C872320Y3v) c0y112;
                if (c0yssLIZ != null) {
                    c0y11 = c0yssLIZ.LIZJ;
                }
                c872320Y3v.b = c0y11;
            }
            SearchMediaCenter.LIZ.LJIILJJIL(getLiveCore());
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
            a0 mScrollStateManager = getMScrollStateManager();
            if (mScrollStateManager != null) {
                mScrollStateManager.LJIJI(getMScrollStateObserver());
            }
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
        this.g = function2;
    }

    public final void setIsPlayClip(boolean z) {
        this.o = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public void setLynxSessionId(int i) {
        this.e = i;
    }

    public final void setOutCorner(boolean z) {
        this.d = z;
    }

    public final void setPlayClipDuration(float f) {
        this.p = f;
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void refreshStreamUrl(IRoom iRoom) {
        getLiveCore().LJJIII(iRoom);
    }

    public void setAutoPlay(boolean z) {
        this.f = z;
        if (!z) {
            LJIIZILJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public void setMAweme(Aweme aweme) {
        getDataProvider().f = aweme;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public void setMScrollStateManager(a0 a0Var) {
        getDataProvider().b = a0Var;
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        getDataProvider().c = scrollStateObserver;
    }

    public void setMuted(boolean z) {
        getLiveCore().setMute(z);
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (getLynxSessionId() == i) {
            setLynxSessionId(-1);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public final void LJIIJJI(Aweme aweme) {
        if (aweme != null) {
            this.f2548m = true;
            getLiveCore().LIZJ(aweme);
            getLiveCore().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public final void LJIIL(Aweme data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJIIL(data);
        if (!data.isBrief) {
            SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
            searchLivePatchMonitorEvent.LJLJL("receive_data");
            searchLivePatchMonitorEvent.post();
        }
    }

    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        SearchLiveCoreForLynxWithPatch liveCore = getLiveCore();
        int i = 0;
        if (!Intrinsics.areEqual(objectFit, "fill") && Intrinsics.areEqual(objectFit, "fit")) {
            i = 1;
        }
        liveCore.setFitType(i);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.l.sea216", "com_ss_android_ugc_aweme_xsearch_live_SearchLiveForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAwemeIndex(C0Y9F awemeIndex) {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        this.n = awemeIndex;
        getDataProvider().e = awemeIndex.LIZ;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && awemeIndex.LIZIZ < awemeList.size()) {
            Aweme aweme = awemeList.get(awemeIndex.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
            bind(aweme);
        }
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Fragment containerFragment;
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        C0Y4L c0y4l = new C0Y4L();
        this.f2549t = c0y4l;
        c0y4l.LIZIZ(btmInfo);
        C0Y9M dataProvider = getDataProvider();
        C0Y4L c0y4l2 = this.f2549t;
        dataProvider.s = c0y4l2;
        if (c0y4l2 != null) {
            c0y4l2.LIZ = dataProvider.r;
            InterfaceC872300Y3t interfaceC872300Y3t = dataProvider.q;
            if (interfaceC872300Y3t != null) {
                containerFragment = interfaceC872300Y3t.getContainerFragment();
            } else {
                containerFragment = null;
            }
            c0y4l2.LIZIZ = containerFragment;
        }
    }

    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        C0X38 customCover = getCustomCover();
        customCover.getClass();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(poster, CollectionsKt__CollectionsJVMKt.listOf(poster)));
        lightenImageRequestBuilderLoad.callerId("AwemeCardListAdapter");
        lightenImageRequestBuilderLoad.into(customCover.LIZIZ);
        lightenImageRequestBuilderLoad.display();
        getDataProvider().l = getCustomCover();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public final void LJIILLIIL(Aweme aweme) {
        ItemMobParam itemMobParam;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        releaseMedia();
        this.f2548m = true;
        getLiveCore().LIZJ(aweme);
        getLiveCore().LIZIZ();
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        C0Y9M dataProvider = getDataProvider();
        if (dataProvider != null) {
            itemMobParam = dataProvider.g;
        } else {
            itemMobParam = null;
        }
        concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
        setMAweme(aweme);
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0Y9K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ScrollStateObserver scrollStateObserverLJII;
                Integer numValueOf;
                C0Y9M dataProvider2;
                ScrollStateObserver scrollStateObserver;
                if (((Boolean) FixSearchLynxAutoPlayBug.LIZ.getValue()).booleanValue() && (dataProvider2 = this.a.getDataProvider()) != null && (scrollStateObserver = dataProvider2.c) != null) {
                    scrollStateObserver.LJIIIZ();
                }
                a0 mScrollStateManager = this.a.getMScrollStateManager();
                String str = null;
                if (mScrollStateManager != null) {
                    scrollStateObserverLJII = mScrollStateManager.LJII();
                } else {
                    scrollStateObserverLJII = null;
                }
                if (scrollStateObserverLJII == null) {
                    C1181120gjT.LIZ("SearchLiveForLynx", "surface_available observer is null");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surface_available observer: ");
                    sb.append(Reflection.getOrCreateKotlinClass(scrollStateObserverLJII.getClass()).getSimpleName());
                    C1181120gjT.LIZLLL("SearchLiveForLynx", StringBuilderCache.release(sb));
                }
                ItemMobParam itemMobParam2 = this.a.getDataProvider().g;
                SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
                searchLivePatchMonitorEvent.LJLJL("surface_available");
                if (itemMobParam2 != null) {
                    numValueOf = Integer.valueOf(itemMobParam2.LJIIZILJ);
                } else {
                    numValueOf = null;
                }
                searchLivePatchMonitorEvent.LJJLIIJ(numValueOf);
                if (itemMobParam2 != null) {
                    str = itemMobParam2.LJII;
                }
                searchLivePatchMonitorEvent.LJJIJIIJI(str);
                searchLivePatchMonitorEvent.post();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchPatchDataCardForLynx
    public final void bind(Aweme aweme) {
        InterfaceC873380Y7x interfaceC873380Y7x;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        String str = null;
        if (c0yd0LIZIZ != null) {
            interfaceC873380Y7x = c0yd0LIZIZ.LJIJJ;
        } else {
            interfaceC873380Y7x = null;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.bind(aweme);
        ItemMobParam itemMobParam = getDataProvider().g;
        boolean z = this.b;
        boolean z2 = this.a;
        SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
        searchLivePatchMonitorEvent.LJLJL("card_bind");
        searchLivePatchMonitorEvent.LJJI("is_origin_brief", String.valueOf(z ? 1 : 0));
        searchLivePatchMonitorEvent.LJJI("is_brief", String.valueOf(z2 ? 1 : 0));
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchLivePatchMonitorEvent.LJJLIIJ(numValueOf);
        if (itemMobParam != null) {
            str = itemMobParam.LJII;
        }
        searchLivePatchMonitorEvent.LJJIJIIJI(str);
        searchLivePatchMonitorEvent.post();
        if (interfaceC873380Y7x != null) {
            interfaceC873380Y7x.Cy(TraceType.LYNX_LIVE_CARD_BIND, jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        String schema;
        DynamicPatch dynamicPatch;
        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ()) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
            if (c0yd0LIZIZ == null || (dynamicPatch = c0yd0LIZIZ.LIZ) == null || (schema = dynamicPatch.getSchema()) == null) {
                schema = "";
            }
            List<String> listLIZ = C407190Fr8.LIZ().LIZ();
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) it.next(), false, 2, (Object) null)) {
                        LJIIIZ();
                        a0 mScrollStateManager = getMScrollStateManager();
                        if (mScrollStateManager != null) {
                            mScrollStateManager.LIZIZ();
                        }
                        a0 mScrollStateManager2 = getMScrollStateManager();
                        if (mScrollStateManager2 != null) {
                            mScrollStateManager2.LJFF();
                        }
                    }
                }
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // X.InterfaceC909250Zey
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LJIJI("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", info)));
        if (StringsKt__StringsKt.contains$default((CharSequence) info, (CharSequence) "prepare_failed", false, 2, (Object) null)) {
            return;
        }
        Exception exc = new Exception(info);
        JSONObject customInfo = getCustomInfo();
        SearchJson.LIZ.getClass();
        SearchJson.LJFF(customInfo, PushMessageHelper.ERROR_TYPE, "play error");
        SearchJson.LJFF(customInfo, "error_desc", "search-live 播放错误");
        SearchJson.LJFF(customInfo, "error_detail", info);
        C2291071EfG.LIZLLL(this, exc, customInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Y9E] */
    public C0Y9B(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final AttributeSet attributeSet = null;
        final int i = 0;
        this.e = -1;
        this.f = true;
        this.i = LazyKt__LazyJVMKt.lazy(new Function0<SearchLiveCoreForLynxWithPatch>() { // from class: com.ss.android.ugc.aweme.xsearch.live.SearchLiveForLynx$liveCore$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SearchLiveCoreForLynxWithPatch invoke() {
                SearchLiveCoreForLynxWithPatch searchLiveCoreForLynxWithPatch = new SearchLiveCoreForLynxWithPatch(context, attributeSet, i);
                this.l = new C0YBA(searchLiveCoreForLynxWithPatch.getDataProvider());
                searchLiveCoreForLynxWithPatch.LIZ(new ALambdaS852S0100000_21(this, 1081));
                searchLiveCoreForLynxWithPatch.LIZ(new ALambdaS852S0100000_21(this, 1082));
                this.addView(searchLiveCoreForLynxWithPatch);
                return searchLiveCoreForLynxWithPatch;
            }
        });
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1073));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1072));
        this.f2548m = true;
        this.q = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchLiveForLynx_<init>_handler");
        this.r = transmitHandler;
        this.s = new Runnable() { // from class: X.0Y9E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0Y9B c0y9b = this.a;
                c0y9b.q = false;
                c0y9b.LJIIIZ();
                EventBusWrapper.post(new C883320YeF(4, "SearchLiveForLynx", 0));
            }
        };
        C0Y9M dataProvider = getDataProvider();
        ItemMobParam.LJLIL.getClass();
        dataProvider.g = new ItemMobParam();
        ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 241);
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver = new SearchAutoPlayScrollStateObserver() { // from class: X.0Y9G
        };
        aLambdaS905S0100000_21.invoke(searchAutoPlayScrollStateObserver);
        setMScrollStateObserver(searchAutoPlayScrollStateObserver);
        getDataProvider().a = new C872320Y3v(getLiveCore());
        C0Y9M dataProvider2 = getDataProvider();
        dataProvider2.r = this;
        C0Y4L c0y4l = dataProvider2.s;
        if (c0y4l != null) {
            c0y4l.LIZ = this;
        }
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        final String str;
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            if (entry.getValue() != null) {
                if (entry.getValue() instanceof JavaOnlyMap) {
                    map2.put(entry.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue()));
                } else {
                    map2.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        if (SearchLynxVideoBtmEnableSettings.isOpen() && map2.keySet().contains("btm") && (str = (String) map2.get("btm")) != null) {
            ItemMobParam itemMobParam = getDataProvider().g;
            if (itemMobParam != null) {
                itemMobParam.LJJLJLI = str;
            }
            map2.remove("btm");
            ItemMobParam itemMobParam2 = getDataProvider().g;
            if (itemMobParam2 == null || (map = itemMobParam2.LJJLJ) == null || map.isEmpty()) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    ItemMobParam itemMobParam3 = getDataProvider().g;
                    if (itemMobParam3 != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        itemMobParam3.LJJLJ = btmSDK.createReportParams(str, pageFinderVia);
                    }
                } else {
                    addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y9C
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            this.removeOnAttachStateChangeListener(this);
                            ItemMobParam itemMobParam4 = this.getDataProvider().g;
                            if (itemMobParam4 != null) {
                                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                String str2 = str;
                                PageFinder pageFinderVia2 = PageFinder.via((View) this);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                itemMobParam4.LJJLJ = btmSDK2.createReportParams(str2, pageFinderVia2);
                            }
                        }
                    });
                }
            }
        }
        ItemMobParam itemMobParam4 = getDataProvider().g;
        if (itemMobParam4 != null) {
            itemMobParam4.LJJIIJZLJL = map2;
        }
    }

    public void setSessionId(int i) {
        ItemMobParam itemMobParam;
        Map<String, String> map;
        String str;
        C0Y9X c0y9x;
        ItemMobParam itemMobParam2;
        ItemMobParam itemMobParam3;
        setLynxSessionId(i);
        C0YBA c0yba = this.l;
        if (c0yba != null) {
            c0yba.b = getLynxSessionId();
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().d;
        if (interfaceC872110Y3a != null) {
            if (c0yd0LIZIZ != null) {
                c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
                c0yd0LIZIZ.LJIIIZ(new WeakReference<>(getLiveCore()));
            }
        } else if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(getLiveCore()));
        }
        Map<String, ? extends Object> map2 = null;
        if (c0yd0LIZIZ != null) {
            itemMobParam = c0yd0LIZIZ.LIZLLL;
        } else {
            itemMobParam = null;
        }
        ItemMobParam itemMobParam4 = getDataProvider().g;
        if (itemMobParam4 != null) {
            map = itemMobParam4.LJJIIJZLJL;
        } else {
            map = null;
        }
        C0Y9M dataProvider = getDataProvider();
        if (dataProvider != null && (itemMobParam3 = dataProvider.g) != null) {
            str = itemMobParam3.LJJLJLI;
        } else {
            str = null;
        }
        C0Y9M dataProvider2 = getDataProvider();
        if (dataProvider2 != null && (itemMobParam2 = dataProvider2.g) != null) {
            map2 = itemMobParam2.LJJLJ;
        }
        if (itemMobParam != null) {
            if (map != null) {
                itemMobParam.LJJIIJZLJL = map;
            }
            if (str != null) {
                itemMobParam.LJJLJLI = str;
            }
            if (map2 != null) {
                itemMobParam.LJJLJ = map2;
            }
            getDataProvider().g = itemMobParam;
        }
        C0Y9F c0y9f = this.n;
        if (c0y9f != null) {
            setAwemeIndex(c0y9f);
        }
        if (c0yd0LIZIZ != null) {
            ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
            if ((mScrollStateObserver instanceof C0Y9X) && (c0y9x = (C0Y9X) mScrollStateObserver) != null) {
                c0y9x.j = !C882290Yca.LIZJ(c0yd0LIZIZ);
            }
        }
    }

    public final void LJIJI(String str, Map<String, ? extends Object> map) {
        C0YD0 c0yd0LIZIZ;
        InterfaceC872170Y3g interfaceC872170Y3g;
        InterfaceC872170Y3g interfaceC872170Y3g2;
        String aid;
        if (!TextUtils.equals(this.h, str)) {
            this.h = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.g;
            if (function2 != null) {
                function2.invoke(str, map);
            }
            if (Intrinsics.areEqual(str, "play")) {
                C0YD0 c0yd0LIZIZ2 = C876030YIc.LIZ.LIZIZ(getLynxSessionId());
                if (c0yd0LIZIZ2 != null && (interfaceC872170Y3g2 = c0yd0LIZIZ2.LJIJJLI) != null) {
                    Aweme mAweme = getMAweme();
                    if (mAweme != null) {
                        aid = mAweme.getAid();
                    } else {
                        aid = null;
                    }
                    interfaceC872170Y3g2.LIZ(aid);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str, "stop") || (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(getLynxSessionId())) == null || (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) == null) {
                return;
            }
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null) {
                mAweme2.getAid();
            }
            interfaceC872170Y3g.onPlayPause();
        }
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LIZ(int i, Long l, String str, boolean z) {
        long jLongValue;
        FrameLayout frameLayout = getLiveCore().o;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        LJIJI("paidStatusUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remainTime", Long.valueOf(jLongValue)), TuplesKt.to("status", Integer.valueOf(i)), TuplesKt.to("showBlurBg", Boolean.valueOf(z))));
        this.h = null;
    }
}
