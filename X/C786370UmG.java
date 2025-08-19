package X;

import Y.AConsumerS106S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS10S2300000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786370UmG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, String str2, Function1 function1) {
        Object objValueOf;
        String uid;
        String requestId;
        User author;
        C193J.LIZIZ.getClass();
        String str3 = "";
        if (!C193J.LJFF(aweme)) {
            if (str != null) {
                str3 = str;
            }
            function1.invoke(str3);
            return;
        }
        InterfaceC787010UnI interfaceC787010UnILIZIZ = C786380UmH.LIZIZ();
        try {
            Intrinsics.checkNotNull(str2);
        } catch (Exception e) {
            e = e;
        }
        try {
            objValueOf = Integer.valueOf(((LiveStateManagerV2) interfaceC787010UnILIZIZ).LJ(aweme, str2));
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ut.top36", "asqlivsta", "java/lang/Exception", ProfileManager.VERSION);
            objValueOf = Unit.INSTANCE;
            IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
            LiveStateManagerV2 liveStateManagerV2 = (LiveStateManagerV2) interfaceC787010UnILIZIZ;
            LiveStateApi liveStateApiLJI = liveStateManagerV2.LJI();
            uid = null;
            if (aweme != null) {
                uid = author.getUid();
            }
            String string = objValueOf.toString();
            String strValueOf = String.valueOf(iAdSupportServiceLJIJ.LJIIIIZZ(aweme));
            String strValueOf2 = String.valueOf(iAdSupportServiceLJIJ.LJIIL(aweme));
            if (aweme != null) {
                str3 = requestId;
            }
            liveStateApiLJI.checkUserLiveStatus(uid, string, strValueOf, strValueOf2, str3, "", (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.ad.feed.utils.TopLiveTextHelper$asyncQueryLiveStatus$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS10S2300000_19(function1, (Function1<? super String, Unit>) str, (String) liveStateManagerV2, (InterfaceC787010UnI) str2, (String) aweme, (Aweme) 2), 110), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(275), 110));
        }
        IAdSupportService iAdSupportServiceLJIJ2 = LiveAdSupportService.LJIJ();
        LiveStateManagerV2 liveStateManagerV22 = (LiveStateManagerV2) interfaceC787010UnILIZIZ;
        LiveStateApi liveStateApiLJI2 = liveStateManagerV22.LJI();
        uid = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        String string2 = objValueOf.toString();
        String strValueOf3 = String.valueOf(iAdSupportServiceLJIJ2.LJIIIIZZ(aweme));
        String strValueOf22 = String.valueOf(iAdSupportServiceLJIJ2.LJIIL(aweme));
        if (aweme != null && (requestId = aweme.getRequestId()) != null) {
            str3 = requestId;
        }
        liveStateApiLJI2.checkUserLiveStatus(uid, string2, strValueOf3, strValueOf22, str3, "", (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.ad.feed.utils.TopLiveTextHelper$asyncQueryLiveStatus$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS10S2300000_19(function1, (Function1<? super String, Unit>) str, (String) liveStateManagerV22, (InterfaceC787010UnI) str2, (String) aweme, (Aweme) 2), 110), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(275), 110));
    }
}
