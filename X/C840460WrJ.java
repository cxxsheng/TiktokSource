package X;

import android.content.Context;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView$requestData$1;
import com.ss.android.ugc.aweme.dislike.demension.PanelViewType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.DislikeStructOpt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0WrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840460WrJ {
    public static FeedDislikePanelView LIZ(Context context, FeedDislikeDuxBasicPanel dislikeBasicPanel, PanelViewType panelViewType, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelViewType, "panelViewType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(dislikeBasicPanel, "dislikeBasicPanel");
        FeedDislikePanelView feedDislikePanelView = new FeedDislikePanelView(context, aweme, panelViewType, eventType, dislikeBasicPanel);
        if (C840470WrK.LIZ.LIZJ().length() > 0) {
            DmtStatusView dmtStatusView = feedDislikePanelView.y;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, layoutParams);
            feedDislikePanelView.addView(feedDislikePanelView.y, 0);
            feedDislikePanelView.y.setBuilder(DmtStatusView.Builder.createDefaultBuilder(feedDislikePanelView.s));
            feedDislikePanelView.y.showLoading();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FeedDislikePanelView$requestData$1(feedDislikePanelView, null), 3, null);
            return feedDislikePanelView;
        }
        List<DislikeStructOpt> arrayList = aweme.dislikeDimensionListV2;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        feedDislikePanelView.LJIIIIZZ(arrayList);
        return feedDislikePanelView;
    }
}
