package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896650Yzk {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchSseNetworkManager$Companion$Config:%s", this.LIZ);
    }

    public C896650Yzk(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C896650Yzk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C896650Yzk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
