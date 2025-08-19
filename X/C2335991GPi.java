package X;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsHttpCall;
import com.ss.android.ugc.core.fastloader.preload.IPreloadManager;
import com.ss.android.ugc.core.fastloader.preload.PreloadManager;
import com.ss.android.ugc.core.fastloader.util.ParseRequestInfoUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335991GPi {
    public static void LIZ(Call preload) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(preload, "$this$preload");
        IPreloadManager.LIZ.getClass();
        List<C2336001GPj> list = PreloadManager.LIZIZ;
        C2336011GPk c2336011GPk = new C2336011GPk(new C2336021GPl());
        Lazy lazy = ParseRequestInfoUtil.LIZ;
        SsHttpCall ssHttpCallLIZ = ParseRequestInfoUtil.LIZ(preload);
        if (ssHttpCallLIZ != null) {
            C2336001GPj c2336001GPj = new C2336001GPj(ssHttpCallLIZ, c2336011GPk);
            c2336011GPk.LIZIZ.getClass();
            Iterator it = ((CopyOnWriteArrayList) PreloadManager.LIZJ).iterator();
            while (it.hasNext()) {
                C2336001GPj c2336001GPj2 = (C2336001GPj) it.next();
                if (Intrinsics.areEqual(c2336001GPj2.LIZ(), c2336001GPj.LIZ()) && c2336001GPj2.LIZIZ == 1) {
                    ((CopyOnWriteArrayList) PreloadManager.LIZJ).remove(c2336001GPj2);
                    preload.cancel();
                    return;
                }
            }
            ((CopyOnWriteArrayList) PreloadManager.LIZIZ).add(c2336001GPj);
            List<String> list2 = PreloadManager.LJ;
            String strLIZIZ = c2336001GPj.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            ((CopyOnWriteArrayList) list2).add(strLIZIZ);
        }
    }
}
