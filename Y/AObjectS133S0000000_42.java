package Y;

import X.C21223317um;
import X.InterfaceC1641620siD;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AObjectS133S0000000_42 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public AObjectS133S0000000_42(int i) {
        this.$t = i;
    }

    public static final Object invoke$6(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        C21223317um.LIZJ(4, "ttlive_anchor_link_match", ((Throwable) obj).toString(), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS133S0000000_42 aObjectS133S0000000_42, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ops");
        sb.append(it);
        C21223317um.LIZJ(4, "RevenueDynamicLayoutClient", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_center/entrance接口请求失败: ");
        sb.append(obj);
        ALogger.e("ExchangeCountDownService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load success with ");
        sb.append(obj);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop video talk rtc failed ");
        sb.append(iIntValue);
        C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop radio rtc failed ");
        sb.append(iIntValue);
        C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化错误, ");
        sb.append(((Throwable) obj).getMessage());
        C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema's");
        sb.append((String) obj);
        sb.append(" is invalid");
        ALogger.e("RoomActionHandler", StringBuilderCache.release(sb));
        return null;
    }

    public static final Object invoke$7(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS133S0000000_42(8));
        componentLifecycle.LIZJ(new AObjectS290S0000000_42(0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl load success with ");
        sb.append(obj);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS133S0000000_42(10));
        componentLifecycle.LIZJ(new AObjectS290S0000000_42(1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse rtc sei error");
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        C21223317um.LIZJ(4, "PkAdvanceManager", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS45S0000000_42(0));
        callScope.on(2, new AObjectS45S0000000_42(1));
        return callScope.onDefault(new AObjectS32S0000000_24(1));
    }

    public static final Object invoke$5(AObjectS133S0000000_42 aObjectS133S0000000_42, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(6, new AObjectS45S0000000_42(2));
        callScope.on(4, new AObjectS45S0000000_42(3));
        callScope.on(5, new AObjectS45S0000000_42(4));
        return callScope.onDefault(new AObjectS45S0000000_42(5));
    }
}
