package X;

import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980220bVR {
    public static final /* synthetic */ int LIZJ = 0;
    public final List<Runnable> LIZ = new ArrayList();
    public final Map<String, Runnable> LIZIZ = new LinkedHashMap();

    public final void LIZ() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, (Runnable) it.next());
        }
        ((ArrayList) this.LIZ).clear();
        ((LinkedHashMap) this.LIZIZ).clear();
    }

    public final void LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Runnable runnable = (Runnable) ((LinkedHashMap) this.LIZIZ).get(scene);
        if (runnable != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable);
            this.LIZIZ.remove(scene);
            ((ArrayList) this.LIZ).remove(runnable);
        }
    }

    public static long LIZIZ(long j, long j2) {
        if (j2 == 0 || j2 < j || j2 < 0 || j < 0) {
            return 0L;
        }
        return (long) (j + ((j2 - j) * Math.random()));
    }

    public final void LIZJ(String scene, boolean z, int i, Function0 action) {
        int iLIZLLL;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        C958410awG scatterTimeSetting = EComABUtils.getScatterTimeSetting();
        if (i == 1) {
            iLIZLLL = scatterTimeSetting.LIZIZ();
            iLIZJ = scatterTimeSetting.LIZ();
        } else {
            iLIZLLL = scatterTimeSetting.LIZLLL();
            iLIZJ = scatterTimeSetting.LIZJ();
        }
        long j = 1000;
        LIZLLL(scene, LIZIZ(iLIZLLL * j, iLIZJ * j), z, action);
    }

    public final void LIZLLL(final String str, long j, final boolean z, final Function0<Unit> function0) {
        Runnable runnable;
        if (z && (runnable = (Runnable) ((LinkedHashMap) this.LIZIZ).get(str)) != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable);
            this.LIZIZ.remove(str);
            ((ArrayList) this.LIZ).remove(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: X.0bVS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
                if (z) {
                    this.LIZIZ.remove(str);
                }
                ((ArrayList) this.LIZ).remove(this);
            }
        };
        ((ArrayList) this.LIZ).add(runnable2);
        if (z) {
            this.LIZIZ.put(str, runnable2);
        }
        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(runnable2, j);
    }
}
