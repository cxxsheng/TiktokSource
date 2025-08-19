package X;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.service.IAdViewTagService;
import com.ss.android.ugc.aweme.feed.experiment.FeedAdCleanModeSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.192Y, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C192Y implements C192T {
    public final ViewGroup a;
    public Context b;
    public Aweme c;
    public BaseMaskLayoutDelegate d;
    public C215161192e e;
    public RelativeLayout f;
    public int g;
    public boolean h;
    public final RunnableC215159192c i;
    public Animator j;
    public boolean k;

    @Override // X.C192T
    public final void LJJJJZ() {
        this.h = true;
    }

    @Override // X.C192T
    public final boolean p() {
        return this.k;
    }

    static {
        new Object() { // from class: X.192a
        };
    }

    @Override // X.C192T
    public final void f0() {
        if (this.a.getVisibility() != 8) {
            this.a.setVisibility(8);
        }
        ThreadUtils.LIZJ(1000L, this.i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.192c] */
    public C192Y(ViewGroup feedAdLayout) {
        Intrinsics.checkNotNullParameter(feedAdLayout, "feedAdLayout");
        this.a = feedAdLayout;
        this.i = new Runnable() { // from class: X.192c
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws android.content.res.Resources.NotFoundException {
                /*
                    r6 = this;
                    X.192Y r3 = r6.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.c
                    java.lang.String r1 = "mAweme"
                    r4 = 0
                    if (r0 != 0) goto Ld
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r0 = r4
                Ld:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                    if (r0 == 0) goto L28
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.c
                    if (r0 != 0) goto L1b
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r0 = r4
                L1b:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.getNativeCardType()
                    r3.g = r0
                L28:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.c
                    if (r0 != 0) goto L30
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r0 = r4
                L30:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                    if (r0 == 0) goto Lca
                    java.lang.String r1 = r0.getType()
                L3a:
                    java.lang.String r0 = "live_appoint"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    r2 = 1
                    java.lang.String r5 = "adMaskParams"
                    if (r0 == 0) goto L78
                    X.192e r0 = r3.e
                    if (r0 != 0) goto L4d
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                    r0 = r4
                L4d:
                    java.lang.String r0 = r0.LIZJ()
                    boolean r0 = X.C193I.LJIIJJI(r0)
                    if (r0 == 0) goto L78
                    com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate r2 = new com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate
                    android.view.ViewGroup r1 = r3.a
                    X.192e r0 = r3.e
                    if (r0 != 0) goto L76
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                L62:
                    r2.<init>(r1, r4)
                    r3.d = r2
                L67:
                    com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate r0 = r3.d
                    if (r0 == 0) goto L6e
                    r0.LJII()
                L6e:
                    com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate r0 = r3.d
                    if (r0 == 0) goto L75
                    r0.LJI()
                L75:
                    return
                L76:
                    r4 = r0
                    goto L62
                L78:
                    int r1 = r3.g
                    if (r1 == 0) goto Lb9
                    if (r1 == r2) goto La8
                    r0 = 2
                    if (r1 == r0) goto L97
                    r0 = 7
                    if (r1 == r0) goto L97
                    X.197A r2 = new X.197A
                    android.view.ViewGroup r1 = r3.a
                    X.192e r0 = r3.e
                    if (r0 != 0) goto L95
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                L8f:
                    r2.<init>(r1, r4)
                L92:
                    r3.d = r2
                    goto L67
                L95:
                    r4 = r0
                    goto L8f
                L97:
                    X.197B r2 = new X.197B
                    android.view.ViewGroup r1 = r3.a
                    X.192e r0 = r3.e
                    if (r0 != 0) goto La6
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                La2:
                    r2.<init>(r1, r4)
                    goto L92
                La6:
                    r4 = r0
                    goto La2
                La8:
                    X.197A r2 = new X.197A
                    android.view.ViewGroup r1 = r3.a
                    X.192e r0 = r3.e
                    if (r0 != 0) goto Lb7
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                Lb3:
                    r2.<init>(r1, r4)
                    goto L92
                Lb7:
                    r4 = r0
                    goto Lb3
                Lb9:
                    X.197C r2 = new X.197C
                    android.view.ViewGroup r1 = r3.a
                    X.192e r0 = r3.e
                    if (r0 != 0) goto Lc8
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                Lc4:
                    r2.<init>(r1, r4)
                    goto L92
                Lc8:
                    r4 = r0
                    goto Lc4
                Lca:
                    r1 = r4
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC215159192c.run():void");
            }
        };
    }

    @Override // X.C192T
    public final void G(C215161192e adMaskParams) {
        Intrinsics.checkNotNullParameter(adMaskParams, "adMaskParams");
        Context context = adMaskParams.LIZ;
        RelativeLayout relativeLayout = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.b = context;
        this.c = adMaskParams.LIZIZ();
        if (adMaskParams.LIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adViewController");
        }
        RelativeLayout relativeLayout2 = adMaskParams.LJFF;
        if (relativeLayout2 != null) {
            relativeLayout = relativeLayout2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
        }
        this.f = relativeLayout;
        this.e = adMaskParams;
    }

    @Override // X.C192T
    public final boolean LLLLZLLIL(C21400518iG adMaskShowCallback) throws JSONException {
        HashMap map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(adMaskShowCallback, "adMaskShowCallback");
        if (this.d == null) {
            return false;
        }
        this.k = true;
        C215161192e c215161192e = this.e;
        Aweme aweme = null;
        if (c215161192e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adMaskParams");
            c215161192e = null;
        }
        if (C193I.LJIIJJI(c215161192e.LIZJ())) {
            Aweme aweme2 = this.c;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            if (awemeRawAdLIZIZ != null) {
                Aweme aweme3 = this.c;
                if (aweme3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme3 = null;
                }
                if (AwemeRawAdExtensions.LJII(aweme3)) {
                    String creativeId = awemeRawAdLIZIZ.getCreativeIdStr();
                    String logExtra = awemeRawAdLIZIZ.getLogExtra();
                    Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                    C12YW.LIZIZ("button_show", creativeId, "bg_download_button", logExtra);
                } else {
                    String creativeId2 = awemeRawAdLIZIZ.getCreativeIdStr();
                    String logExtra2 = awemeRawAdLIZIZ.getLogExtra();
                    Intrinsics.checkNotNullParameter(creativeId2, "creativeId");
                    C12YW.LIZIZ("button_show", creativeId2, "bg_more_button", logExtra2);
                }
                Aweme aweme4 = this.c;
                if (aweme4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme4 = null;
                }
                C1678560tfn.LIZ("mp_show", aweme4, "general_search", null);
            }
        } else {
            Aweme aweme5 = this.c;
            if (aweme5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme5 = null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5);
            if (awemeRawAdLIZIZ2 != null) {
                HashMap map3 = new HashMap();
                map3.put("background_type", String.valueOf(awemeRawAdLIZIZ2.getNativeCardType()));
                map3.put("is_from_lynx_fail", Boolean.valueOf(this.h));
                if (!map3.isEmpty()) {
                    map = new HashMap();
                    map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map3));
                } else {
                    map = null;
                }
                C1033110csk c1033110csk = new C1033110csk();
                c1033110csk.LIZ = awemeRawAdLIZIZ2;
                if (map != null) {
                    map2 = MapsKt__MapsKt.toMap(map);
                } else {
                    map2 = null;
                }
                c1033110csk.LJ = map2;
                c1033110csk.LIZJ = false;
                AdLogService.LJI().onV1AdEvent("background_ad", "othershow", c1033110csk.LIZ(), awemeRawAdLIZIZ2);
            }
            Aweme aweme6 = this.c;
            if (aweme6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme6 = null;
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme6);
            C1033110csk c1033110csk2 = new C1033110csk();
            c1033110csk2.LIZ = awemeRawAdLIZIZ3;
            JSONObject jSONObjectLIZ = c1033110csk2.LIZ();
            if (awemeRawAdLIZIZ3 != null) {
                AdLogService.LJI().onV1AdEvent("background_ad", "button_show", jSONObjectLIZ, awemeRawAdLIZIZ3);
            }
        }
        this.a.setAlpha(0.0f);
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
            relativeLayout = null;
        }
        C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(relativeLayout);
        RelativeLayout relativeLayout2 = this.f;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
            relativeLayout2 = null;
        }
        c1358390lLOLIZIZ.LJFF = new C1356440lIF(relativeLayout2, 1.0f, 0.0f);
        c1358390lLOLIZIZ.LIZJ = new ALambdaS517S0200000_44(this, adMaskShowCallback, 7);
        c1358390lLOLIZIZ.LIZJ(150L);
        Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
        this.j = animatorLIZIZ;
        if (animatorLIZIZ != null) {
            animatorLIZIZ.start();
        }
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = true;
        if (this.g == 0) {
            Context context = this.b;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            if (C0HHR.LIZIZ(context)) {
                try {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ic__res_0x7f0a3a0e);
                    Result.m1866constructorimpl(Boolean.valueOf(TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.192Z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.sendAccessibilityEvent(128);
                        }
                    }, 600L)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.mas.adm1", "sadlay", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ic__res_0x7f0a3a0e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            IAdViewTagService iAdViewTagServiceLIZJ = AdViewTagService.LIZJ();
            Aweme aweme7 = this.c;
            if (aweme7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme = aweme7;
            }
            iAdViewTagServiceLIZJ.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, aweme, "feed_operation_button", "bg_more_button");
        }
        return true;
    }

    @Override // X.C192T
    public final void LJLJL(final boolean z, final C21400118iC adMaskHideCallback) {
        Intrinsics.checkNotNullParameter(adMaskHideCallback, "adMaskHideCallback");
        if (this.d == null || !this.k) {
            return;
        }
        Animator animator = this.j;
        if (animator != null) {
            animator.cancel();
        }
        RelativeLayout relativeLayout = null;
        this.j = null;
        this.k = false;
        this.a.setAlpha(1.0f);
        this.a.animate().alpha(0.0f).setDuration(150L).withEndAction(new Runnable() { // from class: X.192X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.setVisibility(8);
                if (z) {
                    adMaskHideCallback.resumePlay();
                }
                Aweme aweme = this.a.c;
                if (aweme == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme = null;
                }
                EventBusWrapper.post(new C545990LMs(false, aweme.getAid()));
            }
        }).start();
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = false;
        Lazy lazy = FeedAdCleanModeSetting.LIZ;
        Aweme aweme = this.c;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (FeedAdCleanModeSetting.LIZ(aweme)) {
            C215161192e c215161192e = this.e;
            if (c215161192e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adMaskParams");
                c215161192e = null;
            }
            c215161192e.LIZ().LIZ(false);
        } else {
            RelativeLayout relativeLayout2 = this.f;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = this.f;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
            relativeLayout3 = null;
        }
        C1358390lLO c1358390lLOLIZIZ = C1358410lLQ.LIZIZ(relativeLayout3);
        RelativeLayout relativeLayout4 = this.f;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetContainer");
        } else {
            relativeLayout = relativeLayout4;
        }
        c1358390lLOLIZIZ.LJFF = new C1356440lIF(relativeLayout, 0.0f, 1.0f);
        c1358390lLOLIZIZ.LIZJ(150L);
        Animator animatorLIZIZ = c1358390lLOLIZIZ.LIZIZ();
        if (animatorLIZIZ != null) {
            animatorLIZIZ.start();
        }
    }
}
