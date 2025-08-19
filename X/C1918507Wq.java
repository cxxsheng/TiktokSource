package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1918507Wq {
    public final String LIZ;
    public final int LIZIZ;
    public final ImageModel LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1918507Wq() {
        String str = null;
        this(str, 0, str, str, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918507Wq)) {
            return false;
        }
        C1918507Wq c1918507Wq = (C1918507Wq) obj;
        return Intrinsics.areEqual(this.LIZ, c1918507Wq.LIZ) && this.LIZIZ == c1918507Wq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1918507Wq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918507Wq.LIZLLL) && this.LJ == c1918507Wq.LJ && Intrinsics.areEqual(this.LJFF, c1918507Wq.LJFF) && Intrinsics.areEqual(this.LJI, c1918507Wq.LJI) && Intrinsics.areEqual(this.LJII, c1918507Wq.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        ImageModel imageModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("description: ");
        sb.append(this.LIZLLL);
        sb.append(" clickSchema: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1918507Wq(String str, int i, String str2, String str3, int i2) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 8 : i, null, (i2 & 8) != 0 ? "" : str2, 0, (i2 & 32) != 0 ? "" : str3, (i2 & 64) == 0 ? null : "", null);
    }

    public C1918507Wq(String suggestId, int i, ImageModel imageModel, String str, int i2, String str2, String str3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(suggestId, "suggestId");
        this.LIZ = suggestId;
        this.LIZIZ = i;
        this.LIZJ = imageModel;
        this.LIZLLL = str;
        this.LJ = i2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = map;
    }
}
