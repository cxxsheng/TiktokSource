package X;

import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554530qRk {
    public String LIZ;
    public final Object LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public KitType LJ;

    public C1554530qRk() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554530qRk)) {
            return false;
        }
        C1554530qRk c1554530qRk = (C1554530qRk) obj;
        return Intrinsics.areEqual(this.LIZ, c1554530qRk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554530qRk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554530qRk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1554530qRk.LIZLLL) && this.LJ == c1554530qRk.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        KitType kitType = this.LJ;
        return iHashCode3 + (kitType != null ? kitType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppData(url=");
        sb.append(this.LIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZIZ);
        sb.append(", openFrom=");
        sb.append(this.LIZJ);
        sb.append(", bdpSourcePageUrl=");
        sb.append(this.LIZLLL);
        sb.append(", bdpKitType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1554530qRk(int i) {
        this.LIZ = "";
        this.LIZIZ = null;
        this.LIZJ = "";
        this.LIZLLL = null;
        this.LJ = null;
    }
}
