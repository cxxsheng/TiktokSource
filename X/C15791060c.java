package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.060c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15791060c {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPublicScreenSettingDialogEvent:%s", this.LIZ);
    }

    public C15791060c(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15791060c)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C15791060c) obj).LIZ}, new Object[]{this.LIZ});
    }
}
