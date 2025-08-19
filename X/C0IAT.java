package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IAT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final Map<String, String> LJII = new HashMap();

    public final Map<String, String> LIZ() {
        ((HashMap) this.LJII).put("dtrait_pk1", this.LIZ);
        ((HashMap) this.LJII).put("dtrait_pk2", this.LIZIZ);
        ((HashMap) this.LJII).put("dtrait_pk1_version", this.LJ);
        ((HashMap) this.LJII).put("dtrait_pk2_version", this.LJFF);
        ((HashMap) this.LJII).put("dtrait_version", String.valueOf(this.LIZLLL));
        ((HashMap) this.LJII).put("dtrait_token", this.LIZJ);
        return this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DTraitInfo{dtraitHK='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", dtraitLK='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", dtraitToken='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", dtraitVersion='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", dtraitPK1Version='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", dtraitPK2Version='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", bindDTrait=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0IAT(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LIZJ = str5;
        this.LIZLLL = str6;
        this.LJI = z;
        Logger.debug();
    }
}
