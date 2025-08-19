package com.bytedance.android.live.impl.utils;

import X.C08EE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TimeUtils {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(371));

    public static String LIZIZ(long j) {
        try {
            String str = LIZ.format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.TimeUtils", "getDate", "java/lang/Exception", ProfileManager.VERSION);
            boolean z = C08EE.LIZ;
            C08EE.LIZIZ("LFM-FeatureManager", new ALambdaS853S0100000_22(e, 281));
            return "";
        }
    }

    public static long LIZJ(String day) throws ParseException {
        Intrinsics.checkNotNullParameter(day, "day");
        try {
            Date date = LIZ.parse(day);
            Lazy lazy = LIZIZ;
            ((Calendar) lazy.getValue()).setTime(date);
            return ((Calendar) lazy.getValue()).getTimeInMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.TimeUtils", "getMsFromDay", "java/lang/Exception", ProfileManager.VERSION);
            boolean z = C08EE.LIZ;
            C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(372));
            return System.currentTimeMillis();
        }
    }

    public static long LIZ(long j, long j2) {
        return (j2 - j) / 86400000;
    }
}
