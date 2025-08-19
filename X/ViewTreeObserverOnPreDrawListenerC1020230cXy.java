package X;

import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0cXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class ViewTreeObserverOnPreDrawListenerC1020230cXy implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ViewTreeObserver a;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ImTask.callInBackground("PreloadCacheInfo_onPreDraw", new Callable() { // from class: X.0cXw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Map<String, C1020220cXx> map = C1865870yXu.LIZIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    linkedHashMap.put(entry.getKey(), Integer.valueOf(((C1020220cXx) entry.getValue()).LIZIZ - ((C1020220cXx) entry.getValue()).LIZ));
                }
                JSONObject jSONObject = new JSONObject(linkedHashMap);
                ApmAgent.monitorEvent("im_rips_session_nita_preload", null, jSONObject, null);
                C1866710yZG.LJI("im_rips_session_nita_preload", jSONObject);
                return Unit.INSTANCE;
            }
        });
        if (this.a.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a, this);
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public ViewTreeObserverOnPreDrawListenerC1020230cXy(ViewTreeObserver viewTreeObserver) {
        this.a = viewTreeObserver;
    }
}
