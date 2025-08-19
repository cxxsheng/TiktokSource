package X;

import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import java.util.TreeSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Bw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1864507Bw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final RedDotDelegate LIZIZ(RedDot redDot) {
        Intrinsics.checkNotNullParameter(redDot, "redDot");
        return LIZJ(redDot, null);
    }

    @JvmStatic
    public static final RedDotDelegate LIZJ(RedDot redDot, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(redDot, "redDot");
        RedDotDelegate redDotDelegate = new RedDotDelegate(redDot);
        redDotDelegate.g = function0;
        return redDotDelegate;
    }

    public static void LIZ(RedDotDelegate redDotDelegate, RedDotDelegate childDot) {
        Intrinsics.checkNotNullParameter(redDotDelegate, "redDotDelegate");
        Intrinsics.checkNotNullParameter(childDot, "childDot");
        if (redDotDelegate.c == null) {
            redDotDelegate.c = new TreeSet<>();
        }
        TreeSet<RedDotDelegate> treeSet = redDotDelegate.c;
        if (treeSet != null) {
            treeSet.add(childDot);
        }
    }
}
