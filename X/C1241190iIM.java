package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0iIM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241190iIM extends C1241240iIR {
    public C1241250iIS LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public String LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;
    public final Integer LJIIJ;
    public final Map<String, Long> LJIIJJI;

    public final boolean LIZ() {
        if (this.LJIIIZ == null) {
            if (this.LJ && this.LJFF) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.C1241240iIR
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckResult(usedConfig=");
        sb.append(this.LIZLLL);
        sb.append(", isPublicJump=");
        sb.append(this.LJ);
        sb.append(", isValueSecurity=");
        sb.append(this.LJFF);
        sb.append(", interceptReason=");
        sb.append(this.LJI);
        sb.append(", matchKey=");
        sb.append(this.LJII);
        sb.append(", during=");
        sb.append(this.LJIIIIZZ);
        sb.append(", skippedReason=");
        sb.append(this.LJIIIZ);
        sb.append(", preloadType=");
        sb.append(this.LJIIJ);
        sb.append(", perfInfo=");
        sb.append(this.LJIIJJI);
        sb.append(", request=");
        sb.append(super.toString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1241190iIM(C1241240iIR c1241240iIR) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        super(c1241240iIR.LIZ, c1241240iIR.LIZIZ, c1241240iIR.LIZJ);
        this.LIZLLL = null;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = linkedHashMap;
    }
}
