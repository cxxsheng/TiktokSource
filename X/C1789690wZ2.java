package X;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789690wZ2 {
    public static long LIZ = 1690515987;

    public static boolean LIZIZ() {
        return Intrinsics.areEqual("robolectric", Build.DEVICE);
    }

    public static Long LIZ() {
        if (LIZIZ()) {
            Long lValueOf = Long.valueOf(LIZ);
            lValueOf.longValue();
            LIZ += 2;
            return lValueOf;
        }
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            serverTime = System.currentTimeMillis() / 1000;
        }
        return Long.valueOf(serverTime);
    }

    public static void LIZJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[pz_db_test] ");
            sb.append(message);
            System.out.println((Object) StringBuilderCache.release(sb));
        }
    }
}
