package X;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideUIConfig;
import com.ss.android.ugc.aweme.payment.api.IPaymentUIService;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694150u4w implements IPaymentUIService {
    public static final C1694150u4w LIZIZ = new C1694150u4w();
    public final /* synthetic */ IPaymentUIService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LIZ(View view, IDetailFeedContext iDetailFeedContext) {
        return this.LIZ.LIZ(view, iDetailFeedContext);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        return this.LIZ.LIZIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final String LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final DialogFragment LJ(FragmentActivity context, PlayletDetailGuideUIConfig playletDetailGuideUIConfig, Function0 rightBtnClickCallback, Function0 closeClickCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rightBtnClickCallback, "rightBtnClickCallback");
        Intrinsics.checkNotNullParameter(closeClickCallback, "closeClickCallback");
        return this.LIZ.LJ(context, playletDetailGuideUIConfig, rightBtnClickCallback, closeClickCallback);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final boolean LJI(String str) {
        return this.LIZ.LJI(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJIIIIZZ(View view, View view2, int i) {
        return this.LIZ.LJIIIIZZ(view, view2, i);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final boolean LJIIIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final String LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final <T extends QUIModule> Class<T> LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final void LJIIL(CustomizedUISeekBar videoSeekBar) {
        Intrinsics.checkNotNullParameter(videoSeekBar, "videoSeekBar");
        this.LIZ.LJIIL(videoSeekBar);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QIPresenter LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJIILJJIL(View view, View view2) {
        return this.LIZ.LJIILJJIL(view, view2);
    }

    public C1694150u4w() {
        IPaymentUIService iPaymentUIServiceLJIILL = PaymentUIService.LJIILL();
        this.LIZ = iPaymentUIServiceLJIILL == null ? new IPaymentUIService() { // from class: X.0tzY
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QUIModule LIZ(View view, IDetailFeedContext iDetailFeedContext) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final boolean LIZIZ(VideoItemParams videoItemParams) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QUIModule LIZJ() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final String LIZLLL() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final DialogFragment LJ(FragmentActivity context, PlayletDetailGuideUIConfig playletDetailGuideUIConfig, Function0 rightBtnClickCallback, Function0 closeClickCallback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(rightBtnClickCallback, "rightBtnClickCallback");
                Intrinsics.checkNotNullParameter(closeClickCallback, "closeClickCallback");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QUIModule LJFF() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final boolean LJI(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QUIModule LJII() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QUIModule LJIIIIZZ(View view, View view2, int i) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final boolean LJIIIZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final String LJIIJ() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final <T extends QUIModule> Class<T> LJIIJJI() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final void LJIIL(CustomizedUISeekBar videoSeekBar) {
                Intrinsics.checkNotNullParameter(videoSeekBar, "videoSeekBar");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QUIModule LJIILJJIL(View view, View view2) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
            public final QIPresenter LJIILIIL() {
                return new QGroupPresenter2();
            }
        } : iPaymentUIServiceLJIILL;
    }
}
