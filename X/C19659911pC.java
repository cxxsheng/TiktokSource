package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameDetailTabViewPager;
import com.bytedance.ies.viewpager.PagerItemWidget;
import com.bytedance.ies.viewpager.PagerWidget;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19659911pC extends PagerWidget<Object, GameDetailTabViewPager> {
    public View g;

    @Override // com.bytedance.ies.viewpager.PagerWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1406;
    }

    @Override // com.bytedance.ies.viewpager.PagerWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.viewpager.PagerWidget
    public final ViewPager uh() {
        View view = this.contentView;
        if (view instanceof GameDetailTabViewPager) {
            return (ViewPager) view;
        }
        return null;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        if (this.g == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.g = C823010WAe.LIZ(context, R.layout.__res_0x7f0d1406);
        }
        return this.g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19659911pC(List<? extends InterfaceC19663211pj> tabName, Function1<? super String, ? extends PagerItemWidget<?>> factory, Function1<? super ViewPager, Unit> function1) {
        super(tabName, factory, function1);
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
