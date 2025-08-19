package Y;

import X.InterfaceC21598119Xs;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ad.splash.core.model.SplashAdPeriod;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.miniapp_api.settings.TmaMpShowConfigSettings;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class AObjectS135S0000000_44 implements Function1 {
    public final int $t;

    public static final Object invoke$14(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        return MainActivity.lambda$getAResources$15((CallScope) obj);
    }

    public static final Object invoke$15(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        return MainActivity.lambda$logColdStartForJingxuan$12((CallScope) obj);
    }

    public static final Object invoke$18(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS135S0000000_44(int r2) {
        /*
            r1 = this;
            r1.$t = r2
            switch(r2) {
                case 0: goto La;
                case 1: goto La;
                case 2: goto La;
                case 3: goto L5;
                case 4: goto La;
                case 5: goto La;
                case 6: goto La;
                case 7: goto La;
                case 8: goto La;
                case 9: goto La;
                case 10: goto La;
                case 11: goto La;
                case 12: goto La;
                case 13: goto L5;
                case 14: goto La;
                case 15: goto La;
                case 16: goto La;
                case 17: goto La;
                case 18: goto La;
                case 19: goto La;
                default: goto L5;
            }
        L5:
            r0 = r1
        L6:
            r0.<init>()
            return
        La:
            r0 = r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS135S0000000_44.<init>(int):void");
    }

    public AObjectS135S0000000_44(String str, int i) {
        this.$t = i;
    }

    public static final Object invoke$13(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        InterfaceC21598119Xs interfaceC21598119Xs;
        View view = (View) obj;
        if (view != null && (interfaceC21598119Xs = ((FeedAnchorLayout) view).r) != null) {
            interfaceC21598119Xs.LJIIJJI();
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        AdImageParams adImageParams = (AdImageParams) obj;
        Intrinsics.checkNotNullParameter(adImageParams, "adImageParams");
        adImageParams.LJI = 0;
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        VideoScalingParams videoScalingParams = (VideoScalingParams) obj;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIILJJIL = PhotoScaleScene.GAMECP_GAME_DETAIL;
        return null;
    }

    public static final Object invoke$5(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        VideoScalingParams videoScalingParams = (VideoScalingParams) obj;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIIIZ = true;
        videoScalingParams.LJIIIIZZ = false;
        return null;
    }

    public static final Object invoke$10(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        View view = (View) obj;
        if (view != null) {
            FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) view;
            InterfaceC21598119Xs interfaceC21598119Xs = feedAnchorLayout.r;
            if (interfaceC21598119Xs == null) {
                TimonTransmit.android_view_View_post(feedAnchorLayout, new ARunnableS380S0100000_44(feedAnchorLayout, 37));
                return null;
            }
            interfaceC21598119Xs.LJIILIIL();
            return null;
        }
        return null;
    }

    public static final Object invoke$11(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        View view = (View) obj;
        if (view != null) {
            FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) view;
            InterfaceC21598119Xs interfaceC21598119Xs = feedAnchorLayout.r;
            if (interfaceC21598119Xs == null) {
                TimonTransmit.android_view_View_post(feedAnchorLayout, new ARunnableS380S0100000_44(feedAnchorLayout, 34));
                return null;
            }
            interfaceC21598119Xs.LJII();
            return null;
        }
        return null;
    }

    public static final Object invoke$16(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(6, new AObjectS47S0000000_44(22));
        return callScope.onDefault(new AObjectS47S0000000_44(23));
    }

    public static final Object invoke$17(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS47S0000000_44(28));
        return callScope.onDefault(new AObjectS47S0000000_44(29));
    }

    public static final Object invoke$19(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS47S0000000_44(30));
        return callScope.onDefault(new AObjectS47S0000000_44(31));
    }

    public static final Object invoke$3(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        long j = 1000;
        return new SplashAdPeriod(jSONObject.optLong("start_time") * j, jSONObject.optLong("end_time") * j);
    }

    public static final Object invoke$7(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS47S0000000_44(11));
        return callScope.onDefault(new AObjectS47S0000000_44(12));
    }

    public static final Object invoke$8(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        View view = (View) obj;
        if (view != null) {
            FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) view;
            InterfaceC21598119Xs interfaceC21598119Xs = feedAnchorLayout.r;
            if (interfaceC21598119Xs == null) {
                TimonTransmit.android_view_View_post(feedAnchorLayout, new ARunnableS380S0100000_44(feedAnchorLayout, 33));
                return null;
            }
            interfaceC21598119Xs.LJ();
            return null;
        }
        return null;
    }

    public static final Object invoke$0(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS47S0000000_44(0));
        callScope.on(2, new AObjectS47S0000000_44(1));
        return callScope.onDefault(new AObjectS47S0000000_44(2));
    }

    public static final Object invoke$1(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS47S0000000_44(3));
        callScope.on(2, new AObjectS47S0000000_44(4));
        return callScope.onDefault(new AObjectS47S0000000_44(5));
    }

    public static final Object invoke$12(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        View view = (View) obj;
        if (view != null) {
            FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) view;
            InterfaceC21598119Xs interfaceC21598119Xs = feedAnchorLayout.r;
            if (interfaceC21598119Xs != null) {
                interfaceC21598119Xs.onDestroyView();
            }
            if (feedAnchorLayout.z == QUIModuleBusinessScene.FEED && CommerceService.createICommerceServicebyMonsterPlugin(false).needFixMultiReport(feedAnchorLayout.d, feedAnchorLayout.r)) {
                feedAnchorLayout.r = null;
            }
        }
        return null;
    }

    public static final Object invoke$6(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS47S0000000_44(9));
        callScope.on(5, new AObjectS47S0000000_44(10));
        return callScope.onDefault(new Function0() { // from class: X.0YS3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                if (C876010YIa.LIZ == null) {
                    C876010YIa.LIZ = SharePrefCache.inst().getIsHotSearchBillboardEnable().getCache();
                }
                return Boolean.valueOf(C876010YIa.LIZ.booleanValue());
            }
        });
    }

    public static final Object invoke$9(AObjectS135S0000000_44 aObjectS135S0000000_44, Object obj) {
        View view = (View) obj;
        if (view != null) {
            FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) view;
            if (TmaMpShowConfigSettings.canReportMpShow()) {
                if (feedAnchorLayout.r == null) {
                    TimonTransmit.android_view_View_post(feedAnchorLayout, new ARunnableS380S0100000_44(feedAnchorLayout, 36));
                    return null;
                }
                Task.call(new ACallableS431S0100000_44(feedAnchorLayout, 0), MobClickHelper.getExecutorService());
                return null;
            }
            return null;
        }
        return null;
    }
}
