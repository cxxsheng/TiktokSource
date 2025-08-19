package com.bytedance.android.livesdk.gift.platform.format.panel.viewholder;

import X.AbstractC1648400st9;
import X.AbstractC1652020syz;
import X.C040M;
import X.C1148650ft6;
import X.C1603160riB;
import X.C1621630sBy;
import X.C1640940sh7;
import X.C1641980sin;
import X.C1643530slI;
import X.C1644440sml;
import X.C1644670sn8;
import X.C1644680sn9;
import X.C1645650soi;
import X.C1646450sq0;
import X.C1647940ssP;
import X.C1648380st7;
import X.C1648450stE;
import X.C1648520stL;
import X.C1648840str;
import X.C1648870stu;
import X.C1649000su7;
import X.C1649330sue;
import X.C1649690svE;
import X.C1650110svu;
import X.C1650120svv;
import X.C1652000syx;
import X.C1652010syy;
import X.C1652340szV;
import X.C17O1;
import X.C180U;
import X.C180Y;
import X.C21075617St;
import X.C21198317qk;
import X.C21223317um;
import X.C2398081InT;
import X.C2398091InU;
import X.C658270Pl8;
import X.C774580UJx;
import X.C781420UeH;
import X.InterfaceC1458510nws;
import X.InterfaceC1634720sX5;
import X.InterfaceC1639050se4;
import X.InterfaceC1642330sjM;
import X.InterfaceC1651560syF;
import X.InterfaceC1702306eo;
import Y.ATListenerS638S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Vibrator;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IGiftTip;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.panel.viewholder.FormatGiftDialogViewHolder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class FormatGiftDialogViewHolder extends AbstractC1652020syz {
    public final C1603160riB A;
    public final CompositeDisposable B;
    public boolean C;
    public boolean D;
    public final C1644440sml E;
    public final Context f;
    public final int g;
    public final int h;
    public final C1647940ssP i;
    public final HSImageView j;
    public final HSImageView k;
    public final HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f6557m;
    public final Lazy n;
    public final GiftLabelTextView o;
    public final View p;
    public final GiftIconMaskView q;
    public final View r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final float f6558t;
    public int u;
    public boolean v;
    public Disposable w;
    public AbsPanel<?> x;
    public int y;
    public int z;

    @Override // X.AbstractC1652020syz
    public final C1603160riB j2() {
        return this.A;
    }

    @Override // X.AbstractC1652020syz
    public final GiftIconMaskView k2() {
        return this.q;
    }

    public final C1652000syx s2() {
        return (C1652000syx) this.n.getValue();
    }

    public final C1652010syy r2() {
        InterfaceC1702306eo<C180U> interfaceC1702306eoXl1;
        C180U value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoXl1 = giftContextLIZIZ.xl1()) != null && (value = interfaceC1702306eoXl1.getValue()) != null) {
            return value.Ig();
        }
        return null;
    }

    public final IImageModel q2() {
        T t2 = this.b.LJII;
        if (t2 instanceof IGift) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            return ((IGift) t2).getDynamicImgForSelected();
        }
        if (!(t2 instanceof IProp)) {
            return null;
        }
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
        IGift gift = ((IProp) t2).getGift();
        if (gift == null) {
            return null;
        }
        return gift.getDynamicImgForSelected();
    }

    public final void p2() {
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.i.Yk1()) {
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scaleX", 0.92f, 1.0f);
            PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleY", 0.92f, 1.0f);
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.c, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder.setInterpolator(interpolatorCreate);
            objectAnimatorOfPropertyValuesHolder.setDuration(100L);
            objectAnimatorOfPropertyValuesHolder.start();
        }
    }

    public final boolean t2() {
        this.p.setVisibility(8);
        IImageModel iImageModelQ2 = q2();
        if (iImageModelQ2 == null || !Lists.notEmpty(iImageModelQ2.getUrls())) {
            return false;
        }
        String str = iImageModelQ2.getUrls().get(0);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        HSImageView hSImageViewLIZIZ = s2().LIZIZ();
        if (hSImageViewLIZIZ != null) {
            hSImageViewLIZIZ.setController(abstractDraweeControllerBuild);
        }
        s2().LJIIJJI(new AnimatorListenerAdapter() { // from class: X.0szb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                HSImageView hSImageViewLIZIZ2;
                DraweeController controller;
                HSImageView hSImageViewLIZIZ3;
                DraweeController controller2;
                Animatable animatable;
                Intrinsics.checkNotNullParameter(animation, "animation");
                HSImageView hSImageViewLIZIZ4 = this.a.s2().LIZIZ();
                if (hSImageViewLIZIZ4 != null && hSImageViewLIZIZ4.getController() != null && (hSImageViewLIZIZ2 = this.a.s2().LIZIZ()) != null && (controller = hSImageViewLIZIZ2.getController()) != null && controller.getAnimatable() != null && (hSImageViewLIZIZ3 = this.a.s2().LIZIZ()) != null && (controller2 = hSImageViewLIZIZ3.getController()) != null && (animatable = controller2.getAnimatable()) != null) {
                    animatable.start();
                }
            }
        });
        return true;
    }

    public final void u2() {
        AbsPanel absPanel = this.b;
        if (absPanel != null && !absPanel.LJII() && this.s) {
            C1652010syy c1652010syyR2 = r2();
            if (c1652010syyR2 != null) {
                c1652010syyR2.LIZLLL();
            }
            C1652010syy c1652010syyR22 = r2();
            if (c1652010syyR22 != null) {
                c1652010syyR22.setVisibility(8);
            }
            AbsPanel mPanel = this.b;
            Intrinsics.checkNotNullExpressionValue(mPanel, "mPanel");
            C1644670sn8.LJFF(new C1650120svv(mPanel, AbsPanel.GiftPanelSelectType.NORMAL_SELECTED, false, false));
            T t2 = this.b.LJII;
            if (t2 instanceof IGift) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                AbstractC1652020syz.l2(((IGift) t2).getId());
            }
        }
    }

    @Override // X.C1652030sz0, X.C180T, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
    }

    @Override // X.C180T, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.A.LIZIZ();
        this.B.clear();
    }

    public final void x2(IGiftTip iGiftTip) {
        Spannable spannableJW = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iGiftTip.getDisplayText(), "");
        if (TextUtils.isEmpty(spannableJW)) {
            this.o.setVisibility(8);
            this.l.setVisibility(8);
        } else {
            this.o.setText(spannableJW);
            this.o.setVisibility(0);
        }
    }

    public final void z2(boolean z) {
        T t2 = this.b.LJII;
        if (t2 instanceof IGift) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            s2().LJFF(z, C1649690svE.LJ((IGift) t2));
        } else {
            s2().LJFF(z, false);
        }
        this.b.LJ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v2(View view) {
        InterfaceC1702306eo<C180U> interfaceC1702306eoXl1;
        C180U value;
        z2(false);
        if (C1648520stL.LJ() != null && (C1648520stL.LJ() instanceof C2398091InU)) {
            A2(AbsPanel.GiftPanelSelectType.IDLE);
            C1652010syy c1652010syyR2 = r2();
            if (c1652010syyR2 != null) {
                c1652010syyR2.LIZLLL();
            }
            C1652010syy c1652010syyR22 = r2();
            if (c1652010syyR22 != null) {
                c1652010syyR22.setVisibility(8);
            }
            C1644670sn8.LJFF(C1648450stE.LIZIZ);
        }
        u2();
        AbsPanel absPanel = this.b;
        if (absPanel instanceof AbstractC1648400st9) {
            Intrinsics.checkNotNull(absPanel, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            if (((AbstractC1648400st9) absPanel).LJIIL() && ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().isDiamondAvailable(1L) && !((Boolean) C1649330sue.LJJLJLI.getValue(null, C1649330sue.LIZ[69])).booleanValue() && this.C) {
                C1649330sue.LJJIII();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.p, iArr);
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1702306eoXl1 = giftContextLIZIZ.xl1()) != null && (value = interfaceC1702306eoXl1.getValue()) != null) {
                    value.Kg(iArr[0], iArr[1]);
                }
            }
        }
    }

    public final void A2(AbsPanel.GiftPanelSelectType type) {
        InterfaceC1458510nws interfaceC1458510nws;
        FormatRevenueInstanceScope scope;
        int pageType;
        int pageType2;
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        AnimatorSet animatorSet;
        GiftContext giftContextLIZIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        C1652010syy c1652010syyR2 = r2();
        if (c1652010syyR2 != null) {
            c1652010syyR2.LIZLLL();
        }
        C1652010syy c1652010syyR22 = r2();
        if (c1652010syyR22 != null) {
            c1652010syyR22.setVisibility(8);
        }
        if (type != AbsPanel.GiftPanelSelectType.IDLE && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null) {
            giftContextLIZIZ.dl1().setValue(Integer.valueOf(getLayoutPosition()));
        }
        LiveAccessibilityHelper.LIZJ(this.itemView, "", true, true);
        int i = C1652340szV.LIZ[type.ordinal()];
        boolean zT2 = false;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        s2().LJII(8);
                        C1652000syx c1652000syxS2 = s2();
                        if (c1652000syxS2.LIZLLL && (liveSendGiftAnimationView = c1652000syxS2.LJ) != null && (animatorSet = liveSendGiftAnimationView.n) != null) {
                            animatorSet.cancel();
                        }
                        this.p.setVisibility(0);
                        LiveAccessibilityHelper.LIZJ(this.itemView, "", false, true);
                        return;
                    }
                    if (s2().LIZJ() == 0) {
                        return;
                    }
                    s2().LJII(0);
                    this.p.setVisibility(8);
                    C1652010syy c1652010syyR23 = r2();
                    if (c1652010syyR23 == null) {
                        return;
                    }
                    c1652010syyR23.setVisibility(8);
                    return;
                }
                if (s2().LIZJ() != 0) {
                    s2().LJII(0);
                    if (!t2()) {
                        if (this.i.Yk1()) {
                            s2().LJIIIIZZ();
                        } else {
                            s2().LJIIIZ();
                        }
                        this.p.setVisibility(8);
                    }
                }
                if (this.z != 0) {
                    return;
                }
                IGiftPage iGiftPageLIZLLL = C1648520stL.LIZLLL();
                if (iGiftPageLIZLLL != null) {
                    pageType2 = iGiftPageLIZLLL.getPageType();
                } else {
                    pageType2 = 1;
                }
                T t2 = this.b.LJII;
                int layoutPosition = getLayoutPosition();
                DataCenter dataCenter = this.i.a;
                IBaseUser iBaseUserLJIIL = C1648520stL.LJIIL();
                AbsPanel.GiftPanelIconSource giftPanelIconSource = this.b.LJFF;
                Intrinsics.checkNotNullExpressionValue(giftPanelIconSource, "getGiftPanelIconSource(...)");
                C1645650soi.LJIJI(t2, pageType2, layoutPosition, dataCenter, iBaseUserLJIIL, giftPanelIconSource, this.b.LIZJ, i2());
                this.z++;
                return;
            }
            if (s2().LIZJ() != 0) {
                s2().LJII(0);
                if (!t2()) {
                    s2().LJIIIZ();
                    this.p.setVisibility(8);
                }
            }
            if (!this.b.LJII() || this.y != 0 || this.z != 0) {
                return;
            }
            IGiftPage iGiftPageLIZLLL2 = C1648520stL.LIZLLL();
            if (iGiftPageLIZLLL2 != null) {
                pageType = iGiftPageLIZLLL2.getPageType();
            } else {
                pageType = 1;
            }
            T t3 = this.b.LJII;
            int layoutPosition2 = getLayoutPosition();
            DataCenter dataCenter2 = this.i.a;
            IBaseUser iBaseUserLJIIL2 = C1648520stL.LJIIL();
            AbsPanel.GiftPanelIconSource giftPanelIconSource2 = this.b.LJFF;
            Intrinsics.checkNotNullExpressionValue(giftPanelIconSource2, "getGiftPanelIconSource(...)");
            C1645650soi.LJIJI(t3, pageType, layoutPosition2, dataCenter2, iBaseUserLJIIL2, giftPanelIconSource2, this.b.LIZJ, i2());
            this.y++;
            return;
        }
        AbsPanel absPanel = this.b;
        absPanel.getClass();
        absPanel.LIZLLL = AbsPanel.GiftPanelSelectType.JUST_SELECTED;
        if (s2().LIZJ() != 0) {
            s2().LJII(0);
            zT2 = t2();
            if (!zT2) {
                s2().LJIIJ();
                this.p.setVisibility(8);
            }
            z2(this.b.LJ);
            C1652010syy c1652010syyR24 = r2();
            if (c1652010syyR24 != null) {
                c1652010syyR24.setVisibility(8);
            }
            AbsPanel mPanel = this.b;
            Intrinsics.checkNotNullExpressionValue(mPanel, "mPanel");
            C1644670sn8.LJFF(new C1649000su7(mPanel));
        }
        if (this.b == null) {
            return;
        }
        ScopeManager scopeManager = ScopeManager.LIZ;
        InterfaceC1634720sX5 interfaceC1634720sX5 = C1640940sh7.LIZ;
        IRoom iRoomK6 = null;
        if (interfaceC1634720sX5 != null && (scope = interfaceC1634720sX5.getScope()) != null) {
            scopeManager.getClass();
            interfaceC1458510nws = (InterfaceC1458510nws) ScopeManager.LJFF(scope, InterfaceC1642330sjM.class);
        } else {
            interfaceC1458510nws = null;
        }
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) interfaceC1458510nws;
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        }
        T t4 = this.b.LJII;
        int layoutPosition3 = getLayoutPosition();
        DataCenter dataCenter3 = this.i.a;
        IBaseUser iBaseUserLJIIL3 = C1648520stL.LJIIL();
        AbsPanel.GiftPanelIconSource giftPanelIconSource3 = this.b.LJFF;
        Intrinsics.checkNotNullExpressionValue(giftPanelIconSource3, "getGiftPanelIconSource(...)");
        C1645650soi.LJJIIJ(iRoomK6, t4, layoutPosition3, dataCenter3, iBaseUserLJIIL3, zT2, giftPanelIconSource3, this.b.LIZJ, i2());
    }

    @Override // X.C1652030sz0, X.C180T
    public final void h2(AbsPanel<?> absPanel) {
        long diamondCount;
        String strLJJIII;
        String strRelease;
        boolean zLJ;
        IImageModel selectedImage;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IEpisodeExtraInfo episodeExtra;
        IVSGiftPanel vSGiftPanel;
        AbsPanel absPanel2;
        C1643530slI c1643530slI;
        InterfaceC1702306eo<Map<Long, C1643530slI>> interfaceC1702306eoLl1;
        Map<Long, C1643530slI> value;
        Intrinsics.checkNotNullParameter(absPanel, "absPanel");
        super.h2(absPanel);
        this.x = absPanel;
        T t2 = absPanel.LJII;
        if ((t2 instanceof IGift) && this.D) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            IGift iGift = (IGift) t2;
            long id = iGift.getId();
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ == null || (interfaceC1702306eoLl1 = giftContextLIZIZ.ll1()) == null || (value = interfaceC1702306eoLl1.getValue()) == null || (c1643530slI = value.get(Long.valueOf(id))) == null) {
                c1643530slI = new C1643530slI(null);
            }
            IGiftTip iGiftTip = c1643530slI.LIZ;
            if (iGiftTip == null) {
                this.o.setVisibility(8);
                this.l.setVisibility(8);
            } else {
                this.o.setPadding(C1621630sBy.LIZJ(5.0f), 0, C1621630sBy.LIZJ(5.0f), 0);
                if (iGift.getGiftEndingTime() > 0) {
                    GiftLabelTextView giftLabelTextView = this.o;
                    long giftEndingTime = iGift.getGiftEndingTime();
                    C21075617St c21075617St = C21075617St.h;
                    this.s = giftLabelTextView.LJJ(giftEndingTime * c21075617St.a, iGift.getNowTimeDiffSeconds() * c21075617St.a, new ALambdaS868S0100000_37(this, 32));
                    this.o.setVisibility(0);
                } else if (iGiftTip.getPrefixImage() != null) {
                    if (iGiftTip.getPrefixImage() != null) {
                        LiveImageUtils.LJIJJLI(this.l, iGiftTip.getPrefixImage(), R.drawable.__res_0x7f086941);
                        this.o.setPadding(C1621630sBy.LIZJ(19.0f), 0, C1621630sBy.LIZJ(5.0f), 0);
                        this.o.setVisibility(0);
                        this.l.setVisibility(0);
                    } else {
                        this.l.setVisibility(8);
                        this.o.setVisibility(8);
                    }
                    x2(iGiftTip);
                } else if (iGiftTip.getDisplayText() != null) {
                    x2(iGiftTip);
                } else {
                    this.o.setVisibility(8);
                }
                if (!TextUtils.isEmpty(iGiftTip.getBackgroundColor())) {
                    Drawable background = this.o.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    try {
                        ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(iGiftTip.getBackgroundColor()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.vie.FormatGiftDialogViewHolder", "initGiftLabel", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        } else {
            this.o.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        if (!GiftUtilsKt.LJIILLIIL() && (absPanel2 = this.b) != null) {
            T t3 = absPanel2.LJII;
            if (t3 instanceof IGift) {
                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                this.r.setVisibility(8);
            }
        }
        if (this.b.LIZIZ() != null) {
            this.k.setVisibility(0);
            ImageLoader.LJII(this.k, this.b.LIZIZ(), this.k.getWidth(), this.k.getHeight(), new ImageLoadListener() { // from class: X.0ZLv
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel, Exception exc) {
                    this.LIZ.k.setVisibility(8);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.k.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.k, layoutParams);
                    this.LIZ.k.setVisibility(0);
                }
            });
        } else {
            this.k.setVisibility(8);
        }
        AbsPanel absPanel3 = this.b;
        if (absPanel3 instanceof AbstractC1648400st9) {
            Intrinsics.checkNotNull(absPanel3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            diamondCount = ((AbstractC1648400st9) absPanel3).LJIIIZ();
        } else {
            T t4 = absPanel3.LJII;
            if (t4 instanceof IGift) {
                Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                diamondCount = ((IGift) t4).getDiamondCount();
            } else {
                diamondCount = 0;
            }
        }
        if (diamondCount > 0) {
            C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
            GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
            Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
            DiamondConfig diamondConfig = (DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
            if (this.b.LJII instanceof IGift) {
                InterfaceC1651560syF interfaceC1651560syF = (InterfaceC1651560syF) C1644670sn8.LIZ().LIZLLL(InterfaceC1651560syF.class);
                Intrinsics.checkNotNull(this.b.LJII, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                interfaceC1651560syF.LJIIJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(diamondCount);
            sb.append(' ');
            sb.append(diamondConfig.LIZIZ);
            strLJJIII = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(diamondCount);
            sb2.append(' ');
            sb2.append(diamondConfig.LIZIZ);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a156);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            strRelease = strLJJIII;
        }
        this.f6557m.setText(strLJJIII);
        this.f6557m.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f52));
        this.f6557m.requestLayout();
        IImageModel iImageModelQ2 = q2();
        if (iImageModelQ2 == null || !iImageModelQ2.isValid()) {
            AbsPanel<?> absPanel4 = this.x;
            if (absPanel4 != null) {
                iImageModelQ2 = absPanel4.LIZLLL();
            } else {
                iImageModelQ2 = null;
            }
        }
        T t5 = this.b.LJII;
        if (t5 instanceof IGift) {
            Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            zLJ = C1649690svE.LJ((IGift) t5);
        } else {
            zLJ = false;
        }
        C1652000syx c1652000syxS2 = s2();
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061f51);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11af16);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c1652000syxS2.LIZ(iLJ, 0, iImageModelQ2, null, strRelease, strLJJIII2, zLJ);
        if (this.b.LJ() != null) {
            this.j.setVisibility(0);
            ImageLoader.LJII(this.j, this.b.LJ(), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd6), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd5), new ImageLoadListener() { // from class: X.0ZLw
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                    ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    if (i != 0 && i2 != 0) {
                        ViewGroup.LayoutParams layoutParams = this.LIZ.j.getLayoutParams();
                        FormatGiftDialogViewHolder formatGiftDialogViewHolder = this.LIZ;
                        layoutParams.width = (int) (i * (formatGiftDialogViewHolder.f6558t / i2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatGiftDialogViewHolder.j, layoutParams);
                    }
                }
            });
        } else {
            this.j.setVisibility(8);
        }
        T t6 = absPanel.LJII;
        if (t6 instanceof IGift) {
            Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            IGift iGift2 = (IGift) t6;
            IGift iGiftLIZIZ = C1650110svu.LIZIZ(Long.valueOf(iGift2.getId()));
            if (iGiftLIZIZ != null) {
                ImageUtil.LJ(this.c, iGiftLIZIZ.getImage(), 0);
                this.d.setText(iGiftLIZIZ.getName());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("show gift id: ");
                sb3.append(iGift2.getId());
                sb3.append(" relatedid: ");
                sb3.append(iGiftLIZIZ.getId());
                C21223317um.LIZLLL("CustomSpecialGiftEffects", StringBuilderCache.release(sb3));
            }
        }
        AbsPanel.GiftPanelSelectType giftPanelSelectType = this.b.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(giftPanelSelectType, "getSelectType(...)");
        A2(giftPanelSelectType);
        if (absPanel instanceof C1648840str) {
            C1652010syy c1652010syyR2 = r2();
            if (c1652010syyR2 != null) {
                c1652010syyR2.setGiftId(absPanel.LIZJ());
            }
            C1652010syy c1652010syyR22 = r2();
            if (c1652010syyR22 != null) {
                c1652010syyR22.setPropId(-1L);
            }
        } else {
            T t7 = absPanel.LJII;
            if (t7 instanceof IProp) {
                Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                IProp iProp = (IProp) t7;
                if (iProp.getGift() != null) {
                    C1652010syy c1652010syyR23 = r2();
                    if (c1652010syyR23 != null) {
                        c1652010syyR23.setGiftId(iProp.getGift().getId());
                    }
                    C1652010syy c1652010syyR24 = r2();
                    if (c1652010syyR24 != null) {
                        c1652010syyR24.setPropId(iProp.getId());
                    }
                }
            }
        }
        C1652010syy c1652010syyR25 = r2();
        if (c1652010syyR25 != null) {
            c1652010syyR25.setPanel(absPanel);
        }
        C1652010syy c1652010syyR26 = r2();
        if (c1652010syyR26 != null) {
            c1652010syyR26.LJ();
        }
        IRoom room = ((C17O1) C658270Pl8.LIZ(C17O1.class)).getRoom();
        if (room != null && (episodeExtra = room.getEpisodeExtra()) != null && (vSGiftPanel = episodeExtra.getVSGiftPanel()) != null) {
            selectedImage = vSGiftPanel.getSelectedImage();
        } else {
            selectedImage = null;
        }
        if (selectedImage != null && selectedImage.isValid() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a_x_res_0x7f0a0c61)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(0);
        }
        C1652000syx c1652000syxS22 = s2();
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861df);
        Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
        c1652000syxS22.getClass();
        if (c1652000syxS22.LIZLLL) {
            LiveSendGiftAnimationView liveSendGiftAnimationView = c1652000syxS22.LJ;
            if (liveSendGiftAnimationView != null) {
                liveSendGiftAnimationView.setPanelBackground(drawableLJIIJJI);
            }
        } else {
            c1652000syxS22.LJIILL = drawableLJIIJJI;
        }
        C1652000syx c1652000syxS23 = s2();
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867eb);
        Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI2, "getDrawable(...)");
        c1652000syxS23.getClass();
        if (c1652000syxS23.LIZLLL) {
            LiveSendGiftAnimationView liveSendGiftAnimationView2 = c1652000syxS23.LJ;
            if (liveSendGiftAnimationView2 != null) {
                liveSendGiftAnimationView2.setPanelTopBackground(drawableLJIIJJI2);
            }
        } else {
            c1652000syxS23.LJIILLIIL = drawableLJIIJJI2;
        }
        C1652000syx c1652000syxS24 = s2();
        if (c1652000syxS24.LIZLLL && c1652000syxS24.LJIIZILJ) {
            LiveSendGiftAnimationView liveSendGiftAnimationView3 = c1652000syxS24.LJ;
            if (liveSendGiftAnimationView3 != null) {
                liveSendGiftAnimationView3.k.setVisibility(8);
            }
        } else {
            c1652000syxS24.LJIIZILJ = true;
        }
        this.E.LIZIZ = absPanel.LJFF();
        this.E.LIZ = absPanel.LIZLLL();
        View view = this.itemView;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absPanel.LJFF());
        sb4.append(", ");
        sb4.append((Object) this.f6557m.getText());
        LiveAccessibilityHelper.LIZJ(view, StringBuilderCache.release(sb4), absPanel.LJII(), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatGiftDialogViewHolder(View itemView, C1647940ssP viewModel, Context context) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f = context;
        this.g = LivePhotoEditExperiments.DEFAULT;
        this.h = 20;
        this.i = viewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ooz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f5j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f43);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f6557m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(itemView, 86));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.o = (GiftLabelTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.emv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.q = giftIconMaskView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.s = true;
        this.v = true;
        this.B = new CompositeDisposable();
        this.C = true;
        this.D = true;
        this.E = new C1644440sml(null, null, 7);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS638S0100000_32(this, 4));
        this.f6558t = UIUtils.dip2Px(itemView.getContext(), 13.0f);
        HSImageView mGiftIconIv = this.c;
        Intrinsics.checkNotNullExpressionValue(mGiftIconIv, "mGiftIconIv");
        this.A = new C1603160riB(giftIconMaskView, mGiftIconIv);
    }

    public final void o2(int i, int i2, final View view) {
        boolean z;
        boolean z2;
        AbsPanel<?> absPanelLIZIZ;
        boolean z3;
        DataCenter dataCenter = null;
        Object systemService = null;
        DataCenter dataCenter2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && C1641980sin.LIZ(C1648520stL.LJIIL().getIdString(), null)) {
                        C21198317qk.LIZ(R.string.__res_0x7f1190ed, 0);
                        C1148650ft6.LIZ();
                        return;
                    }
                    return;
                }
                z2(false);
                if (C1641980sin.LIZ(C1648520stL.LJIIL().getIdString(), null)) {
                    C21198317qk.LIZ(R.string.__res_0x7f1190ed, 0);
                    C1148650ft6.LIZ();
                    return;
                }
                Context context = this.f;
                if (context != null) {
                    systemService = context.getSystemService("vibrator");
                }
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                ((Vibrator) systemService).vibrate(50L);
                C1647940ssP c1647940ssP = this.i;
                IBaseUser iBaseUserLJIIL = C1648520stL.LJIIL();
                c1647940ssP.getClass();
                if (!C1647940ssP.Zk1(iBaseUserLJIIL)) {
                    return;
                }
                AbsPanel<?> absPanelLIZIZ2 = C1648520stL.LIZIZ();
                if (absPanelLIZIZ2 != null) {
                    T t2 = absPanelLIZIZ2.LJII;
                    if (t2 instanceof IGift) {
                        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                        IGift iGift = (IGift) t2;
                        IGift iGiftLIZIZ = C1650110svu.LIZIZ(Long.valueOf(iGift.getId()));
                        if (iGiftLIZIZ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("send gift id: ");
                            sb.append(iGift.getId());
                            sb.append(" relatedid: ");
                            sb.append(iGiftLIZIZ.getId());
                            C21223317um.LIZLLL("CustomSpecialGiftEffects", StringBuilderCache.release(sb));
                            C1648380st7 c1648380st7LJFF = C1648520stL.LJFF();
                            if (c1648380st7LJFF != null && (absPanelLIZIZ = c1648380st7LJFF.g.LIZIZ().LIZIZ()) != null) {
                                IBaseUser iBaseUserLJIIL2 = C1648520stL.LJIIL();
                                if (i2 == 1) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                C1644670sn8.LJFF(new C1648870stu(absPanelLIZIZ, 1, 4, iBaseUserLJIIL2, 0, z3, this.E));
                            }
                        } else {
                            IBaseUser iBaseUserLJIIL3 = C1648520stL.LJIIL();
                            if (C1648520stL.LJ() instanceof C2398081InT) {
                                C1648520stL.LJ();
                            }
                            if (i2 == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            C1644670sn8.LJFF(new C1648870stu(absPanelLIZIZ2, 1, 4, iBaseUserLJIIL3, 0, z2, this.E));
                        }
                    } else {
                        IBaseUser iBaseUserLJIIL4 = C1648520stL.LJIIL();
                        if (C1648520stL.LJ() instanceof C2398081InT) {
                            C1648520stL.LJ();
                        }
                        if (i2 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C1644670sn8.LJFF(new C1648870stu(absPanelLIZIZ2, 1, 4, iBaseUserLJIIL4, 0, z, this.E));
                    }
                }
                C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                C1645650soi.LJIIJ();
                return;
            }
            v2(view);
            return;
        }
        if (!this.C) {
            return;
        }
        AbsPanel absPanel = this.b;
        if (absPanel instanceof AbstractC1648400st9) {
            Intrinsics.checkNotNull(absPanel, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            if (((AbstractC1648400st9) absPanel).LJIIL()) {
                z2(true);
                C1649330sue.LJJIII();
                C1649330sue.LJJLL.setValue(null, C1649330sue.LIZ[70], Boolean.TRUE);
                u2();
                AbsPanel mPanel = this.b;
                Intrinsics.checkNotNullExpressionValue(mPanel, "mPanel");
                C1644670sn8.LJFF(new C180Y(mPanel));
                C1645650soi.LJJJJJL(getLayoutPosition(), this.b.LIZJ());
                long jLIZJ = this.b.LIZJ();
                C1648380st7 c1648380st7LJFF2 = C1648520stL.LJFF();
                if (c1648380st7LJFF2 != null) {
                    dataCenter2 = c1648380st7LJFF2.e;
                }
                C1645650soi.LJJIFFI(jLIZJ, dataCenter2, "bunching_panel");
                return;
            }
        }
        C21198317qk.LIZIZ(C1646450sq0.LJIJ(), 0);
        z2(false);
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this.itemView, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -20.0f), Keyframe.ofFloat(0.26f, 20.0f), Keyframe.ofFloat(0.42f, -20.0f), Keyframe.ofFloat(0.58f, 20.0f), Keyframe.ofFloat(0.74f, -20.0f), Keyframe.ofFloat(0.9f, 20.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        TimonTransmit.android_animation_Animator_addListener(duration, new C040M() { // from class: X.0zUI
            public DelegateAnimatorListener _d_p;

            @Override // X.C040M, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.v2(view);
            }
        });
        duration.start();
        long jLIZJ2 = this.b.LIZJ();
        C1648380st7 c1648380st7LJFF3 = C1648520stL.LJFF();
        if (c1648380st7LJFF3 != null) {
            dataCenter = c1648380st7LJFF3.e;
        }
        C1645650soi.LJJIFFI(jLIZJ2, dataCenter, "toast");
    }

    public final boolean w2(final View view, MotionEvent motionEvent, int i, final int i2, final int i3) {
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (this.i.Yk1()) {
                PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.92f);
                PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.92f);
                Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.c, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                objectAnimatorOfPropertyValuesHolder.setInterpolator(interpolatorCreate);
                objectAnimatorOfPropertyValuesHolder.setDuration(100L);
                objectAnimatorOfPropertyValuesHolder.start();
            }
            this.v = false;
            this.u = 0;
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long j = this.h;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            ObservableCompat.LIZ(j, j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: X.0szX
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.p2();
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.p2();
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.w = d;
                }

                @Override // io.reactivex.Observer
                public final void onNext(Long l) {
                    l.longValue();
                    FormatGiftDialogViewHolder formatGiftDialogViewHolder = this.a;
                    int i4 = formatGiftDialogViewHolder.u + formatGiftDialogViewHolder.h;
                    formatGiftDialogViewHolder.u = i4;
                    if (i4 >= formatGiftDialogViewHolder.g) {
                        formatGiftDialogViewHolder.o2(i2, i3, view);
                        this.a.p2();
                    }
                }
            });
            return true;
        }
        if (this.v) {
            return false;
        }
        if (motionEvent.getAction() == 2 && this.u >= this.g) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < 0.0f || x > view.getWidth() || y < 0.0f || y > view.getHeight()) {
                this.v = true;
                p2();
                return true;
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.u >= this.g) {
                return true;
            }
            if (motionEvent.getAction() != 3) {
                o2(i, i3, view);
            }
            this.v = true;
            p2();
        }
        return false;
    }
}
