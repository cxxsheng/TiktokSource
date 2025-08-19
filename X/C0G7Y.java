package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7Y, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G7Y {
    public final List<Effect> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Map<String, String> LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G7Y)) {
            return false;
        }
        C0G7Y c0g7y = (C0G7Y) obj;
        return Intrinsics.areEqual(this.LIZ, c0g7y.LIZ) && this.LIZIZ == c0g7y.LIZIZ && this.LIZJ == c0g7y.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0g7y.LIZLLL) && this.LJ == c0g7y.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Map<String, String> map = this.LIZLLL;
        return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinStickerRequest(effects=");
        sb.append(this.LIZ);
        sb.append(", pinIndex=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", extraParam=");
        sb.append(this.LIZLLL);
        sb.append(", defaultPinIndex=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0G7Y(List list, int i, int i2, int i3) {
        this(list, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0G7Y(List<? extends Effect> effects, int i, int i2, Map<String, String> map, boolean z) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.LIZ = effects;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = map;
        this.LJ = z;
    }
}
