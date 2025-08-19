package X;

import android.os.SystemClock;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.scene.PageDataManager;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244690iO0 {
    public final Lazy LIZ;
    public final C1244700iO1 LIZIZ;
    public final Throwable LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final Cert LJIIJ;
    public final int LJIIJJI;
    public final List<C1242880iL5> LJIIL;
    public final boolean LJIILIIL;
    public final long LJIILJJIL;
    public final long LJIILL;
    public C1244760iO7 LJIILLIIL;

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    public C1244690iO0(String str, Cert cert, int i, int i2) {
        long jCurrentTimeMillis;
        String name;
        String strLIZ;
        String str2;
        String string;
        long jCurrentTimeMillis2;
        List<C1242880iL5> listLIZ;
        ?? r10;
        long jLIZ;
        long jElapsedRealtime;
        int i3 = i;
        String str3 = str;
        if ((i2 & 1) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((i2 & 2) != 0) {
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            name = threadCurrentThread.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
        } else {
            name = null;
        }
        if ((i2 & 4) != 0) {
            boolean z = TMEnv.LIZ;
            strLIZ = C1246500iQv.LIZ();
        } else {
            strLIZ = null;
        }
        if ((i2 & 8) != 0) {
            str2 = "android/content/ClipboardManager";
        } else {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        } else {
            string = null;
        }
        if ((i2 & 32) != 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis2 = 0;
        }
        str3 = (i2 & 64) != 0 ? "" : str3;
        i3 = (i2 & 256) != 0 ? 0 : i3;
        if ((i2 & 512) != 0) {
            PageDataManager.LJ.getClass();
            listLIZ = C1242890iL6.LIZ().LIZ();
        } else {
            listLIZ = null;
        }
        if ((i2 & 1024) != 0) {
            r10 = 1;
        } else {
            r10 = 0;
        }
        if ((i2 & 2048) != 0) {
            boolean z2 = ScenesDetector.LIZ;
            jLIZ = ScenesDetector.LIZ();
        } else {
            jLIZ = 0;
        }
        if ((i2 & 4096) != 0) {
            boolean z3 = ScenesDetector.LIZ;
            jElapsedRealtime = SystemClock.elapsedRealtime() - ScenesDetector.LJIIJJI;
        } else {
            jElapsedRealtime = 0;
        }
        this.LIZLLL = jCurrentTimeMillis;
        this.LJ = name;
        this.LJFF = strLIZ;
        this.LJI = str2;
        this.LJII = string;
        this.LJIIIIZZ = jCurrentTimeMillis2;
        this.LJIIIZ = str3;
        this.LJIIJ = cert;
        this.LJIIJJI = i3;
        this.LJIIL = listLIZ;
        this.LJIILIIL = r10;
        this.LJIILJJIL = jLIZ;
        this.LJIILL = jElapsedRealtime;
        this.LJIILLIIL = null;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 84));
        this.LIZIZ = new C1244700iO1(0, 0, str3, "", null, string, String.valueOf(i3), "0", "0", "", 0.0f, null, null, null, Integer.valueOf((int) r10), Integer.valueOf(r10 ^ 1), null, 1, null, null, 0, -1, -1, null, null, null, null);
        this.LIZJ = new Throwable();
    }
}
