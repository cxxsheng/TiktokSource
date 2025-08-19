package X;

import Y.AObserverS258S0100000_28;
import android.view.View;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.SearchGeneralUtils;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.SearchVideoControlWidgetView;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.viewholder.item.base.AbsFeedItemDelegateExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309560k4d extends AbstractC1309890k5A<Aweme> {
    public final Lazy d;
    public WidgetManager e;
    public final List<String> f;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        TeenAmeBaseFragment teenAmeBaseFragment;
        C1310450k64 c1310450k64 = this.b;
        if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null) {
            WidgetManager widgetManagerOf = WidgetManager.of(teenAmeBaseFragment, this.a);
            this.e = widgetManagerOf;
            if (widgetManagerOf != null) {
                widgetManagerOf.setDataCenter((C1318760kJT) this.d.getValue());
            }
        }
        WidgetManager widgetManager = this.e;
        if (widgetManager != null) {
            for (Object obj : this.f) {
                if (Intrinsics.areEqual(obj, "widget_type_bottom")) {
                    widgetManager.getDataCenter().bl1(Boolean.FALSE, "feed_bottom_widget_hot_spot_watch_count_vis");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yf0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.z7b, "album_in_video");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.z7d, "trending_topic_in_video");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.z7c, "encyclopedia_in_video");
                    widgetManager.bind(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C1308670k3C());
                } else if (Intrinsics.areEqual(obj, "widget_type_video_control")) {
                    widgetManager.bind(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yf2), new AbstractC1309620k4j() { // from class: X.0k4c
                        @Override // X.AbstractC1309620k4j
                        public final AbstractC1309630k4k LJIJJLI(View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            return new SearchVideoControlWidgetView(view);
                        }
                    });
                }
            }
        }
        C1318760kJT c1318760kJT = (C1318760kJT) this.d.getValue();
        if (c1318760kJT != null) {
            c1318760kJT.al1("feed_bottom_on_click", new Observer() { // from class: X.08d6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    Object obj3 = ((C09BC) obj2).LIZIZ;
                    if (obj3 == null) {
                        obj3 = null;
                    }
                    View view = (View) obj3;
                    Intrinsics.checkNotNull(view);
                    C2224908gu.LJFF(view);
                }
            }, false);
            c1318760kJT.al1("feed_bottom_widget_has_lock", new AObserverS258S0100000_28(this, 29), false);
        }
    }

    @Override // X.AbstractC1309890k5A
    public final Aweme LJII(Object parentInput) {
        Intrinsics.checkNotNullParameter(parentInput, "parentInput");
        return SearchGeneralUtils.LIZ(parentInput);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1309560k4d(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = AbsFeedItemDelegateExtKt.LIZ(this);
        this.f = CollectionsKt__CollectionsKt.mutableListOf("widget_type_bottom", "widget_type_video_control");
    }
}
