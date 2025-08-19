package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315311FdG {
    public final String LIZ;
    public final C212597181o<Long> LIZIZ;
    public final C2317631Fh0<Boolean> LIZJ;
    public final C2317631Fh0<C2315301FdF> LIZLLL;
    public final C2317631Fh0<Long> LJ;
    public final C212597181o<Long> LJFF;
    public final /* synthetic */ C2315251FdA LJI;

    public final String LIZJ() {
        StringBuilder sb = new StringBuilder();
        Iterator<Long> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            sb.append(' ');
            sb.append(jLongValue);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    public final String LIZLLL() {
        StringBuilder sb = new StringBuilder();
        Iterator<Long> it = this.LJFF.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            sb.append(' ');
            sb.append(jLongValue);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    public final C2315371FdM LIZ(int i) {
        if (i == 0) {
            return new C2315371FdM(this.LJI.LIZ).LIZ(this.LIZ);
        }
        C2315371FdM c2315371FdM = new C2315371FdM(this.LJI.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('.');
        sb.append(i);
        return c2315371FdM.LIZ(StringBuilderCache.release(sb));
    }

    public final C2315371FdM LIZIZ(int i) {
        if (i == 0) {
            return new C2315371FdM(this.LJI.LIZ).LIZ(Intrinsics.stringPlus(this.LIZ, ".tmp"));
        }
        C2315371FdM c2315371FdM = new C2315371FdM(this.LJI.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('.');
        sb.append(i);
        sb.append(".tmp");
        return c2315371FdM.LIZ(StringBuilderCache.release(sb));
    }

    public C2315311FdG(C2315251FdA this$0, String key) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJI = this$0;
        this.LIZ = key;
        int i = 0;
        this.LIZIZ = new C212597181o<>(false);
        this.LIZJ = new C2317631Fh0<>(Boolean.FALSE);
        this.LIZLLL = new C2317631Fh0<>(null);
        this.LJ = new C2317631Fh0<>(0L);
        this.LJFF = new C212597181o<>(false);
        int i2 = this$0.LIZJ;
        while (i < i2) {
            i++;
            this.LIZIZ.add(0L);
            this.LJFF.add(0L);
        }
    }
}
