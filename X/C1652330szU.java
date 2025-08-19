package X;

import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652330szU {
    public final String LIZ;
    public final List<PluginInfo> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652330szU)) {
            return false;
        }
        C1652330szU c1652330szU = (C1652330szU) obj;
        return Intrinsics.areEqual(this.LIZ, c1652330szU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1652330szU.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PluginInfo> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DIYShowIconInfo(cardName=");
        sb.append(this.LIZ);
        sb.append(", plugins=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1652330szU() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1652330szU(String str, List<? extends PluginInfo> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
