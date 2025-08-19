package X;

import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878960yt1 {
    public String LIZ;
    public final EventType LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1878960yt1)) {
            return false;
        }
        C1878960yt1 c1878960yt1 = (C1878960yt1) obj;
        return Intrinsics.areEqual(this.LIZ, c1878960yt1.LIZ) && this.LIZIZ == c1878960yt1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1878960yt1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1878960yt1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1878960yt1.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionRecordEvent(name=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", module=");
        sb.append(this.LIZJ);
        sb.append(", action=");
        sb.append(this.LIZLLL);
        sb.append(", actionUUID=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1878960yt1(String name, EventType type, String module, String action, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = name;
        this.LIZIZ = type;
        this.LIZJ = module;
        this.LIZLLL = action;
        this.LJ = str;
        this.LJFF = new LinkedHashMap();
    }
}
