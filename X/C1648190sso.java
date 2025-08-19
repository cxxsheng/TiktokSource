package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648190sso {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(long j, String receiverID, String str) {
        Intrinsics.checkNotNullParameter(receiverID, "receiverID");
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(receiverID);
        return !Intrinsics.areEqual(((HashMap) C1649440sup.LIZIZ.getValue(null, C1649440sup.LIZ[0])).get(StringBuilderCache.release(sb)), str);
    }
}
