package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.136T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C136T extends AbstractC199988136p<C136W, C136S> {
    public C199976136d LIZJ;
    public C136U LIZLLL;

    @Override // X.AbstractC199988136p
    public final String LIZ() {
        return "PowerSampler";
    }

    public final C136O LIZIZ(long j) {
        C199976136d c199976136d = this.LIZJ;
        if (c199976136d == null) {
            return null;
        }
        C136S c136s = new C136S(c199976136d);
        c136s.LIZ = j;
        c136s.LIZLLL = SystemClock.uptimeMillis();
        c136s.LIZJ = c199976136d.getResult();
        c136s.LJ = SystemClock.uptimeMillis();
        return c136s;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.136U] */
    public C136T(Context context, C136W c136w) {
        C136W c136w2;
        if (c136w == null) {
            c136w2 = C136W.LIZIZ;
        } else {
            c136w2 = c136w;
        }
        super(context, c136w2);
        this.LIZJ = null;
        this.LIZLLL = new InterfaceC199983136k() { // from class: X.136U
            @Override // X.InterfaceC199983136k
            public final C199975136c getConfig() {
                return ((C136W) this.LIZ.LIZIZ).LIZ;
            }

            @Override // X.InterfaceC199983136k
            public final void LIZ(C199979136g c199979136g) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("power stat on collection:");
                sb.append(c199979136g);
                StringBuilderCache.release(sb);
            }
        };
        this.LIZJ = C199978136f.LIZJ(this.LIZ).LIZ(this.LIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init power stat=");
        sb.append(this.LIZJ);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PowerSampler new instance, config:");
        sb2.append(c136w.toString());
        StringBuilderCache.release(sb2);
    }
}
