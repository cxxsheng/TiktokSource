package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325821FuD {
    public final String LIZ;
    public Object LIZIZ;
    public Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2325821FuD)) {
            return false;
        }
        C2325821FuD c2325821FuD = (C2325821FuD) obj;
        return Intrinsics.areEqual(this.LIZ, c2325821FuD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2325821FuD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2325821FuD.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Object obj = this.LIZJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardMonitorData(monitorKey=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(", uiData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2325821FuD(String monitorKey, Object cardData) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.LIZ = monitorKey;
        this.LIZIZ = cardData;
        this.LIZJ = null;
    }
}
