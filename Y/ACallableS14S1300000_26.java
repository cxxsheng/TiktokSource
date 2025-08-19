package Y;

import X.C1168740gPV;
import X.C1193220h2z;
import X.InterfaceC1168590gPG;
import android.net.Uri;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes20.dex */
public class ACallableS14S1300000_26 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS14S1300000_26 r6) {
        /*
            java.lang.Object r0 = r6.l1
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            float r0 = r0.getX()
            int r4 = (int) r0
            java.lang.Object r0 = r6.l1
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            float r0 = r0.getY()
            int r3 = (int) r0
            java.lang.Object r0 = r6.l2
            X.0gia r0 = (X.C1180570gia) r0
            java.lang.Object r5 = r6.l1
            android.view.MotionEvent r5 = (android.view.MotionEvent) r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0.getClass()
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            java.lang.ref.WeakReference<com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab> r0 = r0.LJFF
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.get()
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r0 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab) r0
            if (r0 == 0) goto L38
            X.1CUm r0 = r0.LJII
            if (r0 == 0) goto L38
            r0.getGlobalVisibleRect(r2)
        L38:
            float r0 = r5.getRawX()
            int r1 = (int) r0
            float r0 = r5.getRawY()
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 != 0) goto L8f
            java.lang.Object r0 = r6.l1
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            int r0 = r0.getAction()
            if (r0 != 0) goto L6a
            if (r4 < 0) goto L7f
            java.lang.Object r0 = r6.l2
            X.0gia r0 = (X.C1180570gia) r0
            android.graphics.Rect r2 = r0.LJIILIIL
            int r1 = r2.right
            int r0 = r2.left
            int r1 = r1 - r0
            if (r4 >= r1) goto L7f
            if (r3 < 0) goto L7f
            int r1 = r2.bottom
            int r0 = r2.top
            int r1 = r1 - r0
            if (r3 >= r1) goto L7f
        L6a:
            java.lang.Object r0 = r6.l1
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            int r1 = r0.getAction()
            r0 = 4
            if (r1 == r0) goto L7f
            java.lang.Object r0 = r6.l3
            com.ss.android.ugc.aweme.search.tabguide.model.IconInfo r0 = (com.ss.android.ugc.aweme.search.tabguide.model.IconInfo) r0
            boolean r0 = r0.getClickable()
            if (r0 != 0) goto L8f
        L7f:
            com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper r0 = com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper.LIZ
            java.lang.Object r2 = r6.l3
            com.ss.android.ugc.aweme.search.tabguide.model.IconInfo r2 = (com.ss.android.ugc.aweme.search.tabguide.model.IconInfo) r2
            java.lang.String r1 = r6.s0
            r0.getClass()
            java.lang.String r0 = "click_out_of_result"
            com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper.LJFF(r2, r1, r0)
        L8f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS14S1300000_26.call$0(Y.ACallableS14S1300000_26):java.lang.Object");
    }

    public static final Object call$1(ACallableS14S1300000_26 aCallableS14S1300000_26) {
        String str = aCallableS14S1300000_26.s0;
        InterfaceC1168590gPG interfaceC1168590gPG = (InterfaceC1168590gPG) aCallableS14S1300000_26.l1;
        SearchEnterParam searchEnterParam = (SearchEnterParam) aCallableS14S1300000_26.l2;
        C1168740gPV c1168740gPV = (C1168740gPV) aCallableS14S1300000_26.l3;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#createLynxModelInBackground");
        }
        try {
            C1193220h2z.LIZLLL();
            Uri uriLIZ = SearchDynamicTools.LIZ(SearchDynamicTools.LIZ, str, "search_intermediate", false, null, 12);
            Map<String, ? extends Object> mapLIZLLL = interfaceC1168590gPG.LIZLLL(searchEnterParam);
            TemplateData templateDataLJ = interfaceC1168590gPG.LJ(searchEnterParam);
            mapLIZLLL.put("isPropsCache", 1);
            mapLIZLLL.put("isAsyncLynxModel", 1);
            c1168740gPV.f = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false).build(uriLIZ, false, templateDataLJ, mapLIZLLL, "dy_search");
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#createLynxModelInBackground");
            }
        }
    }

    public ACallableS14S1300000_26(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
    }
}
