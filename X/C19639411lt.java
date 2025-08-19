package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19639411lt implements DetailPageViewItemProps {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19639411lt) {
            return CheckNpe.checkEqual(((C19639411lt) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 40;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleBetaApplyDownloadButtonProps:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19639411lt(boolean z, String ID, String openScheme, String planId, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(openScheme, "openScheme");
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.LIZ = ID;
        this.LIZIZ = z;
        this.LIZJ = openScheme;
        this.LIZLLL = planId;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
