package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810940Vkn {
    public final String LIZ;

    public C810940Vkn() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XgAuthServiceConfig:%s", this.LIZ);
    }

    public /* synthetic */ C810940Vkn(int i) {
        this("");
    }

    public C810940Vkn(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C810940Vkn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C810940Vkn) obj).LIZ}, new Object[]{this.LIZ});
    }
}
