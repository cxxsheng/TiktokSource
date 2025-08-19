package X;

import android.util.Log;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1EyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302861EyH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(thr)");
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(stackTraceString.length(), BtmSetting.LIZLLL.LIZIZ().LIZJ().LIZJ());
        if (iCoerceAtMost > 0) {
            String strSubstring = stackTraceString.substring(0, iCoerceAtMost);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
        return "";
    }
}
