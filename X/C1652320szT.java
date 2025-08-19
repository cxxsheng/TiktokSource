package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652320szT {
    public final String LIZ;
    public final String LIZIZ;
    public final IImageModel LIZJ;

    public C1652320szT() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652320szT)) {
            return false;
        }
        C1652320szT c1652320szT = (C1652320szT) obj;
        return Intrinsics.areEqual(this.LIZ, c1652320szT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1652320szT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1652320szT.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IImageModel iImageModel = this.LIZJ;
        return iHashCode2 + (iImageModel != null ? iImageModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CounterH5Entrance(schema=");
        sb.append(this.LIZ);
        sb.append(", entranceText=");
        sb.append(this.LIZIZ);
        sb.append(", entranceIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public /* synthetic */ C1652320szT(int i) {
        this(null, "", null);
    }

    public C1652320szT(IImageModel iImageModel, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = iImageModel;
    }
}
