package X;

import Y.ACallableS396S0100000_9;
import Y.AContinuationS661S0100000_9;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Glp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429380Glp {
    public static final C429380Glp LIZ = new C429380Glp();

    public static void LIZ(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            Iterator it = ArrayIteratorKt.iterator(file.listFiles());
            while (it.hasNext()) {
                LIZ((File) it.next());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static boolean LIZIZ(C429380Glp c429380Glp, String str) {
        c429380Glp.getClass();
        return FileAdapterUtils.LJIJ(str, false);
    }

    public static void LIZJ(List mediaModelList, InterfaceC429390Glq listener, boolean z) {
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            listener.LIZ();
        } else if (C676810QZw.LIZ(mediaModelList)) {
            listener.LIZ();
        } else {
            Task.callInBackground(new ACallableS396S0100000_9(mediaModelList, (List<? extends MediaModel>) 18)).continueWith(new AContinuationS661S0100000_9(listener, 8), Task.UI_THREAD_EXECUTOR);
        }
    }
}
