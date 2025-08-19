package X;

import com.bytedance.ies.ugc.aweme.dito.plugin.DitoComponentStage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0ziK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910770ziK {
    public Map<String, ? extends Object> LIZ;
    public String LIZIZ;
    public DitoComponentStage LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoCustomComponentStats(customParams=");
        sb.append(this.LIZ);
        sb.append(", customErrorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", customErrorStage=");
        sb.append(this.LIZJ);
        sb.append(", customErrorType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
