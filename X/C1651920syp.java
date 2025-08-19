package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS120S0100000_33;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.BuffLockInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardItem;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0syp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651920syp extends BaseMVIListItem<GiftBuffCardItem, GiftAction> {
    public final TextView LJIIJJI;
    public final HSImageView LJIIL;
    public final HSImageView LJIILIIL;
    public final TextView LJIILJJIL;
    public final HSImageView LJIILL;
    public final ImageView LJIILLIIL;
    public Disposable LJIIZILJ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Disposable disposable = this.LJIIZILJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1651920syp(View inflateView) {
        super(inflateView, new GiftBuffCardItem());
        Intrinsics.checkNotNullParameter(inflateView, "inflateView");
        this.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.cr5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.xqg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jy2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILIIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIILJJIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.cr__res_0x7f0a166b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.cr9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIILL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.cr7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIILLIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS43S0100000_6(this, 252));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        String strLJJIIJ;
        float f;
        int i;
        GiftBuffCardItem state = (GiftBuffCardItem) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftBuffCardItem, Boolean> selected = state.getSelected();
        Object objLIZ = c21111217ch.LIZJ.LIZ(selected);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(selected);
            if (((Boolean) objLIZ).booleanValue()) {
                C1638160scd.LJ(this.LJIIL);
                this.LJIILL.setVisibility(8);
            } else {
                C1638160scd.LIZLLL(this.LJIIL);
            }
        }
        InterfaceC21118517ds<GiftBuffCardItem, IGiftBuffInfo> buffInfo = state.getBuffInfo();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(buffInfo);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(buffInfo);
            IGiftBuffInfo iGiftBuffInfo = (IGiftBuffInfo) objLIZ2;
            ImageLoader.LJFF(this.LJIILIIL, iGiftBuffInfo.getBgImg());
            BuffLockInfo lockInfo = iGiftBuffInfo.getLockInfo();
            if ((lockInfo != null && lockInfo.getLocked()) || iGiftBuffInfo.getSweepLightImg() == null) {
                this.LJIILL.setVisibility(8);
            } else {
                ImageLoader.LJFF(this.LJIILL, iGiftBuffInfo.getSweepLightImg());
            }
            String text = iGiftBuffInfo.getText();
            this.LJIIJJI.setText(text);
            if (!TextUtils.isEmpty(text)) {
                this.LJIIJJI.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(iGiftBuffInfo.getTextColor()));
            }
            View view = this.LJIIIZ;
            BuffLockInfo lockInfo2 = iGiftBuffInfo.getLockInfo();
            if (lockInfo2 != null && lockInfo2.getLocked()) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
            ImageView imageView = this.LJIILLIIL;
            BuffLockInfo lockInfo3 = iGiftBuffInfo.getLockInfo();
            if (lockInfo3 != null && lockInfo3.getLocked()) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        InterfaceC21118517ds<GiftBuffCardItem, Pair<Long, Long>> expireTime = state.getExpireTime();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(expireTime);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(expireTime);
            Pair pair = (Pair) objLIZ3;
            long jLongValue = ((Number) pair.getFirst()).longValue();
            long jCurrentTimeMillis = (jLongValue - System.currentTimeMillis()) - ((Number) pair.getSecond()).longValue();
            if (jLongValue == 0) {
                this.LJIILJJIL.setVisibility(8);
            } else {
                this.LJIILJJIL.setVisibility(0);
            }
            if (jCurrentTimeMillis < 0) {
                strLJJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119925);
            } else {
                long j = C21075617St.k.a;
                if (jCurrentTimeMillis < j) {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119927, Integer.valueOf((int) (jCurrentTimeMillis / C21075617St.j.a)));
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119926, Integer.valueOf((int) (jCurrentTimeMillis / j)));
                }
            }
            Intrinsics.checkNotNull(strLJJIIJ);
            this.LJIILJJIL.setText(strLJJIIJ);
        }
        InterfaceC21118517ds<GiftBuffCardItem, Boolean> showAnim = state.getShowAnim();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(showAnim);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showAnim);
            if (((Boolean) objLIZ4).booleanValue()) {
                Disposable disposable = this.LJIIZILJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJIILL, "translationX", C1621630sBy.LIZJ(-74.0f), C1621630sBy.LIZJ(171.0f));
                Ref.IntRef intRef = new Ref.IntRef();
                objectAnimatorOfFloat.setDuration(700L);
                objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                this.LJIILL.setVisibility(0);
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                this.LJIIZILJ = ObservableCompat.LIZ(0L, 500L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS229S0300000_6(intRef, this, objectAnimatorOfFloat, 15), 9));
                objectAnimatorOfFloat.start();
            }
        }
    }
}
