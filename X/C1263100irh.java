package X;

import android.os.Debug;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysmonitor.monitors.GLBufferMonitor;
import com.bytedance.sysmonitor.raphael.Raphael;
import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0irh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263100irh extends BaseManager {
    public static final C1263100irh LJFF;
    public static final int LJI;

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final String LJI() {
        return "report_gl_buffer";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final int LJII() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final String LJIIIIZZ() {
        return "gl_buffer";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final String LJIIIZ() {
        return "glbuffer_raphael";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final void LJIIL() {
        if (BaseManager.LJIIJ()) {
            GLBufferMonitor.getInstance().stop();
        }
    }

    static {
        C1263100irh c1263100irh = new C1263100irh();
        LJFF = c1263100irh;
        LJI = Raphael.FUNC_ALLOC_MODE | 10240;
        c1263100irh.LIZLLL = "GLBufferManager";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final boolean LJ(boolean z) {
        if (z) {
            GLBufferMonitor.getInstance().print("gl_buffer");
            return true;
        }
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
        Intrinsics.checkNotNullExpressionValue(memoryStat, "getMemoryStat(...)");
        long j = Long.parseLong(memoryStat) / 1024;
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gl size：");
        sb.append(j);
        sb.append(" / ");
        sb.append(this.LIZIZ);
        Log.d(str, StringBuilderCache.release(sb));
        if (j > this.LIZIZ) {
            GLBufferMonitor.getInstance().print("gl_buffer");
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager
    public final void LIZIZ(String dir, List files) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(dir, "dir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dir);
        sb.append("/maps_gl_buffer");
        ArrayList arrayList = (ArrayList) files;
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(dir);
        sb2.append("/build_ids_gl_buffer");
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(dir);
        sb3.append("/leak_mem_gl_buffer");
        arrayList.add(StringBuilderCache.release(sb3));
    }
}
