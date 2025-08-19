package X;

import android.os.Build;
import android.util.LruCache;
import android.view.FrameMetrics;
import android.view.Window;
import com.ss.android.ugc.aweme.search.monitor.JankFrameData;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class WindowOnFrameMetricsAvailableListenerC2380581I0v extends C2380601I0x implements Window.OnFrameMetricsAvailableListener {
    public final String LJJIJIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowOnFrameMetricsAvailableListenerC2380581I0v(String scene, LruCache<C0URQ, Boolean> recentJankRecord) {
        super(scene, recentJankRecord);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(recentJankRecord, "recentJankRecord");
        this.LJJIJIL = scene;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        C2380421I0f c2380421I0f;
        if (Build.VERSION.SDK_INT >= 26 && frameMetrics != null && TimeUnit.NANOSECONDS.toMillis(frameMetrics.getMetric(8)) > 50) {
            if (this.LJJIJIIJIL.size() > 20000) {
                this.LJJIJIIJIL.poll();
            }
            LinkedList<JankFrameData> linkedList = this.LJJIJIIJIL;
            String str = this.LJJIJIL;
            C2380511I0o c2380511I0o = (C2380511I0o) CollectionsKt___CollectionsKt.lastOrNull((List) linkedList);
            if (c2380511I0o != null) {
                c2380421I0f = c2380511I0o.LIZ;
            } else {
                c2380421I0f = null;
            }
            linkedList.add(new JankFrameData(frameMetrics, str, c2380421I0f));
        }
    }
}
