package X;

import Y.AConsumerS133S0100000_46;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeRequest;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AWS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWS {
    public static final GoldLikeRequest LIZ;
    public static volatile boolean LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (GoldLikeRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(GoldLikeRequest.class);
    }

    public static String LIZIZ(String str, String str2) {
        String str3;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        AwemeLiteStruct liteInfoV22;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct2;
        if (str.length() == 0) {
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTokenFromCache, awemeId:");
            sb.append(str2);
            sb.append(", cacheToken:");
            if (awemeById == null || (liteInfoV22 = awemeById.getLiteInfoV2()) == null || (awemeLiteInteractionStruct2 = liteInfoV22.awemeLiteInteractionInfo) == null || (str3 = awemeLiteInteractionStruct2.itemToken) == null) {
                str3 = "";
            }
            sb.append(str3);
            C779860Ubl.LIZJ("GoldLikeApi", StringBuilderCache.release(sb));
            if (awemeById == null || (liteInfoV2 = awemeById.getLiteInfoV2()) == null || (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) == null || (str = awemeLiteInteractionStruct.itemToken) == null) {
                return "";
            }
        }
        return str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:6|(2:10|(2:12|(1:14))(0))(0)|15|(14:17|(0)|24|(2:28|(1:30)(1:50))(0)|(1:34)|35|(1:41)|42|(1:48)|49|57|52|55|56)(1:51)|23|24|(3:26|28|(0)(0))(0)|(2:32|34)|35|(2:37|41)(0)|42|(3:44|46|48)|49|57|52|55|56) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ca, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cb, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.inc1.gol6.gol30", "palon", "java/lang/NumberFormatException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[PHI: r2
      0x0029: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:11:0x0027, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f A[PHI: r2
      0x002f: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:11:0x0027, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b2 A[PHI: r19
      0x00b2: PHI (r19v2 java.lang.String) = (r19v0 java.lang.String), (r19v3 java.lang.String) binds: [B:29:0x0057, B:27:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Single LIZJ(int r21, final com.ss.android.ugc.aweme.feed.model.Aweme r22, final java.lang.String r23, final boolean r24) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AWS.LIZJ(int, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):io.reactivex.Single");
    }

    public static Single LIZ(String awemeId, String itemToken, String cursor, int i, String topReqIDs, String itemRecordToken) throws NumberFormatException {
        long jLongValue;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(itemToken, "itemToken");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(topReqIDs, "topReqIDs");
        Intrinsics.checkNotNullParameter(itemRecordToken, "itemRecordToken");
        String strLIZIZ = LIZIZ(itemToken, awemeId);
        GoldLikeRequest goldLikeRequest = LIZ;
        try {
            Long lValueOf = Long.valueOf(awemeId);
            Intrinsics.checkNotNull(lValueOf);
            jLongValue = lValueOf.longValue();
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.gol6.gol30", "palon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            jLongValue = 0;
        }
        Single<C1139710feg<C1AW8>> singleDoOnError = goldLikeRequest.getGoldLikeList(jLongValue, strLIZIZ, cursor, i, topReqIDs, itemRecordToken, 20).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(314), NitaOptAB.OPEN_ALL)).doOnError(new AConsumerS133S0100000_46((Function1) AFLambdaS365S0000000_12.get$arr$(924), NitaOptAB.OPEN_ALL));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }
}
