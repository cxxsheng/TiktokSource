package com.bytedance.android.ec.hybrid.monitor;

import X.InterfaceC589760Mxv;
import android.app.Activity;
import android.content.Context;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridAppInfoService implements InterfaceC589760Mxv {
    public static final HybridAppInfoService INSTANCE = new HybridAppInfoService();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(97));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(0));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(94));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isDyLite$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isDyLite$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(1));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isDouyin$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isDouyin$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = Boolean.TRUE;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isSaas$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isSaas$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    });
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isTobSaas$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isTobSaas$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            HybridAppInfoService.INSTANCE.getClass();
            return Boolean.valueOf(Intrinsics.areEqual("1371", (Object) null));
        }
    });
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isToutiao$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isToutiao$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(HybridAppInfoService.INSTANCE.getAppId(), "13"));
        }
    });
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(96));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isFanQieChangTing$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isFanQieChangTing$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(HybridAppInfoService.INSTANCE.getAppId(), "3040"));
        }
    });
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isFanQieXiaoShuo$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isFanQieXiaoShuo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(HybridAppInfoService.INSTANCE.getAppId(), "1967"));
        }
    });
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(95));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy((HybridAppInfoService$_isXiGua$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService$_isXiGua$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(HybridAppInfoService.INSTANCE.getAppId(), "32"));
        }
    });

    @Override // X.InterfaceC589760Mxv
    public final Long LJ() {
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isPPE() {
        return false;
    }

    public static InterfaceC589760Mxv LJI() {
        return (InterfaceC589760Mxv) LIZ.getValue();
    }

    public static boolean LJIIIIZZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LJIIIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LJIIJ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LJIIJJI() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LJIIL() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean LIZ() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.LIZ();
        }
        return true;
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean LIZIZ() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.LIZIZ();
        }
        return true;
    }

    @Override // X.InterfaceC589760Mxv
    public final Activity LIZJ() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean LIZLLL() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null && interfaceC589760MxvLJI.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC589760Mxv
    public final Long LJFF() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.LJFF();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppId() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getAppId();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppName() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getAppVersionName();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppVersion() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getAppVersion();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppVersionName() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getAppVersionName();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final Context getApplicationContext() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getApplicationContext();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getChannel() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getChannel();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final Float getCurrentFontScale() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getCurrentFontScale();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getServerDeviceId() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getServerDeviceId();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final String getUpdateVersionCode() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null) {
            return interfaceC589760MxvLJI.getUpdateVersionCode();
        }
        return null;
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isDebug() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null && interfaceC589760MxvLJI.isDebug()) {
            return true;
        }
        return false;
    }

    public final boolean isFanqieCT() {
        return ((Boolean) LJIIJ.getValue()).booleanValue();
    }

    public final boolean isFanqieShortSeries() {
        return ((Boolean) LJIIL.getValue()).booleanValue();
    }

    public final boolean isFanqieXS() {
        return ((Boolean) LJIIJJI.getValue()).booleanValue();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isLocalTest() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null && interfaceC589760MxvLJI.isLocalTest()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isNightMode() {
        InterfaceC589760Mxv interfaceC589760MxvLJI = LJI();
        if (interfaceC589760MxvLJI != null && interfaceC589760MxvLJI.isNightMode()) {
            return true;
        }
        return false;
    }

    public final boolean isToutiao() {
        return ((Boolean) LJIIIIZZ.getValue()).booleanValue();
    }

    public final boolean isXiGua() {
        return ((Boolean) LJIILIIL.getValue()).booleanValue();
    }

    public static boolean LJII() {
        if (!LJIIIIZZ() && !LJIIIZ() && !LJIIJ()) {
            return false;
        }
        return true;
    }
}
