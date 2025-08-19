package X;

import Y.AObjectS168S0100000_31;
import Y.AObjectS176S0100000_39;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService;
import com.ss.android.ugc.aweme.commercialize.ab.LiveSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.service.AdBaseQuickServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1956, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class AnonymousClass1956 implements C195Y, ByteXGenericLifecycleObserver {
    public final Context a;
    public final Aweme b;
    public final C195K c;
    public Fragment d;
    public C195J e;
    public boolean f;
    public boolean g;
    public boolean h;
    public C1567880qnH j;
    public String i = "";
    public final AObjectS181S0100000_44 k = new AObjectS181S0100000_44(this, 162);
    public final AObjectS181S0100000_44 l = new AObjectS181S0100000_44(this, 163);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS168S0100000_31 f4488m = new AObjectS168S0100000_31(this, 76);
    public final AObjectS176S0100000_39 n = new AObjectS176S0100000_39(this, 5);
    public final AObjectS181S0100000_44 o = new AObjectS181S0100000_44(this, 164);
    public final AObjectS181S0100000_44 p = new AObjectS181S0100000_44(this, 165);
    public final AObjectS181S0100000_44 q = new AObjectS181S0100000_44(this, 166);
    public final AObjectS181S0100000_44 r = new AObjectS181S0100000_44(this, 167);

    public abstract String LIZJ();

    public boolean LJIILIIL() {
        return true;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C195Y
    public final boolean isExpanded() {
        return this.g;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        LJ("onPause");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        LJ("onResume");
    }

    public void LJI() {
        LJ("click");
        IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
        if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
            iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
        }
    }

    public void LJII() {
        LJ("collapse");
        this.g = false;
    }

    public void LJIIIIZZ() {
        LJ("expand");
        this.g = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        EventBusWrapper.register(this);
        LJ("onCreate");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        LJ("onDestroy");
        if (this.c.getLifecycleOwner() != null) {
            this.c.getLifecycleOwner().getLifecycle().removeObserver(this);
        }
        EventBusWrapper.unregister(this);
    }

    public void LJFF() {
        ViewModelProvider viewModelProviderLIZ;
        Fragment fragment = this.d;
        if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null) {
            C195J c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
            this.e = c195j;
            c195j.h.observe(this.d, this.k, false);
            this.e.n.observe(this.d, this.l, false);
            this.e.f4490m.observe(this.d, this.f4488m, false);
            this.e.j.observe(this.d, this.n, false);
            this.e.k.observe(this.d, this.o, false);
            this.e.f.observe(this.d, this.p, false);
            this.e.g.observe(this.d, this.q, false);
            this.e.e.observe(this.d, this.r, false);
        }
    }

    @Override // X.C195Y
    public void release() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        C195J c195j = this.e;
        if (c195j != null) {
            c195j.h.removeObserver(this.k);
            this.e.n.removeObserver(this.l);
            this.e.f4490m.removeObserver(this.f4488m);
            this.e.j.removeObserver(this.n);
            this.e.k.removeObserver(this.o);
            this.e.f.removeObserver(this.p);
            this.e.g.removeObserver(this.q);
            this.e.e.removeObserver(this.r);
        }
    }

    public Map<String, Object> LIZLLL() {
        C1673830tYA c1673830tYALIZ;
        HashMap map = new HashMap();
        Aweme aweme = this.b;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(this.b);
            if (cardStructLIZIZ != null) {
                String cardUrl = cardStructLIZIZ.getCardUrl();
                if (AnonymousClass1938.LJII(cardUrl)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("feed_lynx_card_");
                    sb.append(LIZJ());
                    map.put("sub_refer", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("feed_web_card_");
                    sb2.append(LIZJ());
                    map.put("sub_refer", StringBuilderCache.release(sb2));
                }
                map.put("card_type_int", Integer.valueOf(cardStructLIZIZ.getCardType()));
                if (!TextUtils.isEmpty(cardUrl) && cardUrl.length() > 20) {
                    map.put("url", cardUrl.substring(0, 20));
                }
            } else {
                map.put("sub_refer", LIZJ());
            }
            if (this.b.isLive() && (c1673830tYALIZ = C1572980qvV.LIZ(this.d)) != null && c1673830tYALIZ.getValue() != 0) {
                C146D c146d = (C146D) c1673830tYALIZ.getValue();
                Lazy lazy = LiveSlideBackExperiment.LIZ;
                map.put("is_scroll_back", Boolean.valueOf(C951820ald.LIZIZ(((Number) LiveSlideBackExperiment.LIZ.getValue()).intValue(), c146d, true)));
                map.put("is_direct_show", Boolean.valueOf(AdBaseQuickServiceImpl.LJ().LIZJ((C146D) c1673830tYALIZ.getValue(), true)));
            }
        }
        return map;
    }

    public void LJIIJ() {
        String strLIZJ;
        long jLJIILIIL;
        boolean zLJIILL;
        AwemeRawAd awemeRawAdLIZIZ;
        CardStruct cardStructLIZIZ;
        CardStruct liveStrongStyleCardInfo;
        AwemeRawAd awemeRawAdLIZIZ2;
        String str;
        int i;
        AwemeRawAd awemeRawAdLIZIZ3;
        LJ("show");
        this.h = true;
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            awemeRawAdLIZIZ3.setAdConvertCompomentShowTimestamp(System.currentTimeMillis());
        }
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            zLJIILL = adCardDependManager.LIZ().LJIILL(this.b);
            strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
            jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
            zLJIILL = false;
        }
        if (LJIILIIL()) {
            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
            anonymousClass1922.LIZIZ = "othershow";
            anonymousClass1922.LIZJ = "card";
            anonymousClass1922.LIZJ(this.b);
            anonymousClass1922.LJI = zLJIILL;
            anonymousClass1922.LIZIZ(strLIZJ);
            anonymousClass1922.LJIIIIZZ = jLJIILIIL;
            String type = this.i;
            Intrinsics.checkNotNullParameter(type, "type");
            anonymousClass1922.LJIIIZ = type;
            anonymousClass1922.LIZ(LIZLLL());
            LJIIL(anonymousClass1922.LIZLLL());
            if (this.b.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.b)) != null && awemeRawAdLIZIZ2.getCardInfos() != null && awemeRawAdLIZIZ2.getCardInfos().get("3") != null) {
                String gameCardData = awemeRawAdLIZIZ2.getCardInfos().get("3").getGameCardData();
                if (!TextUtils.isEmpty(gameCardData)) {
                    try {
                        if (C193I.LJI(awemeRawAdLIZIZ2)) {
                            str = "dou_plus";
                        } else if (C193I.LJFF(this.b)) {
                            str = "effective_ad";
                        } else {
                            str = "natural";
                        }
                        JSONObject jSONObject = new JSONObject(gameCardData);
                        HashMap map = new HashMap();
                        map.put("game_id", jSONObject.optString("game_id"));
                        map.put("promote_id", String.valueOf(this.b.authorUserId));
                        map.put("btn_type", "livecell_card");
                        map.put("room_id", this.b.getAid());
                        map.put("enter_from_merge", "homepage_hot");
                        map.put("is_other_channel", str);
                        map.put("log_extra", awemeRawAdLIZIZ2.getLogExtra());
                        map.put("value", awemeRawAdLIZIZ2.getCreativeIdStr());
                        map.put("ad_plan_id", String.valueOf(awemeRawAdLIZIZ2.getAdId()));
                        Aweme aweme2 = this.b;
                        if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null) {
                            i = 2;
                            if (AwemeRawAdExtensions.LIZIZ(aweme2).getDouPlusType() == 2) {
                                i = 1;
                            }
                        } else {
                            i = 0;
                        }
                        map.put("is_from_ad", String.valueOf(i));
                        map.put("is_ads", ProfileManager.VERSION);
                        LiveOuterService.LLLLLLIL().getLive().gamePromoteMonitorLink(0, "livesdk_game_promote_user_btn_show", map);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.abs114", "lgapro6cars", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        }
        if (this.f) {
            this.c.enableTouchWebViewInside(false);
        }
        Aweme aweme3 = this.b;
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        if (aweme3 != null && aweme3.isAd() && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (liveStrongStyleCardInfo = awemeRawAdLIZIZ.getLiveStrongStyleCardInfo()) != null && liveStrongStyleCardInfo.getCardType() == 18) || ((cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme3)) != null && cardStructLIZIZ.getCardType() == 18))) {
            this.c.enableTouchWebViewInside(true);
        }
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.b, AdFeedComponentEnum.AD_V1_CARD, 14, null);
    }

    @Subscribe
    public void onEvent(C1567880qnH c1567880qnH) {
        onReceiveCardStatusEvent(c1567880qnH);
    }

    @Override // X.C195Y
    public final void setFragment(Fragment fragment) {
        this.d = fragment;
        LJFF();
    }

    public void onReceiveCardStatusEvent(C1567880qnH c1567880qnH) {
        if (!LIZIZ(c1567880qnH.LJ)) {
            return;
        }
        this.j = c1567880qnH;
    }

    public void LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expand fail :");
        sb.append(str);
        LJ(StringBuilderCache.release(sb));
    }

    public final boolean LIZIZ(int i) {
        if (i == this.c.hashCode()) {
            return true;
        }
        if (this.c.getWebView() != null && this.c.getWebView().hashCode() == i) {
            return true;
        }
        return false;
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        sb.append(hashCode());
        sb.append(" ");
        sb.append(str);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
    }

    @Override // X.C195Y
    public void LIZ(Boolean bool) {
        String strLIZJ;
        long jLJIILIIL;
        LJ("close");
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
            jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        HashMap map = new HashMap();
        map.put("is_auto", Integer.valueOf(bool.booleanValue() ? 1 : 0));
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "close";
        anonymousClass1922.LIZJ = "card";
        anonymousClass1922.LIZJ(this.b);
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        anonymousClass1922.LJIIJ = map;
        LJIIL(anonymousClass1922.LIZLLL());
    }

    public void LJIIJJI(String showFailReason) {
        boolean zLJIILL;
        String strLIZJ;
        long jLJIILIIL;
        String str;
        CardStruct cardStructLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show fail: ");
        sb.append(showFailReason);
        LJ(StringBuilderCache.release(sb));
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            zLJIILL = adCardDependManager.LIZ().LJIILL(this.b);
            strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
            jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
        } else {
            zLJIILL = false;
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        Aweme aweme = this.b;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (cardStructLIZIZ = AnonymousClass1938.LIZIZ(this.b)) != null && cardStructLIZIZ.getCardType() == 17) {
            str = "coupon";
        } else {
            str = "card";
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow_fail";
        anonymousClass1922.LIZJ = str;
        Intrinsics.checkNotNullParameter(showFailReason, "showFailReason");
        anonymousClass1922.LIZLLL = showFailReason;
        anonymousClass1922.LIZJ(this.b);
        anonymousClass1922.LJI = zLJIILL;
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        String type = this.i;
        Intrinsics.checkNotNullParameter(type, "type");
        anonymousClass1922.LJIIIZ = type;
        anonymousClass1922.LIZ(LIZLLL());
        LJIIL(anonymousClass1922.LIZLLL());
    }

    public final void LJIIL(C215245195k c215245195k) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendLog: ");
        sb.append(c215245195k.toString());
        LJ(StringBuilderCache.release(sb));
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            if (c215245195k.LJIIJ.isEmpty()) {
                Map<String, ? extends Object> mapLIZLLL = LIZLLL();
                Intrinsics.checkNotNullParameter(mapLIZLLL, "<set-?>");
                c215245195k.LJIIJ = mapLIZLLL;
            }
            adCardDependManager.LIZ().LIZLLL(this.a, c215245195k);
        }
        if (adCardDependManager.LIZ() != null && adCardDependManager.LIZ().LIZ(c215245195k.LIZ)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c215245195k.LIZ);
            String str2 = c215245195k.LIZIZ;
            str2.getClass();
            if (!str2.equals("othershow")) {
                if (str2.equals("click") && adCardDependManager.LIZ() != null) {
                    adCardDependManager.LIZ().LJJIIZ(awemeRawAdLIZIZ);
                    return;
                }
                return;
            }
            if (awemeRawAdLIZIZ.getCardInfos() == null) {
                return;
            }
            String str3 = c215245195k.LIZJ;
            TextUtils.equals(str3, "card");
            if (TextUtils.equals(str3, "coupon")) {
                str = "4";
            } else {
                str = "3";
            }
            if (!awemeRawAdLIZIZ.getCardInfos().containsKey(str)) {
                return;
            }
            CardStruct cardStruct = awemeRawAdLIZIZ.getCardInfos().get(str);
            if (adCardDependManager.LIZ() == null) {
                return;
            }
            adCardDependManager.LIZ().LJJIJIL(cardStruct.getTrackUrlList(), this.b);
        }
    }

    public AnonymousClass1956(Context context, Aweme aweme, C195K c195k) {
        this.a = context;
        this.b = aweme;
        this.c = c195k;
        if (c195k.getLifecycleOwner() != null) {
            c195k.getLifecycleOwner().getLifecycle().addObserver(this);
        }
    }
}
