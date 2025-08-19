package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19669511qk implements InterfaceC19626311jm {
    public final boolean LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final boolean LIZLLL;
    public final Integer LJ;
    public final Map<String, Boolean> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19669511qk)) {
            return false;
        }
        C19669511qk c19669511qk = (C19669511qk) obj;
        return this.LIZ == c19669511qk.LIZ && Intrinsics.areEqual(this.LIZIZ, c19669511qk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19669511qk.LIZJ) && this.LIZLLL == c19669511qk.LIZLLL && Intrinsics.areEqual(this.LJ, c19669511qk.LJ) && Intrinsics.areEqual(this.LJFF, c19669511qk.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode2 = (((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarState(enableShow=");
        sb.append(this.LIZ);
        sb.append(", barClazz=");
        sb.append(this.LIZIZ);
        sb.append(", barData=");
        sb.append(this.LIZJ);
        sb.append(", display=");
        sb.append(this.LIZLLL);
        sb.append(", containerHeight=");
        sb.append(this.LJ);
        sb.append(", bottomDisplayMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19669511qk() {
        this(false, null, null, false, null, new LinkedHashMap());
    }

    public final void LIZLLL(C19655411oT widget, boolean z) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJFF.put("fast_evaluate", Boolean.valueOf(z));
        widget.obtainStore().Yk1(C19669911qo.LIZIZ, new C19670111qq(z));
    }

    public C19669511qk(boolean z, String str, JSONObject jSONObject, boolean z2, Integer num, Map<String, Boolean> bottomDisplayMap) {
        Intrinsics.checkNotNullParameter(bottomDisplayMap, "bottomDisplayMap");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
        this.LIZLLL = z2;
        this.LJ = num;
        this.LJFF = bottomDisplayMap;
    }

    public static C19669511qk LIZJ(C19669511qk c19669511qk, boolean z, String str, JSONObject jSONObject, boolean z2, Integer num, int i) {
        Map<String, Boolean> bottomDisplayMap;
        Integer num2 = num;
        boolean z3 = z2;
        JSONObject jSONObject2 = jSONObject;
        String str2 = str;
        boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = c19669511qk.LIZ;
        }
        if ((i & 2) != 0) {
            str2 = c19669511qk.LIZIZ;
        }
        if ((i & 4) != 0) {
            jSONObject2 = c19669511qk.LIZJ;
        }
        if ((i & 8) != 0) {
            z3 = c19669511qk.LIZLLL;
        }
        if ((i & 16) != 0) {
            num2 = c19669511qk.LJ;
        }
        if ((i & 32) != 0) {
            bottomDisplayMap = c19669511qk.LJFF;
        } else {
            bottomDisplayMap = null;
        }
        c19669511qk.getClass();
        Intrinsics.checkNotNullParameter(bottomDisplayMap, "bottomDisplayMap");
        return new C19669511qk(z4, str2, jSONObject2, z3, num2, bottomDisplayMap);
    }
}
