package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371130lfw implements InterfaceC1371260lg9 {
    public final String LIZ;
    public final C1371380lgL LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371130lfw) {
            return CheckNpe.checkEqual(((C1371130lfw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextFont:%s,%s", LIZ());
    }

    public C1371130lfw(String font, C1371380lgL fontData) {
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(fontData, "fontData");
        this.LIZ = font;
        this.LIZIZ = fontData;
    }
}
