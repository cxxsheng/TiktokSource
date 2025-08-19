package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361570Dzk {

    @SerializedName("popup_code")
    public String LIZ;

    @SerializedName("id")
    public String LIZIZ;

    @SerializedName("params")
    public Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361570Dzk)) {
            return false;
        }
        C361570Dzk c361570Dzk = (C361570Dzk) obj;
        return Intrinsics.areEqual(this.LIZ, c361570Dzk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c361570Dzk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c361570Dzk.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridPopupConfig(popupCode=");
        sb.append(this.LIZ);
        sb.append(", nodeKey=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361570Dzk() {
        this(null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r3 = this;
            java.lang.String r1 = r3.LIZIZ
            if (r1 == 0) goto L37
            int r0 = r1.length()
            if (r0 == 0) goto L37
            r0 = 0
        Lb:
            r2 = 0
            if (r0 == 0) goto L1e
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.LIZJ
            if (r1 == 0) goto L35
            java.lang.String r0 = "key"
            java.lang.Object r1 = r1.get(r0)
        L18:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L26
            java.lang.String r1 = (java.lang.String) r1
        L1e:
            if (r1 == 0) goto L26
            int r0 = r1.length()
            if (r0 != 0) goto L31
        L26:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            if (r0 == 0) goto L30
            java.lang.String r2 = r0.toString()
        L30:
            r1 = r2
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            return r1
        L35:
            r1 = r2
            goto L18
        L37:
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C361570Dzk.LIZIZ():java.lang.String");
    }

    public final <ParamType> ParamType LIZ(String str, ParamType paramtype) {
        ParamType paramtype2;
        Map<String, Object> map = this.LIZJ;
        if (map != null && (paramtype2 = (ParamType) map.get(str)) != null) {
            return paramtype2;
        }
        return paramtype;
    }

    public C361570Dzk(String str, String str2, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
