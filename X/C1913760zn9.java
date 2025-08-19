package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913760zn9 implements InterfaceC1910660zi9 {
    public final Keva LIZ;

    public final boolean LIZ() {
        return this.LIZ.getBoolean("forbidden_3", false);
    }

    public final void LIZIZ() {
        this.LIZ.storeBoolean("forbidden_3", true);
    }

    public C1913760zn9(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
    }

    @Override // X.InterfaceC1910660zi9
    public final String getString(String str) {
        return this.LIZ.getString(str, "");
    }

    @Override // X.InterfaceC1910660zi9
    public final void storeString(String str, String str2) {
        this.LIZ.storeString(str, str2);
    }
}
