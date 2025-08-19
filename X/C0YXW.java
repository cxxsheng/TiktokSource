package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnNoDiffDelete;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXW {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final SmartRoute LIZLLL;
    public String LJ;

    public final void LIZ() {
        String str;
        if (((Boolean) SearchMultiColumnNoDiffDelete.LIZ.getValue()).booleanValue()) {
            String str2 = this.LIZIZ;
            if (Intrinsics.areEqual(str2, "//aweme/detail") || Intrinsics.areEqual(str2, "//hotspot")) {
                Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
                MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(this.LIZ);
                if (multiColumnViewModelLIZIZ != null && multiColumnViewModelLIZIZ.al1() == 1) {
                    str = "single";
                } else {
                    str = "dual";
                }
                this.LIZLLL.withParam("column_type", str);
            }
        }
        SearchRouter.LIZ.getClass();
        if (((Set) SearchRouter.LIZIZ.getValue()).contains(this.LIZIZ)) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8}, 2000L, JatoTrigger.PAGE_LAUNCH);
            if (VideoDetailNitaPreloadV4.LIZ()) {
                NitaOptInflate.LJFF(false);
            }
            C879910YXa.a.LIZLLL(this.LIZJ);
            int i = C179700fo.LIZ;
            Runnable runnable = new Runnable() { // from class: X.0YXV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20123413hl.LJ(this.a.LJ);
                    C879910YXa.a.LIZLLL(this.a.LIZJ);
                    this.a.LIZLLL.open();
                }
            };
            TransmitHandler transmitHandler2 = C0PHQ.LIZ;
            C0PHQ.LIZIZ(C179700fo.LIZ, runnable);
            return;
        }
        this.LIZLLL.open();
    }

    public final void LIZIZ(Bundle bundle) {
        String string;
        this.LIZLLL.withParam(bundle);
        if (bundle != null && (string = bundle.getString("refer")) != null) {
            this.LJ = string;
        }
    }

    public C0YXW(Context context, String url, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = url;
        this.LIZJ = enterFrom;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        this.LIZLLL = smartRouteBuildRoute;
    }
}
