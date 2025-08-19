package X;

import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import androidx.lifecycle.ViewModel;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697580uAT extends ViewModel {
    public String b;
    public String a = "";
    public final LRUCache<String, C1697590uAU> c = new LRUCache<>(3);

    public final void Yk1(Aweme aweme) {
        C1697590uAU c1697590uAULIZIZ;
        String seriesId = aweme.getSeriesId();
        if (seriesId != null && seriesId.length() != 0 && (c1697590uAULIZIZ = this.c.LIZIZ(seriesId)) != null) {
            ((ArrayList) c1697590uAULIZIZ.LJIIIIZZ).clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.Aweme Zk1(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            r10 = this;
            java.lang.String r1 = r11.getSeriesId()
            if (r1 == 0) goto L11
            int r0 = r1.length()
            if (r0 == 0) goto L11
            r0 = 0
        Ld:
            r9 = 0
            if (r0 == 0) goto L13
            return r9
        L11:
            r0 = 1
            goto Ld
        L13:
            com.bytedance.frameworks.baselib.network.http.util.LRUCache<java.lang.String, X.0uAU> r0 = r10.c
            java.lang.Object r3 = r0.LIZIZ(r1)
            X.0uAU r3 = (X.C1697590uAU) r3
            if (r3 == 0) goto L85
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r3.LJIIIIZZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L85
            com.ss.ugc.aweme.SeriesStructV2 r0 = r11.seriesInfo
            if (r0 == 0) goto L7f
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L7f
            long r0 = r0.currentEpisode
        L31:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r4 = r3.LJIIIIZZ
            r5 = 0
            kotlin.jvm.internal.ALambdaS12S0000100_4 r7 = new kotlin.jvm.internal.ALambdaS12S0000100_4
            r2 = 6
            r7.<init>(r0, r2)
            r8 = 3
            r6 = r5
            int r0 = kotlin.collections.CollectionsKt.binarySearch$default(r4, r5, r6, r7, r8, r9)
            if (r0 < 0) goto L7c
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r3.LJIIIIZZ
            int r0 = r0 + 1
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            if (r5 == 0) goto L7d
            java.lang.String r0 = r5.getSeriesId()
        L52:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L85
            if (r5 == 0) goto L7a
            java.lang.String r1 = r5.getSeriesId()
        L5e:
            java.lang.String r0 = r11.getSeriesId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L85
            if (r5 == 0) goto L77
            long r3 = r5.getSeriesCurrentEpisode()
        L6e:
            long r1 = r11.getSeriesCurrentEpisode()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L85
            return r5
        L77:
            r3 = -1
            goto L6e
        L7a:
            r1 = r9
            goto L5e
        L7c:
            r5 = r9
        L7d:
            r0 = r9
            goto L52
        L7f:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L31
        L85:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1697580uAT.Zk1(com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    public final Observable al1(String str, Aweme aweme, String str2, long j) {
        long j2;
        String strRelease;
        String str3;
        SeriesStatsStruct seriesStatsStruct;
        String seriesId = aweme.getSeriesId();
        if (seriesId != null && seriesId.length() != 0) {
            C1697590uAU c1697590uAULIZIZ = this.c.LIZIZ(seriesId);
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                j2 = seriesStatsStruct.currentEpisode;
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (c1697590uAULIZIZ == null) {
                String str4 = this.a;
                String str5 = this.b;
                GrantByStrategyConfig grantByStrategyConfig = aweme.grantByStrategyConfig;
                if (grantByStrategyConfig != null) {
                    str3 = grantByStrategyConfig.grantStrategyType;
                } else {
                    str3 = null;
                }
                c1697590uAULIZIZ = c1697590uAU;
                C1697590uAU c1697590uAU = new C1697590uAU(str4, str5, seriesId, str3, str, j2, j, str2);
                this.c.LIZJ(seriesId, c1697590uAULIZIZ);
            } else {
                c1697590uAULIZIZ.LIZLLL = j2;
                c1697590uAULIZIZ.LJFF = j;
                c1697590uAULIZIZ.LJI = str;
                c1697590uAULIZIZ.LJII = str2;
            }
            long j3 = c1697590uAULIZIZ.LIZLLL;
            C1696280u8N c1696280u8N = (C1696280u8N) c1697590uAULIZIZ.LJIIIZ.getValue();
            String str6 = c1697590uAULIZIZ.LIZJ;
            String str7 = c1697590uAULIZIZ.LIZIZ;
            if (str7 != null && str7.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1697590uAULIZIZ.LIZ);
                sb.append('_');
                sb.append(c1697590uAULIZIZ.LIZIZ);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = c1697590uAULIZIZ.LIZ;
            }
            Observable map = C1696280u8N.LIZJ(c1696280u8N, str6, j3, 2, 3, "preload", strRelease, 1, c1697590uAULIZIZ.LJFF, 0, c1697590uAULIZIZ.LJ, 0, null, 0L, 0, 0, null, null, c1697590uAULIZIZ.LJI, c1697590uAULIZIZ.LJII, null, null, null, null, 7994624).doOnError(new AConsumerS112S0100000_25(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.vm.PreloadSeriesRepo$preloadNextData$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    ApiException apiException;
                    CronetIOException cronetIOException;
                    Throwable th2 = th;
                    if ((th2 instanceof CronetIOException) && (cronetIOException = (CronetIOException) th2) != null) {
                        cronetIOException.getStatusCode();
                    } else if ((th2 instanceof ApiServerException) && (apiException = (ApiException) th2) != null) {
                        apiException.getErrorCode();
                    }
                    return Unit.INSTANCE;
                }
            }, 94)).map(new AFunctionS458S0100000_25(new ALambdaS498S0200000_25(c1697590uAULIZIZ, aweme, 40), 11));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }
}
