package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21232417wF {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final IImageModel LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21232417wF)) {
            return false;
        }
        C21232417wF c21232417wF = (C21232417wF) obj;
        return this.LIZ == c21232417wF.LIZ && this.LIZIZ == c21232417wF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21232417wF.LIZJ) && this.LIZLLL == c21232417wF.LIZLLL && Intrinsics.areEqual(this.LJ, c21232417wF.LJ) && this.LJFF == c21232417wF.LJFF;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int iHashCode = (((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        IImageModel iImageModel = this.LJ;
        return ((iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftStruct(id=");
        sb.append(this.LIZ);
        sb.append(", primaryEffectId=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", diamondCount=");
        sb.append(this.LIZLLL);
        sb.append(", image=");
        sb.append(this.LJ);
        sb.append(", selected=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21232417wF(long j, long j2, String name, int i, IImageModel iImageModel) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = name;
        this.LIZLLL = i;
        this.LJ = iImageModel;
        this.LJFF = false;
    }
}
