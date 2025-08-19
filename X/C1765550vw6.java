package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VELogProtocol;

/* renamed from: X.0vw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765550vw6 {
    public static VELogProtocol LIZ;

    public static void LIZ(int i, String str) {
        VELogProtocol vELogProtocol = LIZ;
        if (vELogProtocol != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[VESDK]");
            sb.append(str);
            vELogProtocol.logToLocal(i, StringBuilderCache.release(sb));
        }
    }
}
