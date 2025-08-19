package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0LyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564470LyE extends DetailFeedQPresenter<FeedParam> {
    public final int a;
    public View b;
    public final ViewOnLayoutChangeListenerC564480LyF c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0LyF] */
    public C564470LyE(IDetailFeedContext detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = R.id.l37;
        this.c = new View.OnLayoutChangeListener() { // from class: X.0LyF
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C564470LyE c564470LyE = this.a;
                View view2 = c564470LyE.b;
                if (view2 != null && view2.getHeight() > 0) {
                    c564470LyE.T(view2);
                }
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.a.c);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), this.a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() == 0) {
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.c);
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    public final void T(View view) {
        if (getFeedContext().getActivityP() != null) {
            int i = C14HE.LJIIL;
            C920003bv.LIZ.getClass();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((UnitUtils.dp2px(C14HE.LJIIIZ(r1)) - view.getHeight()) / 2, 0);
            ViewExtensionKt.setMargin(view, -1, iCoerceAtLeast, -1, iCoerceAtLeast);
        }
    }
}
