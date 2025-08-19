package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19669711qm implements InterfaceC673990QPa {
    public final boolean LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19669711qm)) {
            return false;
        }
        C19669711qm c19669711qm = (C19669711qm) obj;
        return this.LIZ == c19669711qm.LIZ && Intrinsics.areEqual(this.LIZIZ, c19669711qm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19669711qm.LIZJ) && this.LIZLLL == c19669711qm.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return ((iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomContainerProps(enableShow=");
        sb.append(this.LIZ);
        sb.append(", barClazz=");
        sb.append(this.LIZIZ);
        sb.append(", barData=");
        sb.append(this.LIZJ);
        sb.append(", display=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19669711qm(String str, JSONObject jSONObject, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
        this.LIZLLL = z2;
    }
}
