package X;

import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701020RUz {
    public final CKBeautyUIChangeType LIZ;

    public C701020RUz() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautyUIChangeEvent:%s", this.LIZ);
    }

    public /* synthetic */ C701020RUz(int i) {
        this(CKBeautyUIChangeType.NONE);
    }

    public C701020RUz(CKBeautyUIChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = changeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C701020RUz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C701020RUz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
