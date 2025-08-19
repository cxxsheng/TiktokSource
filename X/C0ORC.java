package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.roundcorner.ECPromotionTopTagLinearlayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ORC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ORC {
    public final ECHotAtmosphereView LIZ;
    public final View LIZIZ;
    public final Function2<C0ONW, ECHotAtmosphere, Unit> LIZJ;

    public final void LIZ(final C0ONW model, boolean z) {
        String str;
        Integer numValueOf;
        C0ONW c0onw;
        ECHotAtmosphere hotAtmosphere;
        Intrinsics.checkNotNullParameter(model, "model");
        final View view = this.LIZIZ;
        Integer numValueOf2 = null;
        if (model.LJII) {
            C0ONV c0onv = model.LIZ;
            ECPromotionAuctionInfo eCPromotionAuctionInfo = model.LJIIIIZZ;
            if (eCPromotionAuctionInfo != null) {
                hotAtmosphere = eCPromotionAuctionInfo.getHotAtmosphere();
            } else {
                hotAtmosphere = null;
            }
            c0onv.LJIIJ(hotAtmosphere);
        }
        if (Intrinsics.areEqual(model.LIZ.LJII(), Boolean.TRUE) && model.LIZ.LJ() != null) {
            String str2 = model.LIZLLL;
            Object tag = this.LIZ.getTag();
            if ((tag instanceof C0ONW) && (c0onw = (C0ONW) tag) != null) {
                str = c0onw.LIZLLL;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str2, str)) {
                this.LIZ.resetState();
            }
            this.LIZ.setVisibility(0);
            this.LIZ.setMaxWidth(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(116.0f)));
            this.LIZ.LJ(false, model.LJII, null);
            boolean z2 = true;
            if (!model.LJIIJJI.getHasShown()) {
                if (this.LIZ.getTag() == null) {
                    this.LIZ.setTag(model);
                    view.animate().alpha(0.0f).setDuration(120L).start();
                    this.LIZ.setAlpha(0.0f);
                    this.LIZ.animate().alpha(1.0f).setDuration(160L).setStartDelay(80L).setListener(new AnimatorListenerAdapter() { // from class: X.0ORG
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (ViewCompat.isAttachedToWindow(this.a.LIZ)) {
                                model.LJIIJJI.setHasShown(true);
                                C0ONW c0onw2 = model;
                                if (!c0onw2.LJII) {
                                    this.a.LIZJ.invoke(c0onw2, null);
                                }
                                this.a.LIZ.setVisibleToUser(true, true);
                            }
                        }
                    }).start();
                }
            } else {
                this.LIZ.setTag(model);
                this.LIZ.setVisibleToUser(true, false);
                view.animate().cancel();
                view.setAlpha(0.0f);
                this.LIZ.setAlpha(1.0f);
            }
            ECHotAtmosphere eCHotAtmosphereLJ = model.LIZ.LJ();
            if (eCHotAtmosphereLJ != null) {
                numValueOf = Integer.valueOf(eCHotAtmosphereLJ.getNumInt());
            } else {
                numValueOf = null;
            }
            ECHotAtmosphere eCHotAtmosphereLJ2 = model.LIZ.LJ();
            if (eCHotAtmosphereLJ2 != null) {
                numValueOf2 = Integer.valueOf(eCHotAtmosphereLJ2.type);
            }
            if (model.LJIIJJI.getLastNum() > 0 && model.LJIIJJI.getLastType() > 0 && model.LJIIJJI.getHasShown() && !z) {
                int lastNum = model.LJIIJJI.getLastNum();
                if (numValueOf != null) {
                    if (lastNum == numValueOf.intValue()) {
                        int lastType = model.LJIIJJI.getLastType();
                        if (numValueOf2 != null && lastType == numValueOf2.intValue()) {
                            z2 = false;
                        }
                    }
                    model.LJIIJJI.setLastNum(numValueOf.intValue());
                }
            } else if (numValueOf != null) {
                model.LJIIJJI.setLastNum(numValueOf.intValue());
            }
            if (numValueOf2 != null) {
                numValueOf2.intValue();
                model.LJIIJJI.setLastType(numValueOf2.intValue());
            }
            if (z2) {
                model.LJIIJJI.setFold(false);
            }
            ECHotAtmosphere eCHotAtmosphereLJ3 = model.LIZ.LJ();
            if (eCHotAtmosphereLJ3 != null) {
                this.LIZ.setHotAtmosphere(eCHotAtmosphereLJ3, z2, model.LJIIJJI.isFold());
            }
            this.LIZ.setCallback(new IHotAtmosphereViewCallback() { // from class: X.0ORE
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
                        this.LIZ.LIZ(model, false);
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
                    if (ViewCompat.isAttachedToWindow(this.LIZ.LIZ)) {
                        model.LJIIJJI.setFold(true);
                    }
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onSwitchType(ECHotAtmosphere eCHotAtmosphere) {
                    C0ONW c0onw2 = model;
                    if (!c0onw2.LJII) {
                        this.LIZ.LIZJ.invoke(c0onw2, eCHotAtmosphere);
                    }
                }
            });
            return;
        }
        view.setAlpha(1.0f);
        model.LJIIJJI.reset();
        this.LIZ.setCallback(null);
        this.LIZ.setTag(null);
        this.LIZ.setVisibility(4);
        this.LIZ.resetState();
    }

    public C0ORC(ECHotAtmosphereView hotAtmosphereView, ECPromotionTopTagLinearlayout topLeftContainer, Function2 onShowHotAtmosphere) {
        Intrinsics.checkNotNullParameter(hotAtmosphereView, "hotAtmosphereView");
        Intrinsics.checkNotNullParameter(topLeftContainer, "topLeftContainer");
        Intrinsics.checkNotNullParameter(onShowHotAtmosphere, "onShowHotAtmosphere");
        this.LIZ = hotAtmosphereView;
        this.LIZIZ = topLeftContainer;
        this.LIZJ = onShowHotAtmosphere;
    }
}
