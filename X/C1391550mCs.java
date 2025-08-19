package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391550mCs {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391550mCs) {
            return CheckNpe.checkEqual(((C1391550mCs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniBeautyUsedInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1391550mCs() {
        this(new ArrayList(), "", new ArrayList(), "", new ArrayList(), new ArrayList());
    }

    public C1391550mCs(List parentNameList, String appliedStyleId, List parentIdList, String appliedStyleName, List childNameList, List childIdList) {
        Intrinsics.checkNotNullParameter(parentNameList, "parentNameList");
        Intrinsics.checkNotNullParameter(parentIdList, "parentIdList");
        Intrinsics.checkNotNullParameter(childNameList, "childNameList");
        Intrinsics.checkNotNullParameter(childIdList, "childIdList");
        Intrinsics.checkNotNullParameter(appliedStyleId, "appliedStyleId");
        Intrinsics.checkNotNullParameter(appliedStyleName, "appliedStyleName");
        this.LIZ = parentNameList;
        this.LIZIZ = parentIdList;
        this.LIZJ = childNameList;
        this.LIZLLL = childIdList;
        this.LJ = appliedStyleId;
        this.LJFF = appliedStyleName;
    }
}
