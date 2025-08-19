package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.AlbumType;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.SortKey;
import com.ss.android.ugc.aweme.memories.utils.LocalMemoryPreprocessUtil;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.AggregateStrategy;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.AggregateTagWeight;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0QaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677010QaG {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

    public static final C676990QaE LIZLLL(LaunchConfig launchConfig) {
        String dateRanges;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        if (!C1387520m6N.LIZIZ(launchConfig) && !C1387520m6N.LIZJ(launchConfig)) {
            if (!C1387520m6N.LJFF(launchConfig) && !C1387520m6N.LJ(launchConfig)) {
                AggregateStrategy aggregateStrategy = launchConfig.getAggregateStrategy();
                if (aggregateStrategy != null && (dateRanges = aggregateStrategy.getDateRanges()) != null && !StringsKt__StringsKt.isBlank(dateRanges)) {
                    return LIZ(launchConfig);
                }
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LaunchConfig scene=");
                sb.append(launchConfig.getScene());
                sb.append(" is Illegal");
                String strRelease = StringBuilderCache.release(sb);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(illegalArgumentException, strRelease);
                launchConfig.setScene("flashback");
                return LIZIZ(0, C677030QaI.LIZJ());
            }
            return LIZ(launchConfig);
        }
        return LIZIZ(0, C677030QaI.LIZJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C676990QaE LIZ(LaunchConfig launchConfig) {
        String dateRanges;
        Object objCreateFailure;
        int i;
        List<AggregateTagWeight> tagWeightList;
        boolean aggregateVideo;
        Integer maxScanPhotoCount;
        Integer maxVideoDuration;
        Integer maxAssetsCount;
        Boolean assetSortCreateTime;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        AggregateStrategy aggregateStrategy = launchConfig.getAggregateStrategy();
        int i2 = 0;
        if (aggregateStrategy != null && (dateRanges = aggregateStrategy.getDateRanges()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean aggregateImage = true;
            try {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) dateRanges, new String[]{"_"}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"/"}, (boolean) i2, i2, 6, (Object) null);
                    arrayList2.add(new C677020QaH((String) listSplit$default.get(i2), (String) listSplit$default.get(1)));
                    SimpleDateFormat simpleDateFormat = LIZ;
                    Date date = simpleDateFormat.parse((String) listSplit$default.get(i2));
                    Intrinsics.checkNotNull(date);
                    long j = 1000;
                    Long lValueOf = Long.valueOf(date.getTime() / j);
                    Date date2 = simpleDateFormat.parse((String) listSplit$default.get(1));
                    Intrinsics.checkNotNull(date2);
                    arrayList.add(new Pair(lValueOf, Long.valueOf(((date2.getTime() + 86400000) - 1) / j)));
                    i2 = 0;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ext2.agg6", "gen1daran3agg3i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return LIZIZ(0, C677030QaI.LIZJ());
            }
            C676990QaE c676990QaE = new C676990QaE();
            ArrayList<Pair<Long, Long>> arrayList3 = new ArrayList<>();
            arrayList3.addAll(arrayList);
            c676990QaE.LIZ = arrayList3;
            AlbumType albumType = AlbumType.MultiTimePeriod;
            Intrinsics.checkNotNullParameter(albumType, "<set-?>");
            c676990QaE.LJFF = albumType;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiTime_");
            sb.append(Md5Utils.hexDigest(dateRanges));
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c676990QaE.LJI = strRelease;
            AggregateStrategy aggregateStrategy2 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy2 != null && (assetSortCreateTime = aggregateStrategy2.getAssetSortCreateTime()) != null) {
                i = 0;
                Map<SortKey, Boolean> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(SortKey.AssetCreateTime, Boolean.valueOf(assetSortCreateTime.booleanValue())));
                Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
                c676990QaE.LJII = mapMutableMapOf;
            } else {
                i = 0;
                Map<SortKey, Boolean> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(SortKey.AssetCreateTime, Boolean.TRUE));
                Intrinsics.checkNotNullParameter(mapMutableMapOf2, "<set-?>");
                c676990QaE.LJII = mapMutableMapOf2;
            }
            AggregateStrategy aggregateStrategy3 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy3 != null && (maxAssetsCount = aggregateStrategy3.getMaxAssetsCount()) != null) {
                c676990QaE.LJIIIZ = Integer.valueOf(maxAssetsCount.intValue());
            }
            AggregateStrategy aggregateStrategy4 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy4 != null && (maxVideoDuration = aggregateStrategy4.getMaxVideoDuration()) != null) {
                c676990QaE.LIZLLL = Integer.valueOf(maxVideoDuration.intValue());
            }
            AggregateStrategy aggregateStrategy5 = launchConfig.getAggregateStrategy();
            Integer awemeQueryType = null;
            if (aggregateStrategy5 != null) {
                tagWeightList = aggregateStrategy5.getTagWeightList();
            } else {
                tagWeightList = null;
            }
            c676990QaE.LJIIJ = tagWeightList;
            Pair[] pairArr = new Pair[2];
            C677020QaH[] c677020QaHArr = (C677020QaH[]) arrayList2.toArray(new C677020QaH[i]);
            C677020QaH[] conditions = (C677020QaH[]) Arrays.copyOf(c677020QaHArr, c677020QaHArr.length);
            Intrinsics.checkNotNullParameter(conditions, "conditions");
            ArrayList arrayList4 = new ArrayList();
            for (C677020QaH c677020QaH : conditions) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("(asset_shot_date >= DATE('");
                sb2.append(c677020QaH.LIZ);
                sb2.append("') AND asset_shot_date <= DATE('");
                sb2.append(c677020QaH.LIZIZ);
                sb2.append("'))");
                arrayList4.add(StringBuilderCache.release(sb2));
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList4, " or ", null, null, 0, null, null, 62, null);
            if (arrayList4.size() > 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('(');
                sb3.append(strJoinToString$default);
                sb3.append(')');
                strJoinToString$default = StringBuilderCache.release(sb3);
            }
            pairArr[0] = TuplesKt.to("${multiTimeCondition}", strJoinToString$default);
            pairArr[1] = TuplesKt.to("${albumKey}", c676990QaE.LJI);
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
            c676990QaE.LJIIIIZZ = mapMapOf;
            AggregateStrategy aggregateStrategy6 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy6 != null) {
                aggregateVideo = aggregateStrategy6.getAggregateVideo();
            } else {
                aggregateVideo = true;
            }
            c676990QaE.LIZJ = aggregateVideo;
            AggregateStrategy aggregateStrategy7 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy7 != null) {
                aggregateImage = aggregateStrategy7.getAggregateImage();
            }
            c676990QaE.LIZIZ = aggregateImage;
            AggregateStrategy aggregateStrategy8 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy8 != null) {
                maxScanPhotoCount = aggregateStrategy8.getMaxScanPhotoCount();
            } else {
                maxScanPhotoCount = null;
            }
            c676990QaE.LJ = maxScanPhotoCount;
            AggregateStrategy aggregateStrategy9 = launchConfig.getAggregateStrategy();
            if (aggregateStrategy9 != null && aggregateStrategy9.getAwemeQueryType() != null) {
                AggregateStrategy aggregateStrategy10 = launchConfig.getAggregateStrategy();
                if (aggregateStrategy10 != null) {
                    awemeQueryType = aggregateStrategy10.getAwemeQueryType();
                }
                c676990QaE.LJIIL = awemeQueryType;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("genDateRangesAggInfo pastType=");
            sb4.append(c676990QaE.LJIIL);
            sb4.append(", albumType=");
            sb4.append(c676990QaE.LJFF);
            sb4.append(", albumKey=");
            sb4.append(c676990QaE.LJI);
            sb4.append(", strategyRules=");
            sb4.append(c676990QaE.LJIIIIZZ);
            C1387700m6f.LIZ(StringBuilderCache.release(sb4));
            return c676990QaE;
        }
        return LIZIZ(0, C677030QaI.LIZJ());
    }

    public static final C676990QaE LIZIZ(int i, Triple<Integer, Integer, Integer> date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int iIntValue = date.getFirst().intValue();
        int iIntValue2 = date.getSecond().intValue();
        int iIntValue3 = date.getThird().intValue();
        C676990QaE c676990QaE = new C676990QaE();
        int i2 = 0;
        c676990QaE.LJIIL = 0;
        if (i != 0) {
            if (i != 1) {
                int i3 = 2;
                if (i == 2) {
                    AlbumType albumType = AlbumType.PastYearsMonth;
                    Intrinsics.checkNotNullParameter(albumType, "<set-?>");
                    c676990QaE.LJFF = albumType;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PASTYEARMONTH_");
                    sb.append(iIntValue);
                    sb.append('-');
                    sb.append(C677030QaI.LJFF(iIntValue2));
                    String strRelease = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                    c676990QaE.LJI = strRelease;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iIntValue);
                    sb2.append('-');
                    sb2.append(C677030QaI.LJFF(iIntValue2));
                    sb2.append("-01");
                    Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("${date}", StringBuilderCache.release(sb2)));
                    Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
                    c676990QaE.LJIIIIZZ = mapMapOf;
                    ArrayList<Pair<Long, Long>> arrayList = new ArrayList<>();
                    int i4 = 0;
                    do {
                        String str = LocalMemoryPreprocessUtil.LIZ;
                        Calendar calendar = Calendar.getInstance();
                        calendar.set((iIntValue - 1) - i4, iIntValue2 - 1, 1, i2, i2, i2);
                        calendar.set(14, i2);
                        long timeInMillis = calendar.getTimeInMillis();
                        calendar.add(i3, 1);
                        long j = 1000;
                        arrayList.add(new Pair<>(Long.valueOf(timeInMillis / j), Long.valueOf((calendar.getTimeInMillis() / j) + 1)));
                        i4++;
                        i3 = 2;
                        i2 = 0;
                    } while (i4 < 10);
                    c676990QaE.LIZ = arrayList;
                }
            } else {
                Triple<Integer, Integer, Integer> tripleLIZLLL = C677030QaI.LIZLLL(iIntValue, iIntValue2, iIntValue3);
                int iIntValue4 = tripleLIZLLL.getFirst().intValue();
                int iIntValue5 = tripleLIZLLL.getSecond().intValue();
                int iIntValue6 = tripleLIZLLL.getThird().intValue();
                AlbumType albumType2 = AlbumType.PastYearsWeek;
                Intrinsics.checkNotNullParameter(albumType2, "<set-?>");
                c676990QaE.LJFF = albumType2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(iIntValue4);
                sb3.append('-');
                sb3.append(C677030QaI.LJFF(iIntValue5));
                sb3.append('-');
                sb3.append(C677030QaI.LJFF(iIntValue6));
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PASTYEARWEEK_");
                sb4.append(strRelease2);
                String strRelease3 = StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullParameter(strRelease3, "<set-?>");
                c676990QaE.LJI = strRelease3;
                Map<String, String> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("${date}", strRelease2));
                Intrinsics.checkNotNullParameter(mapMapOf2, "<set-?>");
                c676990QaE.LJIIIIZZ = mapMapOf2;
                ArrayList<Pair<Long, Long>> arrayList2 = new ArrayList<>();
                int i5 = 0;
                do {
                    String str2 = LocalMemoryPreprocessUtil.LIZ;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.set((iIntValue - 1) - i5, iIntValue5 - 1, iIntValue6, 0, 0, 0);
                    calendar2.set(14, 0);
                    long timeInMillis2 = calendar2.getTimeInMillis();
                    calendar2.add(5, 8);
                    long j2 = 1000;
                    arrayList2.add(new Pair<>(Long.valueOf(timeInMillis2 / j2), Long.valueOf((calendar2.getTimeInMillis() / j2) + 1)));
                    i5++;
                } while (i5 < 10);
                c676990QaE.LIZ = arrayList2;
            }
        } else {
            AlbumType albumType3 = AlbumType.PastYearsToday;
            Intrinsics.checkNotNullParameter(albumType3, "<set-?>");
            c676990QaE.LJFF = albumType3;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(iIntValue);
            sb5.append('-');
            sb5.append(C677030QaI.LJFF(iIntValue2));
            sb5.append('-');
            sb5.append(C677030QaI.LJFF(iIntValue3));
            String strRelease4 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("PASTYEARTODAY_");
            sb6.append(strRelease4);
            String strRelease5 = StringBuilderCache.release(sb6);
            Intrinsics.checkNotNullParameter(strRelease5, "<set-?>");
            c676990QaE.LJI = strRelease5;
            Map<String, String> mapMapOf3 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("${date}", strRelease4));
            Intrinsics.checkNotNullParameter(mapMapOf3, "<set-?>");
            c676990QaE.LJIIIIZZ = mapMapOf3;
            ArrayList<Pair<Long, Long>> arrayList3 = new ArrayList<>();
            Calendar calendar3 = Calendar.getInstance();
            int i6 = 0;
            do {
                calendar3.set((iIntValue - 1) - i6, iIntValue2 - 1, iIntValue3, 0, 0, 0);
                calendar3.set(14, 0);
                long timeInMillis3 = calendar3.getTimeInMillis();
                String str3 = LocalMemoryPreprocessUtil.LIZ;
                long j3 = 1000;
                arrayList3.add(new Pair<>(Long.valueOf(timeInMillis3 / j3), Long.valueOf(((86400000 + timeInMillis3) / j3) + 1)));
                i6++;
            } while (i6 < 10);
            c676990QaE.LIZ = arrayList3;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("genFlashbackAggInfo awemeQueryType=");
        sb7.append(c676990QaE.LJIIL);
        sb7.append(", albumType=");
        sb7.append(c676990QaE.LJFF);
        sb7.append(", albumKey=");
        sb7.append(c676990QaE.LJI);
        sb7.append(", strategyRules=");
        sb7.append(c676990QaE.LJIIIIZZ);
        C1387700m6f.LIZ(StringBuilderCache.release(sb7));
        return c676990QaE;
    }
}
