package com.bytedance.android.ad.poketto.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes.dex */
public final class LogExtra {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final LogExtra LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LogExtra.class), "ritPattern", "getRitPattern()Ljava/util/regex/Pattern;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LogExtra.class), "reqIdPattern", "getReqIdPattern()Ljava/util/regex/Pattern;");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new LogExtra();
        LIZIZ = LazyKt__LazyJVMKt.lazy((LogExtra$ritPattern$2) new Function0<Pattern>() { // from class: com.bytedance.android.ad.poketto.util.LogExtra$ritPattern$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pattern invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\\"rit\\\" *: *(\\d+)");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.poketto.uti.LogExtra$ritPattern$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                return (Pattern) objCreateFailure;
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy((LogExtra$reqIdPattern$2) new Function0<Pattern>() { // from class: com.bytedance.android.ad.poketto.util.LogExtra$reqIdPattern$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pattern invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\\"req_id\\\" *: *\\\"([0-9A-Z]+)");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.poketto.uti.LogExtra$reqIdPattern$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                return (Pattern) objCreateFailure;
            }
        });
    }

    public static String LIZ(String str) {
        String strGroup;
        Lazy lazy = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        if (lazy.getValue() != null && str != null && str.length() != 0) {
            Pattern pattern = (Pattern) lazy.getValue();
            if (pattern == null) {
                Intrinsics.throwNpe();
            }
            Matcher matcher = pattern.matcher(str);
            if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                return strGroup;
            }
        }
        return "";
    }

    public static int LIZIZ(String str) {
        String strGroup;
        Integer intOrNull;
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        if (lazy.getValue() == null || str == null || str.length() == 0) {
            return -1;
        }
        Pattern pattern = (Pattern) lazy.getValue();
        if (pattern == null) {
            Intrinsics.throwNpe();
        }
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find() || (strGroup = matcher.group(1)) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strGroup)) == null) {
            return -1;
        }
        return intOrNull.intValue();
    }
}
