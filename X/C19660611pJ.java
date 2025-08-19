package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19660611pJ implements InterfaceC673990QPa {
    public final boolean LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C19660611pJ() {
        this(7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19660611pJ)) {
            return false;
        }
        C19660611pJ c19660611pJ = (C19660611pJ) obj;
        return this.LIZ == c19660611pJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c19660611pJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19660611pJ.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceBottomBarProps(show=");
        sb.append(this.LIZ);
        sb.append(", barClazz=");
        sb.append(this.LIZIZ);
        sb.append(", barData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19660611pJ(int i) {
        this(null, null, false);
    }

    public C19660611pJ(String str, JSONObject jSONObject, boolean z) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
    }
}
