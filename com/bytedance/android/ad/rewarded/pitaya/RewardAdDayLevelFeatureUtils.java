package com.bytedance.android.ad.rewarded.pitaya;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RewardAdDayLevelFeatureUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(11));
    public static final String LIZIZ;
    public static final String LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static final Lazy LJFF;

    static {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "SimpleDateFormat(\"yyyy-M…ale.CHINA).format(Date())");
        LIZIZ = str;
        String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L)));
        Intrinsics.checkNotNullExpressionValue(str2, "SimpleDateFormat(\"yyyy-M…meUnit.DAYS.toMillis(1)))");
        LIZJ = str2;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(12));
    }

    @JvmStatic
    public static final void LIZ(String featureName, String dayKey) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(dayKey, "dayKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dayKey);
        sb.append('_');
        sb.append(featureName);
        String strRelease = StringBuilderCache.release(sb);
        Lazy lazy = LIZ;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-keva>(...)");
        int i = ((Keva) value).getInt(strRelease, 0);
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "<get-keva>(...)");
        ((Keva) value2).storeInt(strRelease, i + 1);
    }

    @JvmStatic
    public static final int LIZIZ(String featureName, String dayKey) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(dayKey, "dayKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dayKey);
        sb.append('_');
        sb.append(featureName);
        String strRelease = StringBuilderCache.release(sb);
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-keva>(...)");
        return ((Keva) value).getInt(strRelease, 0);
    }
}
