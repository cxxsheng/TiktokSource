package X;

import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.flowfeed.event.FollowVideoPlayStateEvent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.coin.awardpendant.rule.BigAwardRuleManager$initRulesActual$2$2;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0enw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107010enw implements InterfaceC1102270egI, ByteXGenericLifecycleObserver {
    public String a;
    public boolean c;
    public C1102740eh3 d;
    public C1102580egn e;
    public boolean b = true;
    public final CopyOnWriteArrayList<InterfaceC1101970efo> f = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<InterfaceC1102280egJ> g = new CopyOnWriteArrayList<>();
    public final boolean h = true;
    public final ConcurrentHashMap<String, Boolean> i = new ConcurrentHashMap<>();
    public final AtomicBoolean j = new AtomicBoolean(false);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.InterfaceC1102270egI
    public final C1102740eh3 LIZLLL() {
        return this.d;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LJI(new C1102740eh3(false, null, null, false, 12));
        C1102220egD.LIZ("PlayerStateAtomService", "onPause: plying=false");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume: plying=true， isFirstResume=");
        sb.append(this.h);
        C1102220egD.LIZJ("PlayerStateAtomService", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1102270egI
    public final boolean LIZJ() {
        C1104270ejW c1104270ejW;
        String str;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1107040enz)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1104270ejW = (C1104270ejW) interfaceC1103330ei0.getValue()) != null && (str = c1104270ejW.LIZ) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isCurrentRepeatVideo:");
            sb2.append(str);
            ALog.d("PlayerStateAtomService", StringBuilderCache.release(sb2));
            return Intrinsics.areEqual(this.i.get(str), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC1102270egI
    public final void LJ(InterfaceC1101970efo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.remove(listener);
    }

    @Override // X.InterfaceC1102270egI
    public final void LJFF(BigAwardRuleManager$initRulesActual$2$2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.add(listener);
    }

    @Override // X.InterfaceC1102270egI
    public final boolean LIZIZ(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.i;
        if (str == null) {
            str = "";
        }
        return Intrinsics.areEqual(concurrentHashMap.get(str), Boolean.TRUE);
    }

    @Subscribe
    public final void onPlayingBufferEvent(C1107030eny event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayingBufferEvent: ");
        sb.append(event.LIZIZ);
        C1102220egD.LIZJ("PlayerStateAtomService", StringBuilderCache.release(sb));
        if (!event.LIZIZ) {
            LJI(new C1102740eh3(true, this.a, null, false, 12));
        }
    }

    @Subscribe
    public final void onPlayingEvent(C1107050eo0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C1102220egD.LIZJ("PlayerStateAtomService", "onPlayingEvent: playing");
            LJI(new C1102740eh3(true, this.a, null, false, 12));
        } else {
            C1102220egD.LIZJ("PlayerStateAtomService", "onPlayingEvent: not playing");
            LJI(new C1102740eh3(false, this.a, null, false, 12));
        }
    }

    public final void LJI(C1102740eh3 c1102740eh3) {
        C1102740eh3 c1102740eh32 = this.d;
        if (c1102740eh32 == null) {
            if (c1102740eh3 == null) {
                return;
            }
        } else if (c1102740eh3 != null && c1102740eh32.LIZ == c1102740eh3.LIZ && Intrinsics.areEqual(c1102740eh32.LIZJ, c1102740eh3.LIZJ) && Intrinsics.areEqual(c1102740eh32.LIZIZ, c1102740eh3.LIZIZ)) {
            return;
        }
        C1102220egD.LIZ("PlayerStateAtomService", "post value:" + c1102740eh3);
        this.d = c1102740eh3;
        Iterator<InterfaceC1101970efo> it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().LIZ(c1102740eh3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.pla65", "seplasta", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Subscribe
    public final void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (aid == null) {
            C1102220egD.LIZJ("PlayerStateAtomService", "PlayerStatusLiveData onPlayerControllerVideoStatusEvent: id is null");
            LJI(new C1102740eh3(this.b, null, null, false, 12));
            return;
        }
        int i = event.LIZJ;
        if (i != 1) {
            if (i == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayerStatusLiveData onPlayerControllerVideoStatusEvent: play, ");
                sb.append(event.LIZJ);
                C1102220egD.LIZ("PlayerStateAtomService", StringBuilderCache.release(sb));
                this.b = true;
                LJI(new C1102740eh3(true, aid, null, false, 12));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlayerStatusLiveData onPlayerControllerVideoStatusEvent: pause, ");
            sb2.append(event.LIZJ);
            C1102220egD.LIZ("PlayerStateAtomService", StringBuilderCache.release(sb2));
            this.b = false;
            LJI(new C1102740eh3(false, aid, null, false, 12));
        }
        this.a = aid;
    }

    @Subscribe
    public final void onTryPlayEvent(C960930b0K event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTryPlayEvent: ");
        sb.append(event.LIZ);
        C1102220egD.LIZ("PlayerStateAtomService", StringBuilderCache.release(sb));
        if (event.LIZ) {
            this.c = false;
            LJI(new C1102740eh3(true, null, null, false, 12));
        } else {
            this.c = true;
            LJI(new C1102740eh3(false, null, null, false, 12));
        }
    }

    @Override // X.InterfaceC1102270egI
    public final void LIZ(InterfaceC1101970efo listener) {
        String str;
        C1104270ejW c1104270ejW;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.j.get()) {
            C1102220egD.LIZ("PlayerStateAtomService", "already init");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init inner:");
            sb.append(hashCode());
            C1102220egD.LIZ("PlayerStateAtomService", StringBuilderCache.release(sb));
            Activity mainActivity = ActivityStack.getMainActivity();
            C1102740eh3 c1102740eh3 = null;
            if ((mainActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) mainActivity) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
            EventBusWrapper.register(this);
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj instanceof InterfaceC1107040enz)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null && (c1104270ejW = (C1104270ejW) interfaceC1103330ei0.getValue()) != null) {
                str = c1104270ejW.LIZ;
            } else {
                str = null;
            }
            this.a = str;
            this.j.set(true);
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(C0UN5.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            if (!(obj2 instanceof C0UN5)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 != null) {
                c1102740eh3 = (C1102740eh3) interfaceC1103330ei02.getValue();
            }
            LJI(c1102740eh3);
        }
        this.f.add(listener);
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LJFF;
        int i = event.LIZJ;
        if (i == 10) {
            C1102220egD.LIZLLL("PlayerStatusLiveData EVENT_NEXT_VIDEO do Nothing");
            return;
        }
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerStatusLiveData onVideoPlayerStatus: id == null,state:");
            sb.append(event.LIZJ);
            C1102220egD.LIZLLL(StringBuilderCache.release(sb));
            LJI(new C1102740eh3(false, null, null, false, 12));
            return;
        }
        this.a = str;
        if (i != 5) {
            if (i != 6 && i != 7) {
                if (this.c) {
                    this.c = false;
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlayerStatusLiveData onVideoPlayerStatus: complete, playing=");
            sb2.append(this.b);
            sb2.append(", isPause=");
            sb2.append(this.c);
            sb2.append(", aid=");
            sb2.append(str);
            C1102220egD.LIZJ("PlayerStateAtomService", StringBuilderCache.release(sb2));
            this.i.put(str, Boolean.TRUE);
            LJI(new C1102740eh3(!this.c, str, "complete", false, 8));
            Task.callInBackground(new CallableC1102290egK(this, str));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PlayerStatusLiveData onVideoPlayerStatus: renderFirst, playing=");
        sb3.append(this.b);
        sb3.append(", isPause=");
        sb3.append(this.c);
        C1102220egD.LIZJ("PlayerStateAtomService", StringBuilderCache.release(sb3));
        LJI(new C1102740eh3(!this.c, str, null, false, 12));
    }

    @Subscribe
    public final void onFollowVideoPlayStateEvent(FollowVideoPlayStateEvent event) {
        String str;
        Integer extraAdType;
        C1102580egn c1102580egn;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowVideoPlayStateEvent: ");
        sb.append(event.LIZ);
        sb.append(',');
        sb.append(event.LIZIZ);
        sb.append(',');
        sb.append(event.LIZJ);
        sb.append(',');
        C1102220egD.LIZJ("PlayerStateAtomService", StringBuilderCache.release(sb));
        String str3 = event.LIZJ;
        if (str3 != null) {
            Boolean bool = event.LIZIZ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                this.i.put(str3, bool2);
                Task.callInBackground(new CallableC1102290egK(this, str3));
            }
            Boolean bool3 = event.LIZ;
            if (bool3 != null) {
                boolean zBooleanValue = bool3.booleanValue();
                String str4 = event.LIZJ;
                if (Intrinsics.areEqual(event.LIZIZ, bool2)) {
                    str2 = "complete";
                } else {
                    str2 = "others";
                }
                LJI(new C1102740eh3(zBooleanValue, str4, str2, false, 8));
            }
        }
        if (this.e == null) {
            Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
            if (obj == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getService not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj instanceof InterfaceC1102510egg)) {
                obj = null;
            }
            InterfaceC1102510egg interfaceC1102510egg = (InterfaceC1102510egg) obj;
            if (interfaceC1102510egg instanceof C1102580egn) {
                c1102580egn = (C1102580egn) interfaceC1102510egg;
            } else {
                c1102580egn = null;
            }
            this.e = c1102580egn;
        }
        C1102580egn c1102580egn2 = this.e;
        if (c1102580egn2 != null) {
            Aweme aweme = event.LIZLLL;
            ALog.i("VideoInfoAtomService", "inner AwemeChange");
            if (aweme == null) {
                c1102580egn2.LIZLLL(null);
                ALog.i("VideoInfoAtomService", "current videoInfo:null");
                return;
            }
            if (aweme.getAwemeType() == 202) {
                str = "non_block_opening";
            } else if (SplashAdServices.getSplashAdService().LJIILL(aweme)) {
                str = "ad_brand_opening";
            } else if (C1677560teB.LIZ(aweme)) {
                str = "anti_addiction";
            } else if (aweme.isLive()) {
                str = "live";
            } else if (C1115570f1k.LIZ(aweme)) {
                str = "interact";
            } else if (C1115570f1k.LIZIZ(aweme)) {
                str = "gov";
            } else if (C1115570f1k.LIZLLL(aweme)) {
                str = "leader";
            } else if (aweme.isStory()) {
                str = "story";
            } else if (aweme.seriesInfo != null) {
                str = "playlet";
            } else if (C1115570f1k.LJ(aweme)) {
                str = "longVideo";
            } else if (C1115570f1k.LJFF(aweme)) {
                str = "multiImage";
            } else {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (extraAdType = awemeRawAdLIZIZ.getExtraAdType()) != null && extraAdType.intValue() == 1 && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
                    str = "dou_plus_except_gd";
                } else {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.pricingType == 1) {
                        str = "pricing";
                    } else if (aweme.isAd() && (!CommonAdDataBaseUtils.LJJJJL(aweme) || CommonAdDataBaseUtils.LJJJJLI(aweme))) {
                        str = "ad";
                    } else if (aweme.isAd()) {
                        str = "all_ad";
                    } else if (C1115570f1k.LIZJ(aweme)) {
                        str = "landscape";
                    } else if (C1115570f1k.LJII(aweme)) {
                        str = "recommend_user";
                    } else if (aweme.getAwemeType() == 117) {
                        str = "music_card";
                    } else if (C1115570f1k.LJI(aweme)) {
                        str = "questionnaire";
                    } else if (C1115570f1k.LJIIIIZZ(aweme)) {
                        str = "search_card";
                    } else if (aweme.getAwemeType() != 121 && aweme.getAwemeType() != 123) {
                        str = LiveAudienceAvatarConfig.DEFAULT;
                    } else {
                        str = "nearby_card";
                    }
                }
            }
            c1102580egn2.LIZLLL(new C1104270ejW(aweme.getGroupIdForMob(), str, aweme.getAid(), aweme.getAwemeType(), aweme.getSeriesId()));
        }
    }
}
