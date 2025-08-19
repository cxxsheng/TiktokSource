package X;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Request;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336001GPj {
    public final Lazy LIZ;
    public volatile int LIZIZ;
    public volatile long LIZJ;
    public volatile long LIZLLL;
    public C20292914Ls LJ;
    public C2335971GPg LJFF;
    public String LJI;
    public final Call<?> LJII;
    public final C2336011GPk LJIIIIZZ;

    public final String LIZ() {
        return (String) this.LIZ.getValue();
    }

    public final String LIZIZ() {
        Request request = this.LJII.request();
        if (request != null) {
            return request.getPath();
        }
        return null;
    }

    public C2336001GPj(Call httpCall, C2336011GPk c2336011GPk) {
        Intrinsics.checkNotNullParameter(httpCall, "httpCall");
        this.LJII = httpCall;
        this.LJIIIIZZ = c2336011GPk;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 375));
        this.LJ = new C20292914Ls();
        this.LJFF = new C2335971GPg();
        this.LJI = "";
    }
}
