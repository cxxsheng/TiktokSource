package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352930Dlo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C352930Dlo)) {
            return false;
        }
        C352930Dlo c352930Dlo = (C352930Dlo) obj;
        return Intrinsics.areEqual(this.LIZ, c352930Dlo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c352930Dlo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c352930Dlo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c352930Dlo.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NextPageEventData(sessionId=");
        sb.append(this.LIZ);
        sb.append(", renderNodeKey=");
        sb.append(this.LIZIZ);
        sb.append(", triggerType=");
        sb.append(this.LIZJ);
        sb.append(", consumeData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C352930Dlo(String str, String str2, String triggerType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = triggerType;
        this.LIZLLL = map;
    }
}
