package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS55S0500000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y92, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y92 extends SearchMultiVideoViewHolder {
    public static final /* synthetic */ int r = 0;
    public final C873610Y8u l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC885690Yi4 f2547m;
    public final ViewGroup n;
    public final TextView o;
    public final View p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        LinearLayoutManager linearLayoutManager;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        RecyclerView.LayoutManager layoutManagerLJIILLIIL = ((SearchMultiVideoAladdinCard) this.q.getValue()).LJIILLIIL();
        if ((layoutManagerLJIILLIIL instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManagerLJIILLIIL) != null) {
            C873610Y8u c873610Y8u = this.l;
            if (c873610Y8u != null && (num = c873610Y8u.LIZLLL) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            linearLayoutManager.scrollToPositionWithOffset(iIntValue, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y92(View itemView, C0YP5 containerStatusProvider, C0Y11 mPlayVideoObserver, C0JY2 c0jy2, C873610Y8u c873610Y8u, C890180YpJ c890180YpJ) {
        super(itemView, containerStatusProvider, null, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        this.l = c873610Y8u;
        this.f2547m = c890180YpJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w37);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rt2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ot9);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS55S0500000_21(this, itemView, containerStatusProvider, mPlayVideoObserver, c0jy2, 1));
    }
}
