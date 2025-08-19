package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;

/* renamed from: X.0xlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1835810xlQ {
    public static final /* synthetic */ int LJI = 0;
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public int LJFF;

    public final CheckMsgInfo LIZ() {
        return C1389100m8v.LIZ(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMError2(code=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(", check=");
        sb.append(this.LIZLLL);
        sb.append(", checkMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
