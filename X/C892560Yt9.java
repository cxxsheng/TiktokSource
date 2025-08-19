package X;

import com.ss.ugc.android.cachalot.core.async.Mode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892560Yt9 {
    @JvmStatic
    public static Mode LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "main")) {
            return Mode.ON_MAIN_THREAD;
        }
        if (Intrinsics.areEqual(key, "async")) {
            return Mode.ON_ASYNC_THREAD;
        }
        return Mode.NO_PRELOAD;
    }
}
