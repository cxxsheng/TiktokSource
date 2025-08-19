package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376530loe {
    public final String LIZ;

    public C1376530loe() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskConfig$UploadConfig:%s", this.LIZ);
    }

    public /* synthetic */ C1376530loe(int i) {
        this("");
    }

    public C1376530loe(String uploadBiz) {
        Intrinsics.checkNotNullParameter(uploadBiz, "uploadBiz");
        this.LIZ = uploadBiz;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376530loe)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1376530loe) obj).LIZ}, new Object[]{this.LIZ});
    }
}
