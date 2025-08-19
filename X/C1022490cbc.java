package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheTimeAB;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.api.HotSpotAwemeCheckApi;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022490cbc {
    public static final C1022490cbc LIZ = new C1022490cbc();

    public static boolean LIZ(long j) {
        if (j <= 0 || System.currentTimeMillis() - j > ((Number) HotSpotChannelCacheTimeAB.LIZ.getValue()).longValue() * 1000) {
            return false;
        }
        return true;
    }

    public static C01W0 LIZIZ(Aweme aweme) {
        Long lSafeToLong;
        C01W0 c01w0CreateFailure;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        Object obj = null;
        if (aid == null || (lSafeToLong = IMExtKt.safeToLong(aid)) == null) {
            return null;
        }
        long jLongValue = lSafeToLong.longValue();
        try {
            C1022500cbd c1022500cbd = HotSpotAwemeCheckApi.LIZ;
            List<Long> aids = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLongValue));
            c1022500cbd.getClass();
            Intrinsics.checkNotNullParameter(aids, "aids");
            c01w0CreateFailure = ((HotSpotAwemeCheckApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(HotSpotAwemeCheckApi.class)).check(aids).blockingFirst();
            Result.m1866constructorimpl(c01w0CreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.ca.rep.HotSpotChannelCacheChecker", "serverCheck", "java/lang/Throwable", ProfileManager.VERSION);
            c01w0CreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(c01w0CreateFailure);
        }
        Result.m1873isSuccessimpl(c01w0CreateFailure);
        Result.m1869exceptionOrNullimpl(c01w0CreateFailure);
        if (!Result.m1872isFailureimpl(c01w0CreateFailure)) {
            obj = c01w0CreateFailure;
        }
        return (C01W0) obj;
    }
}
