package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227861C1l {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final String LIZ() {
        if (this.LIZ.length() == 0) {
            return "queryDataType is empty!";
        }
        if (this.LIZIZ.length() == 0) {
            return "queryRankType is empty!";
        }
        if (this.LIZJ.length() == 0) {
            return "queryRelationType is empty!";
        }
        if (this.LIZLLL.length() == 0) {
            return "queryPageNum is empty!";
        }
        if (this.LJ.length() == 0) {
            return "queryPageSize is empty!";
        }
        if (this.LJFF.length() == 0) {
            return "queryTimeLimit is empty!";
        }
        return null;
    }

    public C2227861C1l(String queryDataType, String queryRankType, String queryRelationType, String queryPageNum, String queryPageSize, String str) {
        Intrinsics.checkNotNullParameter(queryDataType, "queryDataType");
        Intrinsics.checkNotNullParameter(queryRankType, "queryRankType");
        Intrinsics.checkNotNullParameter(queryRelationType, "queryRelationType");
        Intrinsics.checkNotNullParameter(queryPageNum, "queryPageNum");
        Intrinsics.checkNotNullParameter(queryPageSize, "queryPageSize");
        this.LIZ = queryDataType;
        this.LIZIZ = queryRankType;
        this.LIZJ = queryRelationType;
        this.LIZLLL = queryPageNum;
        this.LJ = queryPageSize;
        this.LJFF = "6000";
        this.LJI = str;
        this.LJII = "application/json; encoding=utf-8";
    }
}
