package com.bytedance.android.livesdk.gift.vs.panel.viewholder;

import X.AbstractC1648400st9;
import X.AbstractC1652020syz;
import X.C1486800ogV;
import X.C15979067i;
import X.C1603160riB;
import X.C1621630sBy;
import X.C1643530slI;
import X.C1644440sml;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1647940ssP;
import X.C1648290ssy;
import X.C1648450stE;
import X.C1648840str;
import X.C1649000su7;
import X.C1649330sue;
import X.C1649690svE;
import X.C1650110svu;
import X.C1650120svv;
import X.C1652000syx;
import X.C1652010syy;
import X.C1652350szW;
import X.C17O1;
import X.C180U;
import X.C21075617St;
import X.C21223317um;
import X.C2398081InT;
import X.C2398091InU;
import X.C658270Pl8;
import X.C774580UJx;
import X.C781420UeH;
import X.InterfaceC15980067j;
import X.InterfaceC1639050se4;
import X.InterfaceC1642330sjM;
import X.InterfaceC1651560syF;
import X.InterfaceC1702306eo;
import Y.AConsumerS109S0100000_22;
import Y.ATListenerS638S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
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
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IGiftTip;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboProgressAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.RoundWaveAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.vs.panel.viewholder.VSGiftDialogViewHolder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSGiftDialogViewHolder extends AbstractC1652020syz {
    public final CompositeDisposable A;
    public boolean B;
    public boolean C;
    public final C1644440sml D;
    public final int f;
    public final int g;
    public final C1647940ssP h;
    public final HSImageView i;
    public final HSImageView j;
    public final HSImageView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6560m;
    public final GiftLabelTextView n;
    public final View o;
    public final GiftIconMaskView p;
    public final View q;
    public boolean r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public int f6561t;
    public boolean u;
    public Disposable v;
    public AbsPanel<?> w;
    public int x;
    public int y;
    public final C1603160riB z;

    @Override // X.AbstractC1652020syz
    public final C1603160riB j2() {
        return this.z;
    }

    @Override // X.AbstractC1652020syz
    public final GiftIconMaskView k2() {
        return this.p;
    }

    public final C1652000syx t2() {
        return (C1652000syx) this.f6560m.getValue();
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

    public final IImageModel s2() {
        IEpisodeExtraInfo episodeExtra;
        IVSGiftPanel vSGiftPanel;
        IRoom room = ((C17O1) C658270Pl8.LIZ(C17O1.class)).getRoom();
        if (room == null || (episodeExtra = room.getEpisodeExtra()) == null || (vSGiftPanel = episodeExtra.getVSGiftPanel()) == null) {
            return null;
        }
        return vSGiftPanel.getSelectedImage();
    }

    public final boolean v2() {
        AbsPanel absPanel = this.b;
        if (absPanel instanceof AbstractC1648400st9) {
            Intrinsics.checkNotNull(absPanel, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            if (((AbstractC1648400st9) absPanel).LJIILIIL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void z2() {
        C1652010syy c1652010syyR2 = r2();
        if (c1652010syyR2 != null) {
            c1652010syyR2.setVisibility(8);
        }
        AbsPanel mPanel = this.b;
        Intrinsics.checkNotNullExpressionValue(mPanel, "mPanel");
        C1644670sn8.LJFF(new C1649000su7(mPanel));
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
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.h.Yk1()) {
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

    public final boolean u2() {
        this.o.setVisibility(8);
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
        HSImageView hSImageViewLIZIZ = t2().LIZIZ();
        if (hSImageViewLIZIZ != null) {
            hSImageViewLIZIZ.setController(abstractDraweeControllerBuild);
        }
        t2().LJIIJJI(new AnimatorListenerAdapter() { // from class: X.0szc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                HSImageView hSImageViewLIZIZ2;
                DraweeController controller;
                HSImageView hSImageViewLIZIZ3;
                DraweeController controller2;
                Animatable animatable;
                Intrinsics.checkNotNullParameter(animation, "animation");
                HSImageView hSImageViewLIZIZ4 = this.a.t2().LIZIZ();
                if (hSImageViewLIZIZ4 != null && hSImageViewLIZIZ4.getController() != null && (hSImageViewLIZIZ2 = this.a.t2().LIZIZ()) != null && (controller = hSImageViewLIZIZ2.getController()) != null && controller.getAnimatable() != null && (hSImageViewLIZIZ3 = this.a.t2().LIZIZ()) != null && (controller2 = hSImageViewLIZIZ3.getController()) != null && (animatable = controller2.getAnimatable()) != null) {
                    animatable.start();
                }
            }
        });
        return true;
    }

    public final void w2() {
        AbsPanel absPanel = this.b;
        if (absPanel != null && !absPanel.LJII() && this.r) {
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
        this.z.LIZIZ();
        this.A.clear();
    }

    public final void C2(IGiftTip iGiftTip) {
        Spannable spannableJW = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iGiftTip.getDisplayText(), "");
        if (TextUtils.isEmpty(spannableJW)) {
            this.n.setVisibility(8);
            this.k.setVisibility(8);
        } else {
            this.n.setText(spannableJW);
            this.n.setVisibility(0);
        }
    }

    public final void D2(boolean z) {
        T t2 = this.b.LJII;
        if (t2 instanceof IGift) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            t2().LJFF(z, C1649690svE.LJ((IGift) t2));
        } else {
            t2().LJFF(z, false);
        }
        this.b.LJ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(View view) {
        InterfaceC1702306eo<C180U> interfaceC1702306eoXl1;
        C180U value;
        D2(false);
        if (C1648290ssy.LJIIIIZZ() != null && (C1648290ssy.LJIIIIZZ() instanceof C2398091InU)) {
            F2(AbsPanel.GiftPanelSelectType.IDLE);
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
        w2();
        AbsPanel absPanel = this.b;
        if (absPanel instanceof AbstractC1648400st9) {
            Intrinsics.checkNotNull(absPanel, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            if (((AbstractC1648400st9) absPanel).LJIIL() && ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().isDiamondAvailable(1L) && !((Boolean) C1649330sue.LJJLJLI.getValue(null, C1649330sue.LIZ[69])).booleanValue() && this.B) {
                C1649330sue.LJJIII();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.o, iArr);
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1702306eoXl1 = giftContextLIZIZ.xl1()) != null && (value = interfaceC1702306eoXl1.getValue()) != null) {
                    value.Kg(iArr[0], iArr[1]);
                }
            }
        }
    }

    public final void F2(AbsPanel.GiftPanelSelectType type) {
        IRoom iRoomK6;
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
        int i = C1652350szW.LIZ[type.ordinal()];
        boolean zU2 = false;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        t2().LJII(8);
                        C1652000syx c1652000syxT2 = t2();
                        if (c1652000syxT2.LIZLLL && (liveSendGiftAnimationView = c1652000syxT2.LJ) != null && (animatorSet = liveSendGiftAnimationView.n) != null) {
                            animatorSet.cancel();
                        }
                        this.o.setVisibility(0);
                        LiveAccessibilityHelper.LIZJ(this.itemView, "", false, true);
                        return;
                    }
                    if (t2().LIZJ() == 0) {
                        return;
                    }
                    t2().LJII(0);
                    this.o.setVisibility(8);
                    C1652010syy c1652010syyR23 = r2();
                    if (c1652010syyR23 == null) {
                        return;
                    }
                    c1652010syyR23.setVisibility(8);
                    return;
                }
                if (t2().LIZJ() != 0) {
                    t2().LJII(0);
                    if (!u2()) {
                        if (this.h.Yk1()) {
                            t2().LJIIIIZZ();
                        } else {
                            t2().LJIIIZ();
                        }
                        this.o.setVisibility(8);
                    }
                }
                if (this.y != 0) {
                    return;
                }
                IGiftPage iGiftPageLJI = C1648290ssy.LJI();
                if (iGiftPageLJI != null) {
                    pageType2 = iGiftPageLJI.getPageType();
                } else {
                    pageType2 = 1;
                }
                T t2 = this.b.LJII;
                int layoutPosition = getLayoutPosition();
                DataCenter dataCenter = this.h.a;
                IBaseUser iBaseUserLJIIZILJ = C1648290ssy.LJIIZILJ();
                AbsPanel.GiftPanelIconSource giftPanelIconSource = this.b.LJFF;
                Intrinsics.checkNotNullExpressionValue(giftPanelIconSource, "getGiftPanelIconSource(...)");
                C1645650soi.LJIJI(t2, pageType2, layoutPosition, dataCenter, iBaseUserLJIIZILJ, giftPanelIconSource, this.b.LIZJ, i2());
                this.y++;
                return;
            }
            if (t2().LIZJ() != 0) {
                t2().LJII(0);
                if (!u2()) {
                    t2().LJIIIZ();
                    this.o.setVisibility(8);
                }
            }
            if (!this.b.LJII() || this.x != 0 || this.y != 0) {
                return;
            }
            IGiftPage iGiftPageLJI2 = C1648290ssy.LJI();
            if (iGiftPageLJI2 != null) {
                pageType = iGiftPageLJI2.getPageType();
            } else {
                pageType = 1;
            }
            T t3 = this.b.LJII;
            int layoutPosition2 = getLayoutPosition();
            DataCenter dataCenter2 = this.h.a;
            IBaseUser iBaseUserLJIIZILJ2 = C1648290ssy.LJIIZILJ();
            AbsPanel.GiftPanelIconSource giftPanelIconSource2 = this.b.LJFF;
            Intrinsics.checkNotNullExpressionValue(giftPanelIconSource2, "getGiftPanelIconSource(...)");
            C1645650soi.LJIJI(t3, pageType, layoutPosition2, dataCenter2, iBaseUserLJIIZILJ2, giftPanelIconSource2, this.b.LIZJ, i2());
            this.x++;
            return;
        }
        AbsPanel absPanel = this.b;
        absPanel.getClass();
        absPanel.LIZLLL = AbsPanel.GiftPanelSelectType.JUST_SELECTED;
        if (t2().LIZJ() != 0) {
            t2().LJII(0);
            zU2 = u2();
            if (!zU2) {
                t2().LJIIJ();
                this.o.setVisibility(8);
            }
            D2(this.b.LJ);
            z2();
        }
        if (this.b == null) {
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        } else {
            iRoomK6 = null;
        }
        T t4 = this.b.LJII;
        int layoutPosition3 = getLayoutPosition();
        DataCenter dataCenter3 = this.h.a;
        IBaseUser iBaseUserLJIIZILJ3 = C1648290ssy.LJIIZILJ();
        AbsPanel.GiftPanelIconSource giftPanelIconSource3 = this.b.LJFF;
        Intrinsics.checkNotNullExpressionValue(giftPanelIconSource3, "getGiftPanelIconSource(...)");
        C1645650soi.LJJIIJ(iRoomK6, t4, layoutPosition3, dataCenter3, iBaseUserLJIIZILJ3, zU2, giftPanelIconSource3, this.b.LIZJ, i2());
    }

    @Override // X.C1652030sz0, X.C180T
    public final void h2(AbsPanel<?> absPanel) {
        long diamondCount;
        String strLJJIII;
        String strRelease;
        boolean zLJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1652010syy c1652010syyR2;
        AbsPanel absPanel2;
        boolean z;
        int i;
        C1643530slI c1643530slI;
        InterfaceC1702306eo<Map<Long, C1643530slI>> interfaceC1702306eoLl1;
        Map<Long, C1643530slI> value;
        AbsPanel<?> absPanel3;
        AbsPanel<?> absPanel4;
        Intrinsics.checkNotNullParameter(absPanel, "absPanel");
        super.h2(absPanel);
        this.w = absPanel;
        IImageModel iImageModelLIZLLL = null;
        if (C1648290ssy.LJIIIIZZ() instanceof C2398081InT) {
            C2398081InT c2398081InT = (C2398081InT) C1648290ssy.LJIIIIZZ();
            if (c2398081InT != null) {
                absPanel3 = c2398081InT.LIZ;
            } else {
                absPanel3 = null;
            }
            if (absPanel3 == this.b) {
                C2398081InT c2398081InT2 = (C2398081InT) C1648290ssy.LJIIIIZZ();
                if (c2398081InT2 != null) {
                    absPanel4 = c2398081InT2.LIZIZ;
                } else {
                    absPanel4 = null;
                }
                this.w = absPanel4;
                if (absPanel4 == null) {
                    this.w = absPanel;
                }
            }
        }
        T t2 = absPanel.LJII;
        if ((t2 instanceof IGift) && this.C) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            IGift iGift = (IGift) t2;
            long id = iGift.getId();
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ == null || (interfaceC1702306eoLl1 = giftContextLIZIZ.ll1()) == null || (value = interfaceC1702306eoLl1.getValue()) == null || (c1643530slI = value.get(Long.valueOf(id))) == null) {
                c1643530slI = new C1643530slI(null);
            }
            IGiftTip iGiftTip = c1643530slI.LIZ;
            if (iGiftTip == null) {
                this.n.setVisibility(8);
                this.k.setVisibility(8);
            } else {
                this.n.setPadding(C1621630sBy.LIZJ(5.0f), 0, C1621630sBy.LIZJ(5.0f), 0);
                if (iGift.getGiftEndingTime() > 0) {
                    GiftLabelTextView giftLabelTextView = this.n;
                    long giftEndingTime = iGift.getGiftEndingTime();
                    C21075617St c21075617St = C21075617St.h;
                    this.r = giftLabelTextView.LJJ(giftEndingTime * c21075617St.a, iGift.getNowTimeDiffSeconds() * c21075617St.a, new ALambdaS868S0100000_37(this, 33));
                    this.n.setVisibility(0);
                } else if (iGiftTip.getPrefixImage() != null) {
                    if (!C1648290ssy.LJIJ()) {
                        if (iGiftTip.getPrefixImage() != null) {
                            LiveImageUtils.LJIJJLI(this.k, iGiftTip.getPrefixImage(), R.drawable.__res_0x7f086941);
                            this.n.setPadding(C1621630sBy.LIZJ(19.0f), 0, C1621630sBy.LIZJ(5.0f), 0);
                            this.n.setVisibility(0);
                            this.k.setVisibility(0);
                        } else {
                            this.k.setVisibility(8);
                            this.n.setVisibility(8);
                        }
                        C2(iGiftTip);
                    } else {
                        this.n.setVisibility(8);
                        this.k.setVisibility(8);
                    }
                } else if (iGiftTip.getDisplayText() != null) {
                    C2(iGiftTip);
                } else {
                    this.n.setVisibility(8);
                }
                if (!TextUtils.isEmpty(iGiftTip.getBackgroundColor())) {
                    Drawable background = this.n.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(iGiftTip.getBackgroundColor()));
                }
            }
        } else {
            this.n.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        if (!GiftUtilsKt.LJIILLIIL() && (absPanel2 = this.b) != null) {
            T t3 = absPanel2.LJII;
            if (t3 instanceof IGift) {
                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                GiftPreviewInfo giftPreviewInfo = ((IGift) t3).getGiftPreviewInfo();
                if ((giftPreviewInfo != null && giftPreviewInfo.getLockStatus() == GiftPreviewInfo.UNLOCKED) || GiftUtilsKt.LJIILLIIL()) {
                    z = false;
                } else {
                    z = true;
                }
                View view = this.q;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
        if (this.b.LIZIZ() != null) {
            this.j.setVisibility(0);
            ImageLoader.LJII(this.j, this.b.LIZIZ(), this.j.getWidth(), this.j.getHeight(), new ImageLoadListener() { // from class: X.0ZLx
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel, Exception exc) {
                    this.LIZ.j.setVisibility(8);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i2, int i3, boolean z2) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.j.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i2 / i3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.j, layoutParams);
                    this.LIZ.j.setVisibility(0);
                }
            });
        } else {
            this.j.setVisibility(8);
        }
        AbsPanel absPanel5 = this.b;
        if (absPanel5 instanceof AbstractC1648400st9) {
            Intrinsics.checkNotNull(absPanel5, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            diamondCount = ((AbstractC1648400st9) absPanel5).LJIIIZ();
        } else {
            T t4 = absPanel5.LJII;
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
        this.l.setText(strLJJIII);
        this.l.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061cbf));
        this.l.requestLayout();
        IImageModel iImageModelQ2 = q2();
        if (iImageModelQ2 != null && iImageModelQ2.isValid()) {
            iImageModelLIZLLL = iImageModelQ2;
        } else {
            AbsPanel<?> absPanel6 = this.w;
            if (absPanel6 != null) {
                iImageModelLIZLLL = absPanel6.LIZLLL();
            }
        }
        T t5 = this.b.LJII;
        if (t5 instanceof IGift) {
            Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            zLJ = C1649690svE.LJ((IGift) t5);
        } else {
            zLJ = false;
        }
        C1652000syx c1652000syxT2 = t2();
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061cbf);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11af16);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c1652000syxT2.LIZ(iLJ, 0, iImageModelLIZLLL, null, strRelease, strLJJIII2, zLJ);
        if (this.b.LJ() != null) {
            this.i.setVisibility(0);
            ImageLoader.LJII(this.i, this.b.LJ(), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd6), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd5), new ImageLoadListener() { // from class: X.0ZLy
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                    ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i2, int i3, boolean z2) {
                    if (i2 != 0 && i3 != 0) {
                        ViewGroup.LayoutParams layoutParams = this.LIZ.i.getLayoutParams();
                        VSGiftDialogViewHolder vSGiftDialogViewHolder = this.LIZ;
                        layoutParams.width = (int) (i2 * (vSGiftDialogViewHolder.s / i3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vSGiftDialogViewHolder.i, layoutParams);
                    }
                }
            });
        } else {
            this.i.setVisibility(8);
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
        F2(giftPanelSelectType);
        if (absPanel instanceof C1648840str) {
            C1652010syy c1652010syyR22 = r2();
            if (c1652010syyR22 != null) {
                c1652010syyR22.setGiftId(absPanel.LIZJ());
            }
            C1652010syy c1652010syyR23 = r2();
            if (c1652010syyR23 != null) {
                c1652010syyR23.setPropId(-1L);
            }
        } else {
            T t7 = absPanel.LJII;
            if (t7 instanceof IProp) {
                Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                IProp iProp = (IProp) t7;
                if (iProp.getGift() != null) {
                    C1652010syy c1652010syyR24 = r2();
                    if (c1652010syyR24 != null) {
                        c1652010syyR24.setGiftId(iProp.getGift().getId());
                    }
                    C1652010syy c1652010syyR25 = r2();
                    if (c1652010syyR25 != null) {
                        c1652010syyR25.setPropId(iProp.getId());
                    }
                }
            }
        }
        C1652010syy c1652010syyR26 = r2();
        if (c1652010syyR26 != null) {
            c1652010syyR26.setPanel(absPanel);
        }
        if (!v2() && (c1652010syyR2 = r2()) != null) {
            c1652010syyR2.LJ();
        }
        IImageModel iImageModelS2 = s2();
        if (iImageModelS2 != null && iImageModelS2.isValid() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a_x_res_0x7f0a0c61)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(0);
        }
        IImageModel iImageModelS22 = s2();
        if (iImageModelS22 != null) {
            LiveImageUtils.LJIIJ(iImageModelS22).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS916S0100000_32(this, 455), 102), new AConsumerS109S0100000_22((Function1) AFLambdaS383S0000000_25.get$arr$(151), 102));
        }
        this.D.LIZIZ = absPanel.LJFF();
        this.D.LIZ = absPanel.LIZLLL();
        View view2 = this.itemView;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absPanel.LJFF());
        sb4.append(", ");
        sb4.append((Object) this.l.getText());
        LiveAccessibilityHelper.LIZJ(view2, StringBuilderCache.release(sb4), absPanel.LJII(), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSGiftDialogViewHolder(View itemView, C1647940ssP viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f = LivePhotoEditExperiments.DEFAULT;
        this.g = 20;
        this.h = viewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ooz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f5j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f43);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f6560m = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(itemView, 87));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.n = (GiftLabelTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.emv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.p = giftIconMaskView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.r = true;
        this.u = true;
        this.A = new CompositeDisposable();
        this.B = true;
        this.C = true;
        this.D = new C1644440sml(null, null, 7);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS638S0100000_32(this, 5));
        this.s = UIUtils.dip2Px(itemView.getContext(), 13.0f);
        HSImageView mGiftIconIv = this.c;
        Intrinsics.checkNotNullExpressionValue(mGiftIconIv, "mGiftIconIv");
        this.z = new C1603160riB(giftIconMaskView, mGiftIconIv);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0zUO, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2(int r19, int r20, final android.view.View r21) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.vs.panel.viewholder.VSGiftDialogViewHolder.o2(int, int, android.view.View):void");
    }

    public final boolean A2(final View view, MotionEvent motionEvent, int i, final int i2, final int i3) {
        C1652010syy c1652010syyR2;
        Disposable disposable;
        C1652010syy c1652010syyR22;
        Disposable disposable2;
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (this.h.Yk1()) {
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
            this.u = false;
            this.f6561t = 0;
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long j = this.g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            ObservableCompat.LIZ(j, j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: X.0szY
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
                    this.a.v = d;
                }

                @Override // io.reactivex.Observer
                public final void onNext(Long l) {
                    l.longValue();
                    VSGiftDialogViewHolder vSGiftDialogViewHolder = this.a;
                    int i4 = vSGiftDialogViewHolder.f6561t + vSGiftDialogViewHolder.g;
                    vSGiftDialogViewHolder.f6561t = i4;
                    if (i4 >= vSGiftDialogViewHolder.f) {
                        vSGiftDialogViewHolder.o2(i2, i3, view);
                        this.a.p2();
                    }
                }
            });
            return true;
        }
        if (this.u) {
            return false;
        }
        if (motionEvent.getAction() == 2 && this.f6561t >= this.f) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < 0.0f || x > view.getWidth() || y < 0.0f || y > view.getHeight()) {
                if (v2() && (c1652010syyR22 = r2()) != null) {
                    Runnable runnable = new Runnable() { // from class: X.0zUN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.z2();
                        }
                    };
                    if (c1652010syyR22.e != 0) {
                        c1652010syyR22.e = 2;
                        c1652010syyR22.LJI(runnable);
                        RoundWaveAnimationView roundWaveAnimationView = c1652010syyR22.k;
                        if (roundWaveAnimationView != null && (disposable2 = roundWaveAnimationView.a) != null) {
                            disposable2.dispose();
                        }
                        ComboProgressAnimationView comboProgressAnimationView = c1652010syyR22.f3543m;
                        if (comboProgressAnimationView != null) {
                            comboProgressAnimationView.LJIIL();
                            comboProgressAnimationView.LJIIJJI(1800L);
                            if (comboProgressAnimationView.f || comboProgressAnimationView.j) {
                                comboProgressAnimationView.LJIILJJIL();
                            }
                        }
                        Disposable disposable3 = c1652010syyR22.p;
                        if (disposable3 != null && !disposable3.isDisposed()) {
                            c1652010syyR22.p.dispose();
                        }
                        Disposable disposable4 = c1652010syyR22.o;
                        if (disposable4 != null && !disposable4.isDisposed()) {
                            c1652010syyR22.o.dispose();
                        }
                    }
                }
                this.u = true;
                p2();
                return true;
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.f6561t < this.f) {
                if (motionEvent.getAction() != 3) {
                    o2(i, i3, view);
                }
                this.u = true;
                p2();
            } else {
                if (v2() && (c1652010syyR2 = r2()) != null) {
                    Runnable runnable2 = new Runnable() { // from class: X.0zUN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.z2();
                        }
                    };
                    if (c1652010syyR2.e != 0) {
                        c1652010syyR2.e = 2;
                        c1652010syyR2.LJI(runnable2);
                        RoundWaveAnimationView roundWaveAnimationView2 = c1652010syyR2.k;
                        if (roundWaveAnimationView2 != null && (disposable = roundWaveAnimationView2.a) != null) {
                            disposable.dispose();
                        }
                        ComboProgressAnimationView comboProgressAnimationView2 = c1652010syyR2.f3543m;
                        if (comboProgressAnimationView2 != null) {
                            comboProgressAnimationView2.LJIIL();
                            comboProgressAnimationView2.LJIIJJI(1800L);
                            if (comboProgressAnimationView2.f || comboProgressAnimationView2.j) {
                                comboProgressAnimationView2.LJIILJJIL();
                            }
                        }
                        Disposable disposable5 = c1652010syyR2.p;
                        if (disposable5 != null && !disposable5.isDisposed()) {
                            c1652010syyR2.p.dispose();
                        }
                        Disposable disposable6 = c1652010syyR2.o;
                        if (disposable6 != null && !disposable6.isDisposed()) {
                            c1652010syyR2.o.dispose();
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }
}
