package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0irP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262920irP {
    public static final String LIZ = Intrinsics.stringPlus("dump.hprof", ".proxy");
    public static final String LIZIZ = "dump_info.json";
    public static final String LIZJ = "dump_extra_info.json";
    public static final String LIZLLL = "dump.zip";
    public static final String LJ = "threads.txt";
    public static final String LJFF = "pthreads.txt";
    public static final String LJI = "rountines.txt";

    public static File LJ(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return new File(dir, LIZIZ);
    }

    public static List LJFF(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new File(dir, LJ));
        arrayList.add(new File(dir, LJFF));
        arrayList.add(new File(dir, LJI));
        return arrayList;
    }

    public static String LIZJ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append('/');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static File LIZLLL(Context context, String dir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dir, "dir");
        return C444910HPy.LIZ(LIZJ(context, dir), false);
    }

    public static void LIZ(Context context, String dir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dir, "dir");
        try {
            File file = new File(LIZJ(context, dir));
            if (file.exists()) {
                C444910HPy.LIZJ(file);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.ut.mem37", "cleroosto1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static File LIZIZ(Context context, String dir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dir, "dir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ(context, dir));
        sb.append('/');
        sb.append(System.currentTimeMillis());
        return C444910HPy.LIZ(StringBuilderCache.release(sb), false);
    }
}
