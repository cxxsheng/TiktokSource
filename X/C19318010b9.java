package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10b9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19318010b9 {
    public final C1919840zwx LIZ;
    public final C19317910b8 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19318010b9) {
            return CheckNpe.checkEqual(((C19318010b9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContactCellRightBtnUIParam:%s,%s", LIZ());
    }

    public C19318010b9(C1919840zwx followBtnUIParam, C19317910b8 mateBtnUIParam) {
        Intrinsics.checkNotNullParameter(followBtnUIParam, "followBtnUIParam");
        Intrinsics.checkNotNullParameter(mateBtnUIParam, "mateBtnUIParam");
        this.LIZ = followBtnUIParam;
        this.LIZIZ = mateBtnUIParam;
    }
}
