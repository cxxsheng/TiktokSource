package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559360Lpz extends IMCommonDetailBottomView implements InterfaceC1732010v40 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1657t = 0;
    public InterfaceC559370Lq0 s;

    @Override // X.InterfaceC1732010v40
    public final Fragment LIZ() {
        return null;
    }

    @Override // X.InterfaceC1732010v40
    public final FeedParam LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1732010v40
    public final void LIZLLL() {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        this.s = null;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1732010v40
    public final Aweme LIZJ() {
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 != null) {
            return interfaceC559370Lq0.LLILIL();
        }
        return null;
    }

    @Override // X.InterfaceC1732010v40
    public final Aweme LJ() {
        Aweme awemeB2;
        InterfaceC559370Lq0 interfaceC559370Lq0 = this.s;
        if (interfaceC559370Lq0 == null || (awemeB2 = interfaceC559370Lq0.b2()) == null) {
            return new Aweme();
        }
        return awemeB2;
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C559360Lpz(View mView, C0LMC c0lmc) {
        super(mView);
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.s = c0lmc;
        LJIILJJIL().setVisibility(8);
    }
}
