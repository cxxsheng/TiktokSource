package X;

import com.coremedia.iso.boxes.FreeSpaceBox;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18VI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18VI {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C18VI(String endType) {
        Intrinsics.checkNotNullParameter(endType, "endType");
        this.LIZ = Intrinsics.areEqual(endType, FreeSpaceBox.TYPE);
        this.LIZIZ = Intrinsics.areEqual(endType, "click");
    }
}
