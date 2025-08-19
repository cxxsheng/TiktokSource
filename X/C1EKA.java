package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EKA, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EKA extends C1EKE {
    public List<C1EK5> LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EKA(int i, int i2, String path, long j, boolean z, List<C1EK5> list, C1EKI frameSize) {
        super(i, i2, path, j, z, frameSize);
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(frameSize, "frameSize");
        this.LJI = list;
    }
}
