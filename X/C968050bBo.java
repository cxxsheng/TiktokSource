package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968050bBo {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadAbility$Key:%s", this.LIZ);
    }

    public C968050bBo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968050bBo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C968050bBo) obj).LIZ}, new Object[]{this.LIZ});
    }
}
