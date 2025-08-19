package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackSubHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885140YhB extends C885090Yh6 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2627t = 0;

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
        SearchStackSubHolder searchStackSubHolder = new SearchStackSubHolder(context, c885400Yhb, interfaceC872300Y3t, c0y11);
        searchStackSubHolder.LJJI(c885120Yh9);
        return searchStackSubHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885140YhB(Context context, View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11) {
        super(context, itemView, interfaceC872300Y3t, a0Var, c0y11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
