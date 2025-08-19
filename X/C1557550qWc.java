package X;

import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557550qWc {
    public static boolean LIZ;
    public static File LIZIZ;
    public static File LIZJ;

    public static void LIZIZ() {
        if (!LIZ) {
            return;
        }
        File file = LIZJ;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filePendingDelete");
        }
        if (!file.exists()) {
            return;
        }
        ((Executor) GeckoExecutors.LJFF.getValue()).execute(new Runnable() { // from class: X.0qWd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                File file2 = C1557550qWc.LIZJ;
                if (file2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filePendingDelete");
                }
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        C1560420qbF.LIZJ(file3);
                    }
                }
            }
        });
    }

    public static void LIZ() {
        Keva keva = C1560340qb7.LIZ;
        GeckoLogger.LIZ("ChannelMetaManager removeAll");
        Iterator it = CollectionsKt___CollectionsKt.toList(((ConcurrentHashMap) C1560340qb7.LIZJ).keySet()).iterator();
        while (it.hasNext()) {
            C1560340qb7.LJ((String) it.next());
        }
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        Iterator<T> it2 = geckoGlobalManagerInst.getAccessKeyDirs().values().iterator();
        while (it2.hasNext()) {
            LIZJ(new File((String) it2.next()));
        }
        LIZIZ();
    }

    public static boolean LIZJ(File file) {
        if (!LIZ) {
            return false;
        }
        File file2 = LIZJ;
        if (file2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filePendingDelete");
        }
        if (!file2.exists()) {
            File file3 = LIZJ;
            if (file3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filePendingDelete");
            }
            if (!file3.mkdirs()) {
                return false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getName());
        sb.append('_');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        File file4 = LIZJ;
        if (file4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filePendingDelete");
        }
        return file.renameTo(new File(file4, strRelease));
    }
}
