package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315471FdW {
    public static final C2316701FfV<String, InterfaceC2315181Fd3> LIZ = new C2316701FfV<>(true);

    public static InterfaceC2315181Fd3 LIZ(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        if (C1020003s3.LIZIZ(dirPath)) {
            return null;
        }
        C2316701FfV<String, InterfaceC2315181Fd3> c2316701FfV = LIZ;
        if (!c2316701FfV.containsKey(dirPath)) {
            return null;
        }
        return c2316701FfV.get(dirPath);
    }
}
