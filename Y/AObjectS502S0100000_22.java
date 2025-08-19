package Y;

import X.C0ZP4;
import X.C1EWF;
import X.C21247717yi;
import X.C21247917yk;
import X.C2125708Ei;
import X.C21604219a1;
import X.C903530ZPw;
import X.C903750ZQs;
import X.InterfaceC928930aAi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.coupon.CouponServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AvatarPendant;
import com.ss.android.ugc.aweme.feed.ui.AdCouponView;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public class AObjectS502S0100000_22 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS502S0100000_22 aObjectS502S0100000_22) {
        List<C21247917yk> list = ((C21247717yi) aObjectS502S0100000_22.l0).c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((C21247917yk) obj).LIZIZ), obj);
        }
        return linkedHashMap;
    }

    public static final Object invoke$1(AObjectS502S0100000_22 aObjectS502S0100000_22) {
        C0ZP4 c0zp4;
        boolean z;
        boolean z2;
        boolean z3;
        C903530ZPw c903530ZPwContext;
        C903750ZQs config;
        C1EWF.LIZIZ(6, FunctoolsKt.LIZIZ(aObjectS502S0100000_22), "预览流onMixedAudioDetected");
        LivePlayerView livePlayerView = ((AbsPlayerWidget) aObjectS502S0100000_22.l0).f7909t;
        C0ZP4 c0zp42 = null;
        if (livePlayerView != null && (config = livePlayerView.getConfig()) != null) {
            c0zp4 = config.LIZ;
        } else {
            c0zp4 = null;
        }
        ILivePlayerClient iLivePlayerClient = ((AbsPlayerWidget) aObjectS502S0100000_22.l0).u;
        if (iLivePlayerClient != null && (c903530ZPwContext = iLivePlayerClient.context()) != null) {
            c0zp42 = c903530ZPwContext.LIZJ;
        }
        boolean zAreEqual = Intrinsics.areEqual(c0zp4, c0zp42);
        ILivePlayerClient iLivePlayerClient2 = ((AbsPlayerWidget) aObjectS502S0100000_22.l0).u;
        boolean z4 = true;
        if (iLivePlayerClient2 != null && !iLivePlayerClient2.isMute()) {
            z = true;
        } else {
            z = false;
        }
        ILivePlayerClient iLivePlayerClient3 = ((AbsPlayerWidget) aObjectS502S0100000_22.l0).u;
        if (iLivePlayerClient3 != null && iLivePlayerClient3.isPlaying()) {
            z2 = true;
        } else {
            z2 = false;
        }
        AbsPlayerWidget absPlayerWidget = (AbsPlayerWidget) aObjectS502S0100000_22.l0;
        if (absPlayerWidget.j && !absPlayerWidget.G && absPlayerWidget.C) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (zAreEqual && z2 && z && !z3) {
            C1EWF.LIZIZ(6, FunctoolsKt.LIZIZ(aObjectS502S0100000_22), "预览流业务侧串音");
        } else {
            z4 = false;
        }
        return Boolean.valueOf(z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0aEX] */
    public static final Object invoke$2(AObjectS502S0100000_22 aObjectS502S0100000_22) {
        AvatarPendant avatarPendant;
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS502S0100000_22.l0;
        TreasureBoxView treasureBoxView = c21604219a1.G;
        if (treasureBoxView != null) {
            treasureBoxView.LJI();
        }
        final AdCouponView adCouponView = c21604219a1.I;
        if (adCouponView != null && adCouponView.j && adCouponView.i && !adCouponView.h) {
            adCouponView.h = true;
            adCouponView.setViewVisible(8);
            if (adCouponView.k) {
                adCouponView.l = false;
                long showSeconds = 0;
                if (!adCouponView.f10084m && ((avatarPendant = adCouponView.g) == null || avatarPendant.getShowSeconds() >= 0)) {
                    AvatarPendant avatarPendant2 = adCouponView.g;
                    if (avatarPendant2 != null) {
                        showSeconds = avatarPendant2.getShowSeconds();
                    }
                    showSeconds *= 1000;
                }
                TransmitHandler transmitHandler = adCouponView.o;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacks2(transmitHandler, adCouponView.s);
                }
                TransmitHandler transmitHandler2 = adCouponView.o;
                if (transmitHandler2 != null) {
                    transmitHandler2.postDelayed(adCouponView.s, showSeconds);
                }
                if (!adCouponView.LIZIZ()) {
                    adCouponView.n = null;
                    CouponServiceImpl.LJ().LIZJ(new InterfaceC928930aAi<C2125708Ei>() { // from class: X.0aEX
                        @Override // X.InterfaceC928930aAi
                        public final void onFailed(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            AdCouponView adCouponView2 = adCouponView;
                            if (adCouponView2.j && adCouponView2.i && adCouponView2.h) {
                                adCouponView2.setViewVisible(8);
                                adCouponView.LIZLLL(2, false);
                            }
                        }

                        @Override // X.InterfaceC928930aAi
                        public final void onSuccess(C2125708Ei c2125708Ei) {
                            C2125708Ei result = c2125708Ei;
                            Intrinsics.checkNotNullParameter(result, "result");
                            adCouponView.n = result.LIZ();
                            adCouponView.LIZJ();
                        }
                    });
                }
            } else if (adCouponView.i) {
                adCouponView.LIZLLL(2, false);
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$0(AObjectS502S0100000_22 aObjectS502S0100000_22) {
        boolean z;
        boolean z2;
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("内流onMixedAudioDetected ");
        sb.append(((LivePlayerWidget) aObjectS502S0100000_22.l0).getGetFragment().invoke().isUserVisible());
        ALogger.e("LivePlayer", StringBuilderCache.release(sb));
        ILivePlayerClient iLivePlayerClientSh = ((LivePlayerWidget) aObjectS502S0100000_22.l0).Sh();
        boolean z4 = true;
        if (iLivePlayerClientSh != null && !iLivePlayerClientSh.isMute()) {
            z = true;
        } else {
            z = false;
        }
        ILivePlayerClient iLivePlayerClientSh2 = ((LivePlayerWidget) aObjectS502S0100000_22.l0).Sh();
        if (iLivePlayerClientSh2 != null && iLivePlayerClientSh2.isPlaying()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (((LivePlayerWidget) aObjectS502S0100000_22.l0).getGetFragment().invoke().isResumed() && ((LivePlayerWidget) aObjectS502S0100000_22.l0).getGetFragment().invoke().isUserVisible()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((LivePlayerWidget) aObjectS502S0100000_22.l0).si() && z2 && z && !z3) {
            ALogger.e("LivePlayer", "内流业务侧串音");
        } else {
            z4 = false;
        }
        return Boolean.valueOf(z4);
    }

    public AObjectS502S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
