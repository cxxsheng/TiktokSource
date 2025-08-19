package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885100Yh7 extends C885090Yh6 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2626t = 0;

    @Override // X.C885090Yh6
    public final SearchHorizontalSubHolder x2(Context context, C0Y11 c0y11) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup parent = (ViewGroup) view;
        InterfaceC872300Y3t interfaceC872300Y3t = this.h;
        C885120Yh9 c885120Yh9 = this.p;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C885400Yhb c885400Yhb = new C885400Yhb(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d324b, parent));
        TextView textView = c885400Yhb.a;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C881980Yc5 c881980Yc5 = new C881980Yc5(context, c885400Yhb, interfaceC872300Y3t, c0y11);
        c881980Yc5.LJJI(c885120Yh9);
        return c881980Yc5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885100Yh7(Context context, View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11) {
        SearchMultiVideoScrollObserver searchMultiVideoScrollObserver;
        super(context, itemView, interfaceC872300Y3t, a0Var, c0y11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ScrollStateObserver scrollStateObserverLIZ = this.q.LIZ();
        if ((scrollStateObserverLIZ instanceof SearchMultiVideoScrollObserver) && (searchMultiVideoScrollObserver = (SearchMultiVideoScrollObserver) scrollStateObserverLIZ) != null) {
            searchMultiVideoScrollObserver.o = false;
        }
    }
}
