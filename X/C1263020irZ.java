package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysmonitor.raphael.Raphael;
import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0irZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1263020irZ extends BaseManager {
    public int LJFF = Raphael.FUNC_ALLOC_MODE | 10240;
    public C1262950irS LJI;

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final String LJI() {
        return "report";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public int LJII() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public String LJIIIIZZ() {
        return "native_alloc";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public String LJIIIZ() {
        return "raphael.zip";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public void LJIIL() {
        if (BaseManager.LJIIJ()) {
            C1263040irb.LIZ().stop();
            this.LIZJ = false;
        }
    }

    public final void LJIILJJIL() {
        File fileLJFF;
        String absolutePath;
        String str;
        long j;
        if (BaseManager.LJIIJ() && (fileLJFF = LJFF()) != null && (absolutePath = fileLJFF.getAbsolutePath()) != null) {
            C1263040irb c1263040irbLIZ = C1263040irb.LIZ();
            int i = this.LJFF;
            C1262950irS c1262950irS = this.LJI;
            if (c1262950irS != null) {
                str = c1262950irS.LIZLLL;
                j = c1262950irS.LJIIIIZZ;
            } else {
                str = null;
                j = 0;
            }
            c1263040irbLIZ.LIZIZ(i, absolutePath, str, j);
            this.LIZJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public boolean LJ(boolean z) {
        if (z) {
            C1263040irb.LIZ().print(null);
            return true;
        }
        long j = 1024;
        if ((Raphael.getMallocInfo().LIZ / j) / j > this.LIZIZ) {
            C1263040irb.LIZ().print(null);
            return true;
        }
        return false;
    }

    public final void LJIILIIL(C1262950irS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJFF) {
            this.LJFF = (this.LJFF & (-15728641)) | Raphael.FUNC_MAP64_MODE;
        }
        if (params.LJII) {
            this.LJFF = (this.LJFF & (-983041)) | Raphael.ALLOC_LEAK_MODE;
        }
        int i = params.LJI;
        if (i > 0) {
            this.LJFF = i | (this.LJFF & (-65536));
        }
        if (params.LJIIIZ) {
            this.LJFF = (this.LJFF & (-251658241)) | Raphael.UNWIND_TYPE_NATIVE_JAVA;
        }
        this.LJI = params;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public void LIZIZ(String dir, List files) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(dir, "dir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dir);
        sb.append("/maps");
        ArrayList arrayList = (ArrayList) files;
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(dir);
        sb2.append("/build_ids");
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(dir);
        sb3.append("/leak_mem");
        arrayList.add(StringBuilderCache.release(sb3));
    }
}
