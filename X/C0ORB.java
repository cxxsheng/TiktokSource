package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.roundcorner.ECPromotionTopTagLinearlayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ORB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ORB {
    public final ECHotAtmosphereView LIZ;
    public final View LIZIZ;
    public final Function2<C621580OJl, ECHotAtmosphere, Unit> LIZJ;

    public final void LIZ(final C621580OJl promotionParams, boolean z) {
        int numInt;
        int i;
        int i2;
        C0OP6 c0op6;
        ECHotAtmosphere hotAtmosphere;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        final View view = this.LIZIZ;
        final ECUIPromotion eCUIPromotion = promotionParams.a;
        String promotionId = null;
        if (eCUIPromotion.isAuction()) {
            ECPromotionAuctionInfo auctionInfo = eCUIPromotion.getAuctionInfo();
            if (auctionInfo != null) {
                hotAtmosphere = auctionInfo.getHotAtmosphere();
            } else {
                hotAtmosphere = null;
            }
            eCUIPromotion.setHotAtmosphere(hotAtmosphere);
        }
        if (eCUIPromotion.canShowHotAtmosphere() && eCUIPromotion.getHotAtmosphere() != null) {
            if (eCUIPromotion.hotAtmosphereState == null) {
                eCUIPromotion.hotAtmosphereState = new ECUIPromotion.HotAtmosphereState();
            }
            String promotionId2 = eCUIPromotion.getPromotionId();
            Object tag = this.LIZ.getTag();
            if ((tag instanceof ECUIPromotion) && (c0op6 = (C0OP6) tag) != null) {
                promotionId = c0op6.getPromotionId();
            }
            if (!Intrinsics.areEqual(promotionId2, promotionId)) {
                this.LIZ.resetState();
            }
            this.LIZ.setVisibility(0);
            this.LIZ.setMaxWidth(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(116.0f)));
            this.LIZ.LJ(false, eCUIPromotion.isAuction(), null);
            boolean z2 = true;
            if (!eCUIPromotion.hotAtmosphereState.hasShown) {
                if (this.LIZ.getTag() == null) {
                    this.LIZ.setTag(eCUIPromotion);
                    view.animate().alpha(0.0f).setDuration(120L).start();
                    this.LIZ.setAlpha(0.0f);
                    this.LIZ.animate().alpha(1.0f).setDuration(160L).setStartDelay(80L).setListener(new AnimatorListenerAdapter() { // from class: X.0ORF
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (ViewCompat.isAttachedToWindow(this.a.LIZ)) {
                                ECUIPromotion eCUIPromotion2 = eCUIPromotion;
                                eCUIPromotion2.hotAtmosphereState.hasShown = true;
                                if (!eCUIPromotion2.isAuction()) {
                                    this.a.LIZJ.invoke(promotionParams, null);
                                }
                                this.a.LIZ.setVisibleToUser(true, true);
                            }
                        }
                    }).start();
                }
            } else {
                this.LIZ.setTag(eCUIPromotion);
                this.LIZ.setVisibleToUser(true, false);
                view.animate().cancel();
                view.setAlpha(0.0f);
                this.LIZ.setAlpha(1.0f);
            }
            ECHotAtmosphere hotAtmosphere2 = eCUIPromotion.getHotAtmosphere();
            if (hotAtmosphere2 != null) {
                numInt = hotAtmosphere2.getNumInt();
            } else {
                numInt = 0;
            }
            ECHotAtmosphere hotAtmosphere3 = eCUIPromotion.getHotAtmosphere();
            if (hotAtmosphere3 != null) {
                i = hotAtmosphere3.type;
            } else {
                i = 0;
            }
            ECUIPromotion.HotAtmosphereState hotAtmosphereState = eCUIPromotion.hotAtmosphereState;
            int i3 = hotAtmosphereState.lastNum;
            if (i3 > 0 && (i2 = hotAtmosphereState.lastType) > 0 && hotAtmosphereState.hasShown && !z && i3 == numInt && i2 == i) {
                z2 = false;
            }
            hotAtmosphereState.lastNum = numInt;
            hotAtmosphereState.lastType = i;
            if (z2) {
                hotAtmosphereState.isFold = false;
            }
            ECHotAtmosphere hotAtmosphere4 = eCUIPromotion.getHotAtmosphere();
            if (hotAtmosphere4 != null) {
                this.LIZ.setHotAtmosphere(hotAtmosphere4, z2, eCUIPromotion.hotAtmosphereState.isFold);
            }
            this.LIZ.setCallback(new IHotAtmosphereViewCallback() { // from class: X.0ORD
                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void LIZ(ECHotAtmosphere eCHotAtmosphere) {
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onAtmosphereStartHide() {
                    view.animate().alpha(1.0f).setDuration(120L).start();
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onAttachedToWindow() {
                    if (this.LIZ.LIZ.getTag() == null) {
                        this.LIZ.LIZ(promotionParams, false);
                    }
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onDetachedFromWindow() {
                    this.LIZ.LIZ.setTag(null);
                    view.animate().cancel();
                    this.LIZ.LIZ.cancelAnimation();
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onFold() {
                    ECUIPromotion.HotAtmosphereState hotAtmosphereState2;
                    if (ViewCompat.isAttachedToWindow(this.LIZ.LIZ) && (hotAtmosphereState2 = eCUIPromotion.hotAtmosphereState) != null) {
                        hotAtmosphereState2.isFold = true;
                    }
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onSwitchType(ECHotAtmosphere eCHotAtmosphere) {
                    if (!eCUIPromotion.isAuction()) {
                        this.LIZ.LIZJ.invoke(promotionParams, eCHotAtmosphere);
                    }
                }
            });
            return;
        }
        view.setAlpha(1.0f);
        ECUIPromotion.HotAtmosphereState hotAtmosphereState2 = eCUIPromotion.hotAtmosphereState;
        if (hotAtmosphereState2 != null) {
            hotAtmosphereState2.reset();
        }
        this.LIZ.setCallback(null);
        this.LIZ.setTag(null);
        this.LIZ.setVisibility(4);
        this.LIZ.resetState();
    }

    public C0ORB(ECHotAtmosphereView hotAtmosphereView, ECPromotionTopTagLinearlayout topLeftContainer, Function2 onShowHotAtmosphere) {
        Intrinsics.checkNotNullParameter(hotAtmosphereView, "hotAtmosphereView");
        Intrinsics.checkNotNullParameter(topLeftContainer, "topLeftContainer");
        Intrinsics.checkNotNullParameter(onShowHotAtmosphere, "onShowHotAtmosphere");
        this.LIZ = hotAtmosphereView;
        this.LIZIZ = topLeftContainer;
        this.LIZJ = onShowHotAtmosphere;
    }
}
