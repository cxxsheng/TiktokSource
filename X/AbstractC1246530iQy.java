package X;

import android.util.SparseArray;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1246530iQy {
    public final SparseArray<ApiConfig> LIZ = new SparseArray<>();

    public abstract int[] LJ();

    public abstract void LJI(PrivacyEventLegacy privacyEventLegacy);

    public final ApiConfig LIZLLL(int i) {
        return this.LIZ.get(i);
    }

    public void LJFF(PrivacyEventLegacy privacyEventLegacy, Throwable th) {
        ApiConfig apiConfigLIZLLL = LIZLLL(privacyEventLegacy.K);
        String canonicalName = getClass().getCanonicalName();
        String str = privacyEventLegacy.L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(apiConfigLIZLLL.LIZLLL);
        sb.append(".kt");
        LIZJ(canonicalName, str, StringBuilderCache.release(sb), th);
        privacyEventLegacy.LJJIIZI(th);
        LJI(privacyEventLegacy);
    }

    public static void LIZJ(String str, String str2, String str3, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StackTraceElement stackTraceElement = new StackTraceElement(str, str2, str3, 0);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length + 1];
        stackTraceElementArr[0] = stackTraceElement;
        System.arraycopy(stackTrace, 0, stackTraceElementArr, 1, stackTrace.length);
        th.setStackTrace(stackTraceElementArr);
    }
}
