package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.LIVE_LINKMIC_DYNAMIC_CONFIG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Q3Y, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3Y extends CommonLifecycle {
    public final Uri LIZ;
    public final Function0<Unit> LIZIZ;
    public InterfaceC668390Q3m LIZJ;
    public int LIZLLL;
    public long LJ;

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onRelease() throws JSONException {
        super.onRelease();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onRelease, url:");
        sb.append(this.LIZ);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        C0Q38.LJI(System.currentTimeMillis() - this.LJ, String.valueOf(this.LIZ), "render", "root");
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadSuccess(View view) {
        super.onLoadSuccess(view);
        ALogger.i("MultiLinkDynamicWidget", "render HybridCard load success");
        if (C668490Q3w.LIZ.getValue().LJ()) {
            ALogger.i("MultiLinkDynamicWidget", "render HybridCard preload success, not send support list");
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("lifecycle", "start");
        List<String> listLIZ = LIVE_LINKMIC_DYNAMIC_CONFIG.INSTANCE.getValue().LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        JsonArray jsonArray = new JsonArray();
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            jsonArray.add(new JsonPrimitive((String) it.next()));
        }
        jsonObject.add("dynamic_seat_support_list", jsonArray);
        InterfaceC668390Q3m interfaceC668390Q3m = this.LIZJ;
        if (interfaceC668390Q3m == null) {
            return;
        }
        interfaceC668390Q3m.sendJsEvent("renderWidgetLifecycle", jsonObject);
    }

    public C0Q3Y(Uri uri, Function0<Unit> function0) {
        this.LIZ = uri;
        this.LIZIZ = function0;
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadStart(View view, boolean z) {
        super.onLoadStart(view, z);
        this.LJ = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final boolean onFallback(int i, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onFallback errorMessage=");
        sb.append(errorMessage);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        C0Q38.LIZJ(System.currentTimeMillis() - this.LJ, "card_error", i, String.valueOf(this.LIZ), "render", "root", errorMessage);
        return super.onFallback(i, errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInnerFallback(int i, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        super.onInnerFallback(i, errorMessage);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onInnerFallback errorMessage=");
        sb.append(errorMessage);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        C0Q38.LIZJ(System.currentTimeMillis() - this.LJ, "card_inner_error", i, String.valueOf(this.LIZ), "render", "root", errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerError(View view, int i, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        super.onContainerError(view, i, errorMessage);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onContainerError errorMessage=");
        sb.append(errorMessage);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        C0Q38.LIZJ(System.currentTimeMillis() - this.LJ, "container_error", i, String.valueOf(this.LIZ), "render", "root", errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadFail(View view, String str, String str2) throws JSONException {
        super.onLoadFail(view, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard load fail reason=");
        sb.append(str2);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        this.LIZJ = null;
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
        C0Q38.LIZLLL(System.currentTimeMillis() - this.LJ, String.valueOf(this.LIZ), "render", "root", str2);
        C0C7J c0c7j = C0C7J.LIZ;
        if (c0c7j.getValue().enableReloadWhenFailed() && this.LIZLLL < c0c7j.getValue().reloadCount()) {
            this.LIZLLL++;
            InterfaceC668390Q3m interfaceC668390Q3m = this.LIZJ;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.yp0(null, null);
            }
        }
    }
}
