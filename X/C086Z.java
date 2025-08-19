package X;

import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086Z, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086Z {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public PreTTRequestManager.PrefetchResult LJIIIIZZ;
    public long LJIIIZ;
    public Boolean LJIIJ;

    public final String LIZ() {
        return (String) this.LJII.getValue();
    }

    public C086Z(boolean z, String url, String from, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = url;
        this.LIZIZ = from;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = System.currentTimeMillis();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 69));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 68));
    }
}
