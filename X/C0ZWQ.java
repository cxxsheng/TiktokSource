package X;

import com.bytedance.android.livesdkapi.model.P2PSuggestInfo;
import com.bytedance.android.livesdkapi.model.VolumeBalanceParams;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZWQ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWQ {
    public String LIZ;
    public VolumeBalanceParams LIZLLL;
    public C906070ZZq LJ;
    public C905990ZZi LJFF;
    public P2PSuggestInfo LJI;
    public C904920ZVf LJII;
    public C0ZWF LJIIIIZZ;
    public C905330ZWu LJIIJJI;
    public C906120ZZv LJIIL;
    public int LIZIZ = -1;
    public String LIZJ = "";
    public int LJIIIZ = -1;
    public int LJIIJ = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptResult(qosConstraintOpt=");
        sb.append(this.LIZIZ);
        sb.append(", resolution='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }
}
