package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269540j25 {
    public static volatile boolean LIZ;
    public static HandlerC1269520j23 LIZJ;
    public static Context LIZLLL;
    public static volatile boolean LJ;
    public static boolean LJFF;
    public static final PthreadHandlerThreadV2 LIZIZ = new PthreadHandlerThreadV2("MemoryPeakThread");
    public static final List<String> LJI = new ArrayList();

    static {
        new ArrayList();
        new ArrayList();
    }

    public static File LIZ() {
        Context context = LIZLLL;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "liko");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leakcanary-");
        Context context2 = LIZLLL;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        sb.append(context2.getPackageName());
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, StringBuilderCache.release(sb));
    }
}
