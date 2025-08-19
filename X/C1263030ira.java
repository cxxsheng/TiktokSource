package X;

import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ira, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263030ira extends C1263020irZ {
    public static final C1263030ira LJII;
    public static boolean LJIIIIZZ;

    @Override // X.C1263020irZ, com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final void LIZIZ(String dir, List files) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(dir, "dir");
    }

    @Override // X.C1263020irZ, com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final boolean LJ(boolean z) {
        return true;
    }

    @Override // X.C1263020irZ, com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final int LJII() {
        return 1001;
    }

    @Override // X.C1263020irZ, com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final String LJIIIIZZ() {
        return "fast_alloc";
    }

    @Override // X.C1263020irZ, com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final String LJIIIZ() {
        return "fast_raphael.zip";
    }

    static {
        C1263030ira c1263030ira = new C1263030ira();
        LJII = c1263030ira;
        LJIIIIZZ = true;
        c1263030ira.LIZLLL = "fast_alloc";
    }

    @Override // X.C1263020irZ, com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final void LJIIL() {
        if (BaseManager.LJIIJ()) {
            C1263040irb.LIZ().stop();
            this.LIZJ = false;
        }
    }
}
