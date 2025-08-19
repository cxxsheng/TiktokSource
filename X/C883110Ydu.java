package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.longvideo.SearchLVAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.longvideo.SearchLongVideoPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.longvideo.api.LongVideoApi;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.LongAweme;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ydu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883110Ydu extends FrameLayout implements InterfaceC873680Y9b, C0YAW, InterfaceC889180Ynh {
    public C883120Ydv a;
    public final Lazy b;
    public boolean c;
    public int d;
    public final Set<String> e;
    public String f;
    public int g;
    public C0Y4L h;

    private final void setMLongAweme(LongAweme longAweme) {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    public void setAweme(String aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void setGuide(boolean z) {
    }

    public void setMuted(boolean z) {
    }

    public void setProgressBar(boolean z) {
    }

    public final C883120Ydv getDataProvider() {
        return this.a;
    }

    public final int getI() {
        return this.g;
    }

    public final String getPoster() {
        return this.f;
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return this.d;
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return getCore();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return getCore();
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return getMScrollStateObserver();
    }

    private final boolean getAttached() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LJIIL;
        }
        return false;
    }

    private final InterfaceC872300Y3t getContainerStatusProvider() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LJIIZILJ;
        }
        return null;
    }

    private final IPlayerManager getMPlayer() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LJIILIIL;
        }
        return null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null && (interfaceC872110Y3a = c883120Ydv.LIZLLL) != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null && (interfaceC872110Y3a = c883120Ydv.LIZLLL) != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null && (interfaceC872110Y3a = c883120Ydv.LIZLLL) != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
    }

    public final SearchLongVideoPlayerCore getCore() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchLongVideoPlayerCore) value;
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LJIIJJI;
        }
        return null;
    }

    public final LongAweme getMLongAweme() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LJFF;
        }
        return null;
    }

    public final a0 getMScrollStateManager() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LIZIZ;
        }
        return null;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            return c883120Ydv.LIZJ;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        SearchMediaCenter.LIZ.LJIJ(getCore());
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        if (this.c) {
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
            Fragment containerFragment = null;
            if (c0yssLIZ != null) {
                a0Var = c0yssLIZ.LIZ;
            } else {
                a0Var = null;
            }
            setMScrollStateManager(a0Var);
            C883120Ydv c883120Ydv = this.a;
            if (c883120Ydv != null) {
                if (c0yssLIZ != null) {
                    interfaceC872300Y3t = c0yssLIZ.LIZIZ;
                } else {
                    interfaceC872300Y3t = null;
                }
                c883120Ydv.LJIIZILJ = interfaceC872300Y3t;
                C0Y4L c0y4l = c883120Ydv.LJIJ;
                if (c0y4l != null) {
                    if (interfaceC872300Y3t != null) {
                        containerFragment = interfaceC872300Y3t.getContainerFragment();
                    }
                    c0y4l.LIZIZ = containerFragment;
                }
            }
            SearchMediaCenter.LIZ.LJIILJJIL(getCore());
            a0 mScrollStateManager = getMScrollStateManager();
            if (mScrollStateManager != null) {
                mScrollStateManager.LJIJI(getMScrollStateObserver());
            }
        }
    }

    public final void setDataProvider(C883120Ydv c883120Ydv) {
        this.a = c883120Ydv;
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        setMEventChangeListener(function2);
    }

    public final void setI(int i) {
        this.g = i;
    }

    public final void setPoster(String str) {
        this.f = str;
    }

    private final void setAttached(boolean z) {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LJIIL = z;
        }
    }

    private final void setMPlayer(IPlayerManager iPlayerManager) {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LJIILIIL = iPlayerManager;
        }
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (this.d == i) {
            this.d = -1;
        }
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LJIIJJI = function2;
        }
    }

    public final void setMScrollStateManager(a0 a0Var) {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LIZIZ = a0Var;
        }
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LIZJ = scrollStateObserver;
        }
    }

    public void setRepeat(boolean z) {
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LJIILJJIL = z;
        }
    }

    public final void setSeq(int i) {
        getCore().setSeq(i);
    }

    public void setAwemeIndex(C0Y4G awemeIndex) {
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            c883120Ydv.LJ = awemeIndex.LIZ;
        }
    }

    public void setPlaybackRate(float f) {
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.setSpeed(f);
        }
    }

    public void setAutoPlay(boolean z) {
        this.c = z;
        if (!z) {
            SearchMediaCenter.LIZ.LJIJ(getCore());
            a0 mScrollStateManager = getMScrollStateManager();
            if (mScrollStateManager != null) {
                mScrollStateManager.LJIJJ(getMScrollStateObserver());
            }
        }
    }

    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        getCore().setFitType(!Intrinsics.areEqual(objectFit, "fill") ? 1 : 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.SearchLongVideoForLynx", "com_ss_android_ugc_aweme_xsearch_longvideo_SearchLongVideoForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        C0Y4L c0y4l = new C0Y4L();
        this.h = c0y4l;
        c0y4l.LIZIZ(btmInfo);
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null) {
            C0Y4L c0y4l2 = this.h;
            c883120Ydv.LJIJ = c0y4l2;
            Fragment containerFragment = null;
            if (c0y4l2 != null) {
                c0y4l2.LIZ = null;
                InterfaceC872300Y3t interfaceC872300Y3t = c883120Ydv.LJIIZILJ;
                if (interfaceC872300Y3t != null) {
                    containerFragment = interfaceC872300Y3t.getContainerFragment();
                }
                c0y4l2.LIZIZ = containerFragment;
            }
        }
    }

    public void setLongAweme(String longAweme) {
        Intrinsics.checkNotNullParameter(longAweme, "longAweme");
        if (longAweme.length() != 0) {
            LongAweme longAwemeLJJLIIIJLJLI = ((LongVideoApi.LongVideoDetailResponse) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), longAweme, new TypeToken<LongVideoApi.LongVideoDetailResponse>() { // from class: X.0FyI
            }.getType())).LJJLIIIJLJLI();
            if (longAwemeLJJLIIIJLJLI != null) {
                getCore().LJFF(longAwemeLJJLIIIJLJLI);
                C883120Ydv c883120Ydv = this.a;
                if (c883120Ydv != null) {
                    c883120Ydv.LJFF = longAwemeLJJLIIIJLJLI;
                }
                LJJLIIIJLJLI();
            }
        }
    }

    public void setSessionId(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        this.d = i;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        SearchLongVideoPlayerCore core = getCore();
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(core));
        }
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null && (interfaceC872110Y3a = c883120Ydv.LIZLLL) != null && c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJI = new WeakReference<>(interfaceC872110Y3a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C883110Ydu(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1087));
        this.c = true;
        this.d = -1;
        new HashMap();
        this.e = SetsKt__SetsJVMKt.setOf("timeupdate");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f97, this, true);
        this.a = getCore().getDataProvider();
        ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 242);
        SearchLVAutoPlayScrollStateObserver searchLVAutoPlayScrollStateObserver = new SearchLVAutoPlayScrollStateObserver();
        aLambdaS905S0100000_21.invoke(searchLVAutoPlayScrollStateObserver);
        setMScrollStateObserver(searchLVAutoPlayScrollStateObserver);
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null && c883120Ydv.LJIIJ == null && c883120Ydv != null) {
            ItemMobParam.LJLIL.getClass();
            c883120Ydv.LJIIJ = new ItemMobParam();
        }
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        ItemMobParam itemMobParam;
        C883120Ydv c883120Ydv;
        ItemMobParam itemMobParam2;
        ItemMobParam itemMobParam3;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map = new HashMap();
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            if (entry.getValue() != null) {
                if (entry.getValue() instanceof JavaOnlyMap) {
                    map.put(entry.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue()));
                } else {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    if (Intrinsics.areEqual("enter_from", entry.getKey())) {
                        C883120Ydv c883120Ydv2 = this.a;
                        if (c883120Ydv2 != null && (itemMobParam3 = c883120Ydv2.LJIIJ) != null) {
                            String str = (String) map.get("enter_from");
                            if (str == null) {
                                str = "general_search";
                            }
                            itemMobParam3.LJII = str;
                        }
                        map.remove("enter_from");
                    }
                }
            }
        }
        if (map.keySet().contains("request_id") && (c883120Ydv = this.a) != null && (itemMobParam2 = c883120Ydv.LJIIJ) != null) {
            String str2 = (String) map.get("request_id");
            if (str2 == null) {
                str2 = "";
            }
            itemMobParam2.LJIILJJIL = str2;
        }
        C883120Ydv c883120Ydv3 = this.a;
        if (c883120Ydv3 != null && (itemMobParam = c883120Ydv3.LJIIJ) != null) {
            itemMobParam.LJJIIJZLJL = map;
        }
    }

    @Override // X.C0YAW
    public final void LJIILIIL(int i, Map map, boolean z) {
        IPlayerManager mPlayer;
        C883120Ydv c883120Ydv = this.a;
        if (c883120Ydv != null && c883120Ydv.LJIILIIL != null && z && (mPlayer = getMPlayer()) != null) {
            getCore().LJIILLIIL((i * 100.0f) / mPlayer.getDuration(), z);
        }
    }
}
