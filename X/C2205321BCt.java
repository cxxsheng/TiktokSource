package X;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.ugc.aweme.c2page.impl.trait.collector.C2FeedTraitCollector;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import dmt.viewpager.DmtViewPager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205321BCt {
    public final C1BCY LIZ;
    public final Map<Integer, Pair<Aweme, Long>> LIZIZ;
    public final C2FeedTraitCollector LIZJ;

    public C2205321BCt(View itemView, C1BCY ctx) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new C2FeedTraitCollector();
        FragmentActivity activity = ctx.LJIILIIL().getActivity();
        if (activity != null) {
            SightBuilder sightBuilder = new SightBuilder();
            sightBuilder.minInvisiblePercent(0.2f);
            sightBuilder.minVisiblePercent(0.8f);
            sightBuilder.sightActivityState(activity, true, 0L);
            sightBuilder.canDetect(new C1BFL() { // from class: X.1BDM
                @Override // X.C1BFL
                public final C1BE4 LIZ(View ancestor) {
                    Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                    if (ancestor instanceof RecyclerView) {
                        return new C1BE4(true, true, 4);
                    }
                    if (ancestor instanceof DmtViewPager) {
                        return new C1BE4(true, true, 4);
                    }
                    if (ancestor instanceof CoordinatorLayout) {
                        return new C1BE4(true, true, 4);
                    }
                    if (ancestor instanceof FragmentTabHost) {
                        return new C1BE4(true, true, 4);
                    }
                    return new C1BE4(false, false, 6);
                }
            });
            sightBuilder.build(itemView).LIZIZ(new InterfaceC2206261BGj() { // from class: X.1BCE
                /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
                
                    if (r19 != false) goto L7;
                 */
                @Override // X.InterfaceC2206261BGj
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(boolean r19) {
                    /*
                        Method dump skipped, instructions count: 290
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BCE.LIZ(boolean):void");
                }
            });
        }
    }
}
