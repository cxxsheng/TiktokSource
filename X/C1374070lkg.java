package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.bean.CommerceSetting;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374070lkg {
    public Bitmap LIZ;
    public Bitmap LIZIZ;
    public Bitmap LIZJ;
    public Bitmap LIZLLL;
    public CommerceSetting LJ;
    public List<String> LJFF;

    public C1374070lkg() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1374070lkg)) {
            return false;
        }
        C1374070lkg c1374070lkg = (C1374070lkg) obj;
        return Intrinsics.areEqual(this.LIZ, c1374070lkg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1374070lkg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1374070lkg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1374070lkg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1374070lkg.LJ) && Intrinsics.areEqual(this.LJFF, c1374070lkg.LJFF);
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31;
        Bitmap bitmap4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bitmap4 == null ? 0 : bitmap4.hashCode())) * 31;
        CommerceSetting commerceSetting = this.LJ;
        int iHashCode5 = (iHashCode4 + (commerceSetting == null ? 0 : commerceSetting.hashCode())) * 31;
        List<String> list = this.LJFF;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmuPreloadData(bgBitmap=");
        sb.append(this.LIZ);
        sb.append(", commerceHeadBitmap=");
        sb.append(this.LIZIZ);
        sb.append(", commerceMiddleBitmap=");
        sb.append(this.LIZJ);
        sb.append(", commerceTailBitmap=");
        sb.append(this.LIZLLL);
        sb.append(", commerceSetting=");
        sb.append(this.LJ);
        sb.append(", decorationUrlList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1374070lkg(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
