package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Q3W, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3W extends CommonLifecycle {
    public final Uri LIZ;
    public final boolean LIZIZ;
    public final Function0<Unit> LIZJ;
    public InterfaceC668390Q3m LIZLLL;
    public int LJ;
    public long LJFF;

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onRelease() throws JSONException {
        super.onRelease();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onRelease, url:");
        sb.append(this.LIZ);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LJI(System.currentTimeMillis() - this.LJFF, string, "main", "root");
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadSuccess(View view) {
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ;
        super.onLoadSuccess(view);
        ALogger.i("MultiLinkDynamicWidget", "main HybridCard load success");
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LJFF(System.currentTimeMillis() - this.LJFF, string, "main", "root");
        if (!this.LIZIZ && (multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ()) != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("lynx_container_load", System.currentTimeMillis());
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final boolean onFallback(int i, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onFallback errorMessage=");
        sb.append(errorMessage);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LIZJ(System.currentTimeMillis() - this.LJFF, "card_error", i, string, "main", "root", errorMessage);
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
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LIZJ(System.currentTimeMillis() - this.LJFF, "card_inner_error", i, string, "main", "root", errorMessage);
    }

    public C0Q3W(Uri uri, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = z;
        this.LIZJ = function0;
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onContainerError(View view, int i, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        super.onContainerError(view, i, errorMessage);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard onContainerError errorMessage=");
        sb.append(errorMessage);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LIZJ(System.currentTimeMillis() - this.LJFF, "container_error", i, string, "main", "root", errorMessage);
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadFail(View view, String str, String str2) throws JSONException {
        super.onLoadFail(view, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main HybridCard load fail reason=");
        sb.append(str2);
        ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        Function0<Unit> function0 = this.LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LIZLLL(System.currentTimeMillis() - this.LJFF, string, "main", "root", str2);
        C0C7J c0c7j = C0C7J.LIZ;
        if (c0c7j.getValue().enableReloadWhenFailed() && this.LJ < c0c7j.getValue().reloadCount()) {
            this.LJ++;
            InterfaceC668390Q3m interfaceC668390Q3m = this.LIZLLL;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.yp0(null, null);
            }
        }
    }
}
