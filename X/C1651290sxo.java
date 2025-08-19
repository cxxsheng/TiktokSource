package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651290sxo {
    public final IText LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1651290sxo)) {
            return false;
        }
        C1651290sxo c1651290sxo = (C1651290sxo) obj;
        return Intrinsics.areEqual(this.LIZ, c1651290sxo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1651290sxo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1651290sxo.LIZJ);
    }

    public final int hashCode() {
        IText iText = this.LIZ;
        int iHashCode = (iText == null ? 0 : iText.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RechargeButton(buttonText=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1651290sxo() {
        this(null, null, null);
    }

    public C1651290sxo(IText iText, String str, Map<String, String> map) {
        this.LIZ = iText;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
