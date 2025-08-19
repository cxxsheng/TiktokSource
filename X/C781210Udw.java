package X;

import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781210Udw {
    public final long LIZ;
    public final TemplateBundle LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781210Udw) {
            return CheckNpe.checkEqual(((C781210Udw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateBundleCacheResult:%s,%s", LIZ());
    }

    public C781210Udw(TemplateBundle templateBundle, long j) {
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        this.LIZ = j;
        this.LIZIZ = templateBundle;
    }
}
