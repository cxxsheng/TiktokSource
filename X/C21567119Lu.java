package X;

import O.O;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21567119Lu {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x004b -> B:22:0x0056). Please report as a decompilation issue!!! */
    public static String LIZ(BottomBarInfo bottomBarInfo) {
        String queryParameter;
        Uri uri;
        Uri uri2;
        try {
            uri = Uri.parse(bottomBarInfo.schema);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.tou1.fee147", "gld", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!C21567019Lt.LIZLLL(bottomBarInfo) && !C21567019Lt.LJFF(bottomBarInfo) && !C21567019Lt.LIZIZ(bottomBarInfo)) {
            if (!C21567019Lt.LJ(bottomBarInfo) || (uri2 = Uri.parse(O.C("http://", uri.getQueryParameter("start_page")))) == null || (queryParameter = uri2.getQueryParameter("log_data")) == null) {
                queryParameter = "";
            }
        } else {
            queryParameter = Uri.parse(uri.getQueryParameter("url")).getQueryParameter("log_data");
            if (queryParameter == null) {
                queryParameter = "";
            }
        }
        return queryParameter;
    }

    public static void LIZIZ(final boolean z, final VideoItemParams videoItemParams, final BottomBarInfo bottomBarInfo, final String barType, final boolean z2, final boolean z3, final String str) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bottomBarInfo, "bottomBarInfo");
        Intrinsics.checkNotNullParameter(barType, "barType");
        Task.call(new Callable() { // from class: X.19Lv
            /* JADX WARN: Code restructure failed: missing block: B:57:0x0091, code lost:
            
                r13 = null;
             */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 316
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC21567219Lv.call():java.lang.Object");
            }
        }, MobClickHelper.getExecutorService());
    }
}
