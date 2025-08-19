package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGM implements C0V3H {
    public final String LIZ;
    public final boolean LIZIZ;

    public C0VGM() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VGM) {
            return CheckNpe.checkEqual(((C0VGM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountSmsInputUIState:%s,%s", LIZ());
    }

    public /* synthetic */ C0VGM(int i) {
        this("", false);
    }

    public C0VGM(String smsCode, boolean z) {
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        this.LIZ = smsCode;
        this.LIZIZ = z;
    }
}
