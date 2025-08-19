package X;

import com.bytedance.ies.argus.repository.ArgusGeckoFetchType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524160pel extends C1524290pey {
    public final Map<String, C1524390pf8> LIZ;
    public final ArgusGeckoFetchType LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524160pel)) {
            return false;
        }
        C1524160pel c1524160pel = (C1524160pel) obj;
        return Intrinsics.areEqual(this.LIZ, c1524160pel.LIZ) && this.LIZIZ == c1524160pel.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1524160pel.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ArgusGeckoFetchType argusGeckoFetchType = this.LIZIZ;
        int iHashCode2 = (iHashCode + (argusGeckoFetchType == null ? 0 : argusGeckoFetchType.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerConfigModel(conf=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524160pel() {
        this(MapsKt__MapsKt.emptyMap(), null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1524160pel(Map<String, C1524390pf8> conf, ArgusGeckoFetchType argusGeckoFetchType, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(conf, "conf");
        this.LIZ = conf;
        this.LIZIZ = argusGeckoFetchType;
        this.LIZJ = str;
    }
}
