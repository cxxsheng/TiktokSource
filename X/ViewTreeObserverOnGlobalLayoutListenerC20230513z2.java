package X;

import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC20230513z2 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C20230413z1 a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        String str;
        int childCount = this.a.d.getChildCount();
        if (this.a.f.a.booleanValue()) {
            childCount--;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("history number: ");
        sb.append(childCount);
        BdpLogger.d("SearchRecommendFragment", StringBuilderCache.release(sb));
        if (this.a.j.booleanValue()) {
            C20230413z1 c20230413z1 = this.a;
            int i = c20230413z1.h;
            int i2 = c20230413z1.k;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
            eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
            eventMapBuilderNewBuilder.appendParam("number", childCount);
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        str = "";
                    } else {
                        str = "collection";
                    }
                } else {
                    str = "recently";
                }
            } else {
                str = "main";
            }
            eventMapBuilderNewBuilder.appendParam("search_source", str);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C20231413zB.LJJIIZI("mp_landing_page_search_history_show", mapBuilder);
        } else {
            int i3 = this.a.h;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("source", C20231413zB.LJII(i3));
            eventMapBuilderNewBuilder2.appendParam("_param_for_special", "micro_app");
            eventMapBuilderNewBuilder2.appendParam("number", childCount);
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C20231413zB.LJJIIZI("mp_landing_page_search_history_show", mapBuilder2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.d.getViewTreeObserver(), this);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC20230513z2(C20230413z1 c20230413z1) {
        this.a = c20230413z1;
    }
}
