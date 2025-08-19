package X;

import Y.AObserverS270S0100000_40;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.insertionad.AdLongVideoInsertCardServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdPlayState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.145f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202500145f extends LandscapeFragmentBasePresenter {
    public Aweme A;
    public View B;
    public InterfaceC202502145h C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;
    public Animator H;
    public Function0<Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public C09DT f4136J;
    public final C870690Xyy u;
    public LandscapeFeedItem v;
    public AnonymousClass1457 w;
    public AObserverS270S0100000_40 x;
    public AObserverS270S0100000_40 y;
    public AObserverS270S0100000_40 z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        C09DR player;
        super.LLJL();
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LLJIJIL(this.u);
            }
            this.G = false;
        }
    }

    public final void LLLIL() {
        if (this.E && this.D) {
            ALog.i("LandscapeMLVideoMidAdsCardPresenter", "hideCard");
            this.E = false;
            LLLIILIL(null, new ALambdaS871S0100000_40(this, 184), false);
        }
    }

    public final void LLLJL() {
        Animator animator = this.H;
        if (animator != null) {
            animator.cancel();
        }
        this.H = null;
        View view = this.B;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        Function0<Unit> function0 = this.I;
        if (function0 != null) {
            function0.invoke();
        }
        this.I = null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        C09DR player;
        super.LLJJL();
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LJLZ(this.u);
            }
            LLLILZ();
            LLLILZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0026 A[PHI: r2
      0x0026: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:17:0x0024, B:15:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIZZ() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.v
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
            if (r4 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r7.A
            if (r6 != 0) goto Lf
            return
        Lf:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L68
            int r5 = r0.getDuration()
        L19:
            X.1457 r1 = r7.w
            java.lang.String r0 = "other"
            if (r1 == 0) goto L23
            java.lang.String r2 = r1.g
            if (r2 != 0) goto L26
        L23:
            r2 = r0
            if (r1 == 0) goto L28
        L26:
            r1.g = r0
        L28:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r1 = "is_landscape"
            java.lang.String r0 = "1"
            r3.put(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r0 == 0) goto L46
            java.lang.Long r0 = r0.getAdId()
            if (r0 == 0) goto L46
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L48
        L46:
            java.lang.String r1 = ""
        L48:
            java.lang.String r0 = "ad_id"
            r3.put(r0, r1)
            java.lang.String r1 = "interstitial_task_duration"
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r3.put(r1, r0)
            java.lang.String r0 = "exit_type"
            r3.put(r0, r2)
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            java.lang.String r2 = r0.g1
            java.lang.String r1 = "interstitial_ad_exit"
            r0 = 0
            X.C1697090u9g.LJIILJJIL(r2, r1, r3, r4, r0)
            return
        L68:
            r5 = 0
            goto L19
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202500145f.LLLIZZ():void");
    }

    public final void LLLJ() {
        Aweme aweme;
        Aweme aweme2;
        int duration;
        String string;
        Long adId;
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || (aweme2 = this.A) == null) {
            return;
        }
        this.F = System.currentTimeMillis();
        Video video = aweme2.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_landscape", ProfileManager.VERSION);
        linkedHashMap.put("interstitial_task_duration", String.valueOf(duration));
        linkedHashMap.put("enter_method", "auto_play");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ad_id", string);
        C1697090u9g.LJIILJJIL(LLJZ().g1, "interstitial_ad_play", linkedHashMap, aweme, null);
    }

    public final void LLLJIL() {
        Aweme aweme;
        Aweme aweme2;
        int duration;
        String string;
        Long adId;
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || (aweme2 = this.A) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.F;
        this.F = 0L;
        Video video = aweme2.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_landscape", ProfileManager.VERSION);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ad_id", string);
        linkedHashMap.put("interstitial_task_duration", String.valueOf(duration));
        linkedHashMap.put("interstitial_stay_duration", String.valueOf(jCurrentTimeMillis));
        C1697090u9g.LJIILJJIL(LLJZ().g1, "interstitial_ad_play_time", linkedHashMap, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<AdPlayState> mutableLiveData;
        AnonymousClass1457 anonymousClass14572;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        AnonymousClass1457 anonymousClass14573;
        MutableLiveData<Boolean> mutableLiveData3;
        super.onUnBind();
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            AObserverS270S0100000_40 aObserverS270S0100000_40 = this.x;
            if (aObserverS270S0100000_40 != null && (anonymousClass14573 = this.w) != null && (mutableLiveData3 = anonymousClass14573.a) != null) {
                mutableLiveData3.removeObserver(aObserverS270S0100000_40);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_402 = this.y;
            if (aObserverS270S0100000_402 != null && (anonymousClass14572 = this.w) != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                mutableLiveData2.removeObserver(aObserverS270S0100000_402);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_403 = this.z;
            if (aObserverS270S0100000_403 != null && (anonymousClass1457 = this.w) != null && (mutableLiveData = anonymousClass1457.d) != null) {
                mutableLiveData.removeObserver(aObserverS270S0100000_403);
            }
            this.x = null;
            this.y = null;
            this.z = null;
            this.w = null;
            LLLIL();
            LLLJL();
            if (this.D) {
                this.D = false;
                InterfaceC202502145h interfaceC202502145h = this.C;
                if (interfaceC202502145h != null) {
                    interfaceC202502145h.onUnBind();
                }
            }
            this.v = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.F = 0L;
            this.G = false;
        }
    }

    public final void LLLILZ() {
        MutableLiveData<Pair<String, Aweme>> mutableLiveData;
        Pair<String, Aweme> value;
        String first;
        Aweme second;
        String aid;
        String aid2;
        String aid3;
        String aid4;
        Aweme aweme;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        Pair<String, Aweme> value2;
        AnonymousClass1457 anonymousClass1457 = this.w;
        if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.c) != null && (value = mutableLiveData.getValue()) != null && (first = value.getFirst()) != null) {
            AnonymousClass1457 anonymousClass14572 = this.w;
            String aid5 = null;
            if (anonymousClass14572 != null && (mutableLiveData2 = anonymousClass14572.c) != null && (value2 = mutableLiveData2.getValue()) != null) {
                second = value2.getSecond();
            } else {
                second = null;
            }
            if (first.length() > 0) {
                LandscapeFeedItem landscapeFeedItem = this.v;
                if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, first) && !Intrinsics.areEqual(this.A, second)) {
                    Aweme aweme2 = this.A;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (AwemeRawAdExtensions.LJIIZILJ(aid2)) {
                        if (second != null) {
                            aid3 = second.getAid();
                        } else {
                            aid3 = null;
                        }
                        if (AwemeRawAdExtensions.LJIIZILJ(aid3)) {
                            Aweme aweme3 = this.A;
                            if (aweme3 != null) {
                                aid4 = aweme3.getAid();
                            } else {
                                aid4 = null;
                            }
                            if (second != null) {
                                aid5 = second.getAid();
                            }
                            if (!Intrinsics.areEqual(aid4, aid5) && this.D) {
                                this.D = false;
                                InterfaceC202502145h interfaceC202502145h = this.C;
                                if (interfaceC202502145h != null) {
                                    interfaceC202502145h.onUnBind();
                                }
                            }
                        }
                    }
                    this.A = second;
                }
            }
        }
    }

    public final void LLLILZJ() {
        FrameLayout frameLayout;
        MutableLiveData<Boolean> mutableLiveData;
        if (this.A != null && this.C != null && !this.D) {
            ALog.i("LandscapeMLVideoMidAdsCardPresenter", "initCommerceCard, onBind");
            this.D = true;
            C202506145l c202506145l = new C202506145l();
            c202506145l.LIZ = getQContext().context();
            c202506145l.LIZIZ = this.A;
            c202506145l.LIZJ = getQContext().getFragment();
            c202506145l.LIZLLL = 2;
            View view = this.B;
            if (view instanceof FrameLayout) {
                frameLayout = (FrameLayout) view;
            } else {
                frameLayout = null;
            }
            c202506145l.LJ = frameLayout;
            c202506145l.LJI = new C146A() { // from class: X.145g
                @Override // X.C146A
                public final void onClick() {
                    String string;
                    Aweme aweme;
                    AwemeRawAd awemeRawAdLIZIZ;
                    Long adId;
                    C202500145f c202500145f = this.LIZ;
                    C09DT c09dt = c202500145f.f4136J;
                    if (c09dt != null) {
                        c09dt.k = true;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Aweme aweme2 = c202500145f.A;
                    if (aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("ad_id", string);
                    linkedHashMap.put("is_landscape", ProfileManager.VERSION);
                    String str = c202500145f.LLJZ().g1;
                    LandscapeFeedItem landscapeFeedItem = c202500145f.v;
                    if (landscapeFeedItem != null) {
                        aweme = landscapeFeedItem.getAweme();
                    } else {
                        aweme = null;
                    }
                    C1697090u9g.LJIILJJIL(str, "interstitial_ad_banner_click", linkedHashMap, aweme, null);
                }

                @Override // X.C146A
                public final void realShow() {
                    String string;
                    Aweme aweme;
                    AwemeRawAd awemeRawAdLIZIZ;
                    Long adId;
                    C202500145f c202500145f = this.LIZ;
                    if (!c202500145f.G) {
                        c202500145f.G = true;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Aweme aweme2 = c202500145f.A;
                        if (aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put("ad_id", string);
                        linkedHashMap.put("is_landscape", ProfileManager.VERSION);
                        String str = c202500145f.LLJZ().g1;
                        LandscapeFeedItem landscapeFeedItem = c202500145f.v;
                        if (landscapeFeedItem != null) {
                            aweme = landscapeFeedItem.getAweme();
                        } else {
                            aweme = null;
                        }
                        C1697090u9g.LJIILJJIL(str, "interstitial_ad_banner_show", linkedHashMap, aweme, null);
                    }
                }
            };
            InterfaceC202502145h interfaceC202502145h = this.C;
            if (interfaceC202502145h != null) {
                interfaceC202502145h.LIZJ(c202506145l);
            }
            InterfaceC202502145h interfaceC202502145h2 = this.C;
            if (interfaceC202502145h2 != null) {
                interfaceC202502145h2.onLoad();
            }
            AnonymousClass1457 anonymousClass1457 = this.w;
            if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && !this.E && this.D) {
                ALog.i("LandscapeMLVideoMidAdsCardPresenter", "showCard");
                this.E = true;
                LLLIILIL(new ALambdaS871S0100000_40(this, 185), null, true);
            }
        }
        if (this.A == null && this.D) {
            ALog.i("LandscapeMLVideoMidAdsCardPresenter", "initCommerceCard, onUnBind");
            this.D = false;
            InterfaceC202502145h interfaceC202502145h3 = this.C;
            if (interfaceC202502145h3 != null) {
                interfaceC202502145h3.onUnBind();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Xyy] */
    public C202500145f(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = new InterfaceC1689750txq() { // from class: X.0Xyy
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2, boolean z) {
                String aid;
                C202500145f c202500145f;
                InterfaceC202502145h interfaceC202502145h;
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                if (AwemeRawAdExtensions.LJIIZILJ(str)) {
                    Aweme aweme = this.a.A;
                    String aid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str, aid) && (interfaceC202502145h = (c202500145f = this.a).C) != null) {
                        Aweme aweme2 = c202500145f.A;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        }
                        interfaceC202502145h.LIZLLL(Long.valueOf(j), aid2);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<AdPlayState> mutableLiveData;
        AnonymousClass1457 anonymousClass14572;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.v = landscapeFeedItem;
            if (landscapeFeedItem.getAweme() == null) {
                return;
            }
            View viewViewNullable = getQuery().find(R.id.p7g).viewNullable();
            this.B = viewViewNullable;
            if (viewViewNullable != null) {
                ViewExtensionsKt.makeGone(viewViewNullable);
            }
            this.C = AdLongVideoInsertCardServiceImpl.LIZLLL().LIZJ();
            AnonymousClass1457 anonymousClass14573 = (AnonymousClass1457) ViewModelProviders.of(getFragment()).get(AnonymousClass1457.class);
            this.w = anonymousClass14573;
            if (this.x == null) {
                this.x = new AObserverS270S0100000_40(this, 14);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_40 = this.x;
            if (aObserverS270S0100000_40 != null && anonymousClass14573 != null && (mutableLiveData3 = anonymousClass14573.a) != null) {
                mutableLiveData3.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_40);
            }
            if (this.y == null) {
                this.y = new AObserverS270S0100000_40(this, 12);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_402 = this.y;
            if (aObserverS270S0100000_402 != null && (anonymousClass14572 = this.w) != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                mutableLiveData2.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_402);
            }
            if (this.z == null) {
                this.z = new AObserverS270S0100000_40(this, 13);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_403 = this.z;
            if (aObserverS270S0100000_403 != null && (anonymousClass1457 = this.w) != null && (mutableLiveData = anonymousClass1457.d) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_403);
            }
            this.f4136J = (C09DT) getQContext().vmOfManager(C09DT.class);
        }
    }

    public final void LLLIILIL(Function0 function0, Function0 function02, boolean z) {
        float f;
        float f2;
        View view = this.B;
        if (view == null) {
            return;
        }
        LLLJL();
        this.I = function02;
        if (function0 != null) {
            function0.invoke();
        }
        float[] fArr = new float[2];
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(540L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.145i
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function03 = this.a.I;
                if (function03 != null) {
                    function03.invoke();
                }
                this.a.I = null;
            }
        });
        this.H = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }
}
