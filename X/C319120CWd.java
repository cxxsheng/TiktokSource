package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.LinkedTreeMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319120CWd {
    public static final /* synthetic */ int LIZLLL = 0;
    public final LinkedTreeMap<String, Object> LIZ;
    public final String LIZIZ;
    public final LinkedTreeMap<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319120CWd)) {
            return false;
        }
        C319120CWd c319120CWd = (C319120CWd) obj;
        return Intrinsics.areEqual(this.LIZ, c319120CWd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319120CWd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319120CWd.LIZJ);
    }

    public final int hashCode() {
        LinkedTreeMap<String, Object> linkedTreeMap = this.LIZ;
        int iHashCode = (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LinkedTreeMap<String, Object> linkedTreeMap2 = this.LIZJ;
        return iHashCode2 + (linkedTreeMap2 != null ? linkedTreeMap2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpClickShopEntryParam(businessMeta=");
        sb.append(this.LIZ);
        sb.append(", pendantId=");
        sb.append(this.LIZIZ);
        sb.append(", trackMeta=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319120CWd() {
        this(null, null, null);
    }

    public C319120CWd(LinkedTreeMap<String, Object> linkedTreeMap, String str, LinkedTreeMap<String, Object> linkedTreeMap2) {
        this.LIZ = linkedTreeMap;
        this.LIZIZ = str;
        this.LIZJ = linkedTreeMap2;
    }
}
