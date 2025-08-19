package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayCacheHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551590LdS {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public static void LIZ(long j, Aweme aweme) {
        String aid;
        String aid2;
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (MLChannelCacheCategoryOpt.LIZ().LJIL() == 4 && MLChannelCacheCategoryOpt.LIZ().LJJIFFI()) {
                    Lazy lazy = CacheRepository.LIZ;
                    String str = CacheRepository.LIZ().LIZIZ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str, aid)) {
                        if (aweme == null || (aid2 = aweme.getAid()) == null) {
                            aid2 = "";
                        }
                        CacheRepository.LIZ().getClass();
                        BaseCacheRepository.LJ().storeString("first_big_card_aweme_aid", aid2);
                        BaseCacheRepository.LJ().storeLong("first_big_card_aweme_progress", j);
                        Lazy lazy2 = ContinuePlayCacheHelper.LIZ;
                        ContinuePlayCacheHelper.LJIIIZ(j, aweme, false);
                    }
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.car.pla41.top5.pl.pla42", "wrpro2whfirbigcarpl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
