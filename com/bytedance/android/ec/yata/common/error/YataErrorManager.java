package com.bytedance.android.ec.yata.common.error;

import X.C1829660xbV;
import X.C363660E7l;
import X.InterfaceC363740E7t;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.utils.YataThreadExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class YataErrorManager {
    public static final /* synthetic */ KProperty[] LJ;
    public static final List<Map<String, Object>> LJFF;
    public static final C1829660xbV LJI;
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 77));
    public final String LIZJ;
    public final InterfaceC363740E7t LIZLLL;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0xbV] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataErrorManager.class), "baseParams", "getBaseParams()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
        LJI = new Object() { // from class: X.0xbV
        };
        LJFF = new ArrayList();
    }

    public final void LIZIZ(C363660E7l c363660E7l) {
        try {
            YataThreadExtKt.LIZIZ(new ALambdaS532S0200000_7(this, c363660E7l, 14));
            this.LIZLLL.LIZ(c363660E7l);
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c363660E7l, 80);
            yaTaLog.getClass();
            YaTaLog.LIZJ("YataErrorManager", aLambdaS838S0100000_7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.er.YataErrorManager", "her", "java/lang/Exception", ProfileManager.VERSION);
            YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
            AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(66);
            yaTaLog2.getClass();
            YaTaLog.LIZLLL("YataErrorManager", aFLambdaS304S0000000_8, e);
        }
    }

    public YataErrorManager(String str, InterfaceC363740E7t interfaceC363740E7t) {
        this.LIZJ = str;
        this.LIZLLL = interfaceC363740E7t;
    }

    public final void LIZ(String str, String str2) {
        try {
            Lazy lazy = this.LIZIZ;
            KProperty[] kPropertyArr = LJ;
            ((Map) lazy.getValue()).put(str, str2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.er.YataErrorManager", "addValueToBaseParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
