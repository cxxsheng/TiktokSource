package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Arj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280160Arj implements InterfaceC282230Av4 {
    public static boolean b;
    public static final C280160Arj a = new C280160Arj();
    public static int c = 3;

    @Override // X.InterfaceC282230Av4
    public final boolean onLevelChange(int i) {
        if (i < 0) {
            b = true;
            return true;
        }
        b = false;
        return true;
    }

    public static int LIZ(int i) {
        if (b) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("judgeScheduleTraceTime:");
            sb.append(c);
            ALogger.d("LiveTraceScheduleAtomicAbility", StringBuilderCache.release(sb));
            return c;
        }
        return i;
    }

    @Override // X.InterfaceC282200Av1
    public final void onPropertyChange(Map<String, ? extends Object> property) {
        Object objCreateFailure;
        int iIntValue;
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(property, "property");
        try {
            Object obj = property.get("trace_atomic_ability_cache_time");
            if (obj == null || !(obj instanceof String)) {
                obj = null;
            }
            if (!(obj instanceof String) || (str = (String) obj) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
                iIntValue = 3;
            } else {
                iIntValue = intOrNull.intValue();
            }
            c = iIntValue;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.tra2.abi.LiveTraceScheduleAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("LiveTraceScheduleAtomicAbility", O.C("setProperty error ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }
}
