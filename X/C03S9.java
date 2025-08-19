package X;

import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03S9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03S9 {
    public static final String LIZ(MutableRequest path) {
        Intrinsics.checkNotNullParameter(path, "$this$path");
        return path.LIZIZ.LJFF.LIZ();
    }

    public static final boolean LIZIZ(MutableRequest isGet) {
        Intrinsics.checkNotNullParameter(isGet, "$this$isGet");
        return Intrinsics.areEqual("GET", isGet.LIZLLL.LIZ);
    }

    public static final boolean LIZJ(MutableRequest isPost) {
        Intrinsics.checkNotNullParameter(isPost, "$this$isPost");
        return Intrinsics.areEqual("POST", isPost.LIZLLL.LIZ);
    }
}
