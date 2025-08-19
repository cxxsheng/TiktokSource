package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntrancePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceUiModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191710h0Y {
    public final ViewGroup LIZ;
    public final QUIManager LIZIZ;
    public final SearchAiBottomEntranceUiModule LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;

    public C1191710h0Y(Context context, ViewGroup parentView, Fragment fragment) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = parentView;
        QUIManager qUIManager = new QUIManager();
        this.LIZIZ = qUIManager;
        SearchAiBottomEntranceUiModule searchAiBottomEntranceUiModule = new SearchAiBottomEntranceUiModule();
        qUIManager.init(searchAiBottomEntranceUiModule, context, fragment);
        this.LIZJ = searchAiBottomEntranceUiModule;
        this.LIZLLL = true;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 614));
        qUIManager.rootView().setVisibility(8);
        View viewRootView = qUIManager.rootView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
        layoutParams.bottomMargin = SearchAiBottomEntrancePresenter.g;
        int i = SearchAiBottomEntrancePresenter.f;
        layoutParams.rightMargin = i;
        layoutParams.leftMargin = i;
        parentView.addView(viewRootView, layoutParams);
    }
}
