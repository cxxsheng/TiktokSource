package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import O.O;
import X.AbstractC1638090scW;
import X.AbstractC955140aqz;
import X.C0ADV;
import X.C0AXZ;
import X.C0XNL;
import X.C1421050myS;
import X.C1486800ogV;
import X.C15979067i;
import X.C1604960rl5;
import X.C1605830rmU;
import X.C1606980roL;
import X.C1614300s09;
import X.C1621630sBy;
import X.C1634940sXR;
import X.C1635000sXX;
import X.C1635240sXv;
import X.C1635270sXy;
import X.C1635330sY4;
import X.C1635340sY5;
import X.C1635410sYC;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C1637810sc4;
import X.C1637850sc8;
import X.C1637880scB;
import X.C1637890scC;
import X.C1637900scD;
import X.C1637910scE;
import X.C1637920scF;
import X.C1637970scK;
import X.C1637980scL;
import X.C1637990scM;
import X.C1638080scV;
import X.C1638180scf;
import X.C1638530sdE;
import X.C1638610sdM;
import X.C1638650sdQ;
import X.C1638740sdZ;
import X.C1638780sdd;
import X.C1638910sdq;
import X.C1643510slG;
import X.C1646420spx;
import X.C1650630swk;
import X.C1652420szd;
import X.C20866216eH;
import X.C21223317um;
import X.C658270Pl8;
import X.C668810Q5c;
import X.C671840QGt;
import X.C671880QGx;
import X.C836470Wks;
import X.C945080aal;
import X.C955970asK;
import X.InterfaceC15980067j;
import X.InterfaceC1635130sXk;
import X.InterfaceC1637730sbw;
import X.InterfaceC1637740sbx;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637870scA;
import X.InterfaceC1637930scG;
import X.InterfaceC1637940scH;
import X.InterfaceC1639050se4;
import X.InterfaceC1639840sfL;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644660sn7;
import X.InterfaceC1703006ev;
import X.InterfaceC20938116ps;
import X.InterfaceC670420QBh;
import X.InterfaceC674670QRq;
import X.InterfaceC955150ar0;
import X.RunnableC777690UVw;
import Y.ACListenerS44S0200000_32;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS201S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.common.RevBitmapTranslateUtils;
import com.bytedance.android.live.revenue.common.utils.LiveDegradeFpsAnimator;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.normal.anim.compat.ObjectAnimatorCompat;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.utils.GiftImageFormat;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.TrayWaveControllerView;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftNitaViewInfo;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS56S0210000_32;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class NormalGiftCombViewV2 extends AbstractC1638090scW implements InterfaceC955150ar0 {
    public final int A;
    public ViewGroup B;
    public TrayPostEffect C;
    public AnimatedDrawable2 D;
    public C1637880scB E;
    public Disposable F;
    public final C1637850sc8 G;
    public final TextView H;
    public final NormalGiftCombViewV2$normalGiftAnimationCallback$1 I;

    /* renamed from: J, reason: collision with root package name */
    public Disposable f6522J;
    public int K;
    public Disposable L;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public final InterfaceC1637870scA f6523O;
    public final boolean P;
    public final Function0<Unit> Q;
    public PointF R;
    public final int S;
    public final C1635410sYC T;
    public Animator U;
    public PointF V;
    public final boolean a;
    public final AbstractC955140aqz b;
    public Map<Integer, View> c;
    public long d;
    public Animator e;
    public boolean f;
    public InterfaceC674670QRq g;
    public NormalGiftMessage h;
    public Disposable i;
    public Disposable j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6524m;
    public final InterfaceC1637790sc2 n;
    public final InterfaceC1637730sbw o;
    public InterfaceC1637740sbx p;
    public InterfaceC1637940scH q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6525t;
    public final boolean u;
    public final boolean v;
    public boolean w;
    public final boolean x;
    public C1637890scC y;
    public final int z;

    @Override // X.InterfaceC955150ar0
    public final View LIZJ() {
        return this;
    }

    @Override // X.AbstractC1638090scW
    public void setRoomOrientation(int i) {
    }

    @Override // X.InterfaceC955150ar0
    public final void LIZ() {
        LJIIIZ();
    }

    public final InterfaceC674670QRq getClickListener() {
        return this.g;
    }

    public final Disposable getDispose() {
        return this.f6522J;
    }

    public final long getDuration() {
        return this.d;
    }

    public AbstractC955140aqz getPreviewData() {
        return this.b;
    }

    private final HSImageView getDynamicGiftIconView() {
        return (HSImageView) LJIILJJIL(R.id.gqq);
    }

    private final GiftIconMaskView getNormalGiftIconView() {
        return (GiftIconMaskView) LJIILJJIL(R.id.j0h);
    }

    @Override // X.AbstractC1638090scW
    public final void LJFF() {
        this.I.LJFF();
        InterfaceC1637740sbx interfaceC1637740sbx = this.p;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.onExit();
        }
    }

    public final boolean getAutoExit() {
        if (!this.x && (this.h instanceof C1638530sdE)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0sc6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILiteGiftProtocol iLiteGiftProtocol;
                NormalGiftCombViewV2 normalGiftCombViewV2 = this.a;
                normalGiftCombViewV2.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(normalGiftCombViewV2, new int[]{0, 0});
                NormalGiftMessage normalGiftMessage = normalGiftCombViewV2.h;
                if (normalGiftMessage != null && (iLiteGiftProtocol = normalGiftMessage.w) != null && iLiteGiftProtocol.getType() == 15) {
                    if (normalGiftCombViewV2.R == null) {
                        PointF pointF = new PointF();
                        pointF.x = normalGiftCombViewV2.S + (normalGiftCombViewV2.z / 2.0f);
                        pointF.y = r6[1] + (normalGiftCombViewV2.A / 2.0f);
                        normalGiftCombViewV2.R = pointF;
                    }
                    normalGiftCombViewV2.LJJIJIL(normalGiftCombViewV2.h);
                }
            }
        });
    }

    private final View getCurrentGiftIconView() {
        GiftIconMaskView normalGiftIconView = getNormalGiftIconView();
        if (normalGiftIconView.getVisibility() != 0 && 0 == 0) {
            HSImageView dynamicGiftIconView = getDynamicGiftIconView();
            if (dynamicGiftIconView.getVisibility() != 0) {
                return null;
            }
            return dynamicGiftIconView;
        }
        return normalGiftIconView;
    }

    private final Animator getGiftEntryAnimDegrade() {
        long j;
        ObjectAnimatorCompat objectAnimatorCompatLIZ = C1635340sY5.LIZ(this, "alpha", 0.0f, 1.0f);
        if (C1637980scL.LIZ()) {
            j = 0;
        } else {
            j = 250;
        }
        objectAnimatorCompatLIZ.f = j;
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompatLIZ, new AnimatorListenerAdapter() { // from class: X.0sc9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.I.LIZ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.I.LIZJ();
            }
        });
        return objectAnimatorCompatLIZ;
    }

    @Override // X.InterfaceC955150ar0
    public final void LIZIZ() {
        AbstractC955140aqz previewData = getPreviewData();
        Intrinsics.checkNotNull(previewData, "null cannot be cast to non-null type com.bytedance.android.live.profit.player.profilepreview.ProfilePreviewData.GiftTray");
        C0ADV c0adv = ((C955970asK) previewData).LIZJ;
        Intrinsics.checkNotNull(c0adv, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage");
        LJIIL((NormalGiftMessage) c0adv);
        LJII(null, true);
    }

    @Override // X.AbstractC1638090scW
    public final void LJ() {
        Animator animator;
        Animator animator2;
        if (this.l && (animator = this.e) != null && animator.isRunning() && (animator2 = this.e) != null) {
            animator2.cancel();
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJI() {
        Animator animator = this.e;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.e;
            if (animator2 != null) {
                animator2.pause();
            }
            ALogger.d("PauseAnim", "NormalGiftCombViewV2 pauseAnimation success");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j.dispose();
        Disposable disposable = this.f6522J;
        if (disposable != null) {
            disposable.dispose();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC777690UVw(this.Q));
    }

    private final boolean getShowDynamicGiftIcon() {
        NormalGiftMessage normalGiftMessage;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        IImageModel trayDynamicImg;
        List<String> urls;
        if (this.a || (normalGiftMessage = this.h) == null || (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) == null || (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) == null || (trayDynamicImg = trayInfo.getTrayDynamicImg()) == null || (urls = trayDynamicImg.getUrls()) == null || urls.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1638090scW
    public final void LJIIJ() {
        LJJIZ();
        TextView textView = (TextView) LJIILJJIL(R.id.d83);
        if (textView != null) {
            textView.setText(ProfileManager.VERSION);
        }
        View viewLJIILJJIL = LJIILJJIL(R.id.d8y);
        if (viewLJIILJJIL != null) {
            viewLJIILJJIL.setVisibility(8);
        }
        setAlpha(1.0f);
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZJ();
        }
        this.V = null;
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // X.AbstractC1638090scW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r3 = this;
            android.animation.Animator r0 = r3.e
            r2 = 0
            if (r0 == 0) goto L30
            boolean r1 = r0.isPaused()
            r0 = 1
            if (r1 != r0) goto L30
        Lc:
            java.lang.String r1 = "PauseAnim"
            if (r0 == 0) goto L1c
            android.animation.Animator r0 = r3.e
            if (r0 == 0) goto L17
            r0.resume()
        L17:
            java.lang.String r0 = "NormalGiftCombViewV2 resumeAnimation success"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
        L1c:
            boolean r0 = r3.f6524m
            if (r0 == 0) goto L2f
            java.lang.String r0 = "NormalGiftCombViewV2 getGiftExitAnim when scroll idle"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
            X.0sYB r0 = new X.0sYB
            r0.<init>(r3)
            t.TimonTransmit.android_view_View_post(r3, r0)
            r3.f6524m = r2
        L2f:
            return
        L30:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2.LJIIJJI():void");
    }

    public final void LJIILL() {
        View viewLJIILJJIL = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 2);
        if (viewLJIILJJIL != null) {
            C1606980roL c1606980roL = new C1606980roL(viewLJIILJJIL);
            c1606980roL.c = aLambdaS847S0100000_16;
            c1606980roL.d = "";
            ViewCompat.setAccessibilityDelegate(viewLJIILJJIL, c1606980roL);
        }
        View viewLJIILJJIL2 = LJIILJJIL(R.id.r_q_res_0x7f0a78e4);
        ALambdaS847S0100000_16 aLambdaS847S0100000_162 = new ALambdaS847S0100000_16(this, 3);
        if (viewLJIILJJIL2 != null) {
            C1606980roL c1606980roL2 = new C1606980roL(viewLJIILJJIL2);
            c1606980roL2.c = aLambdaS847S0100000_162;
            c1606980roL2.d = "";
            ViewCompat.setAccessibilityDelegate(viewLJIILJJIL2, c1606980roL2);
        }
    }

    public final void LJJ() {
        int[] iArr = {0, 0};
        View viewLJIILJJIL = LJIILJJIL(R.id.gqq);
        if (viewLJIILJJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJIILJJIL, iArr);
        }
        this.M = iArr[0];
        this.N = iArr[1];
    }

    public final boolean LJJIIZI() {
        NormalGiftMessage normalGiftMessage;
        ILiteGiftProtocol iLiteGiftProtocol;
        InterfaceC1637870scA interfaceC1637870scA;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && !interfaceC1642330sjM.LJI() && (normalGiftMessage = this.h) != null && (iLiteGiftProtocol = normalGiftMessage.w) != null && iLiteGiftProtocol.getType() == 15 && (interfaceC1637870scA = this.f6523O) != null && interfaceC1637870scA.LIZ()) {
            return true;
        }
        return false;
    }

    public final void LJJIJL() {
        long j;
        View currentGiftIconView = getCurrentGiftIconView();
        if (currentGiftIconView != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(currentGiftIconView, iArr);
            Rect rect = new Rect(0, 0, currentGiftIconView.getWidth(), currentGiftIconView.getHeight());
            rect.offsetTo(iArr[0], iArr[1]);
            NormalGiftMessage normalGiftMessage = this.h;
            if (normalGiftMessage != null) {
                j = normalGiftMessage.b;
            } else {
                j = 0;
            }
            C1637910scE c1637910scE = new C1637910scE(j, rect);
            InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
            if (interfaceC1639840sfLLJ != null) {
                interfaceC1639840sfLLJ.MJ0(c1637910scE);
            }
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJIIIZ() {
        LJJIZ();
        this.p = null;
        this.q = null;
        this.g = null;
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = null;
        this.k = true;
        this.f6525t = false;
        ViewGroup viewGroup = this.B;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        Disposable disposable2 = this.L;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.K = 0;
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZJ();
        }
        C1635410sYC c1635410sYC = this.T;
        C1635000sXX c1635000sXX = c1635410sYC.LJIIJ;
        if (c1635000sXX != null) {
            c1635000sXX.LIZIZ();
        }
        C1634940sXR c1634940sXR = c1635410sYC.LJIIJJI;
        if (c1634940sXR != null) {
            c1634940sXR.LIZJ();
        }
        AnimatedDrawable2 animatedDrawable2 = this.D;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
    }

    public final void LJJIZ() {
        boolean z;
        Animator animator;
        if (this.k) {
            return;
        }
        Animator animator2 = this.e;
        if (animator2 != null && animator2.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Animator animator3 = this.e;
            if (animator3 != null) {
                animator3.removeAllListeners();
            }
            Animator animator4 = this.e;
            if (animator4 != null) {
                animator4.cancel();
            }
            this.e = null;
        }
        Animator animator5 = this.U;
        if (animator5 != null && animator5.isRunning() && (animator = this.U) != null) {
            animator.cancel();
        }
        this.p = null;
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) LJIILJJIL(R.id.j0h);
        if (giftIconMaskView != null) {
            giftIconMaskView.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163  */
    @Override // X.AbstractC1638090scW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2.LJIIIIZZ():void");
    }

    @Override // X.AbstractC1638090scW
    public void setClickListener(InterfaceC674670QRq interfaceC674670QRq) {
        this.g = interfaceC674670QRq;
    }

    public final void setDispose(Disposable disposable) {
        this.f6522J = disposable;
    }

    public final void setDuration(long j) {
        this.d = j;
    }

    @Override // X.AbstractC1638090scW
    public void setGiftControllerCallback(InterfaceC1637940scH interfaceC1637940scH) {
        this.q = interfaceC1637940scH;
    }

    @Override // X.AbstractC1638090scW
    public void setShowCombo(boolean z) {
        this.f = z;
    }

    @Override // X.AbstractC1638090scW
    public final void LIZLLL(ViewGroup viewGroup) {
        this.B = viewGroup;
        if (viewGroup != null) {
            viewGroup.addView(this);
        }
    }

    public View LJIILJJIL(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJIILLIIL(boolean z) {
        TextView textView;
        if (((C1638610sdM) C1638650sdQ.LJJIJ.getValue(null, C1638650sdQ.LIZ[31])).LIZIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32p_res_0x7f0ac2e2)) != null) {
            if (!z) {
                textView.setTextSize(2, 13.0f);
            }
            textView.getPaint().setFakeBoldText(true);
            textView.postInvalidate();
        }
    }

    public final long LJIJI(NormalGiftMessage normalGiftMessage) {
        if (!(normalGiftMessage instanceof C1638530sdE)) {
            return this.n.LJFF(C1637980scL.LJIIIIZZ(normalGiftMessage), normalGiftMessage.getTotalMoney());
        }
        return this.n.LIZJ(C1637980scL.LJIIIIZZ(normalGiftMessage), normalGiftMessage.LJIJ(false));
    }

    public final void LJJIJIIJIL(long j) {
        C1637880scB c1637880scB;
        if (j <= 0 && (c1637880scB = this.E) != null) {
            c1637880scB.LIZ();
        }
        this.F = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 391), 212));
    }

    @Override // X.AbstractC1638090scW, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.nor10", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_NormalGiftCombViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJLI(boolean z) {
        if (this.f6523O != null && LJJIIZI()) {
            final NormalGiftMessage normalGiftMessage = this.h;
            if (normalGiftMessage != null) {
                if (normalGiftMessage.v) {
                    LJIL(normalGiftMessage, z);
                    return;
                }
                this.K += normalGiftMessage.y;
                normalGiftMessage.y = 0;
                Disposable disposable = this.L;
                if (disposable != null && !disposable.isDisposed()) {
                    return;
                }
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                long jLIZ = ((C1637920scF) C1643510slG.LJIJ.getValue(null, C1643510slG.LIZ[17])).LIZ();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                Observable observableSubscribeOn = ObservableCompat.LIZJ(jLIZ, timeUnit).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                RxUtilKt.LJ(observableSubscribeOn).subscribe(new Observer<Long>() { // from class: X.0sc7
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        Disposable disposable2 = this.a.L;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Disposable disposable2 = this.a.L;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        Disposable disposable2 = this.a.L;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        this.a.L = d;
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(Long l) {
                        boolean z2;
                        Disposable disposable2;
                        long jLongValue = l.longValue();
                        NormalGiftCombViewV2 normalGiftCombViewV2 = this.a;
                        NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                        if (jLongValue != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        normalGiftCombViewV2.LJIL(normalGiftMessage2, z2);
                        NormalGiftCombViewV2 normalGiftCombViewV22 = this.a;
                        int i = normalGiftCombViewV22.K - 1;
                        normalGiftCombViewV22.K = i;
                        if (i <= 0 && (disposable2 = normalGiftCombViewV22.L) != null) {
                            disposable2.dispose();
                        }
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animService is null or needCallMultiInteractFramework is ");
        sb.append(LJJIIZI());
        C1638910sdq.LIZ("NormalGiftCombViewV2", StringBuilderCache.release(sb));
    }

    public final void LJJIJIIJI(long j) {
        TextView textView = (TextView) LJIILJJIL(R.id.d83);
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ced));
        }
        TextView textView2 = (TextView) LJIILJJIL(R.id.d9a);
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ced));
        }
        ImageView imageView = (ImageView) LJIILJJIL(R.id.yrm);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1F65"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        valueAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setStartDelay(j * 1000);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS201S0100000_16(this, 3));
        AnimatedDrawable2 animatedDrawable2 = this.D;
        if (animatedDrawable2 != null) {
            animatedDrawable2.start();
        }
        valueAnimatorOfInt.start();
    }

    public final void LJJIJLIJ(boolean z) {
        int i;
        Animator animator;
        Animator animator2 = this.U;
        if (animator2 != null && animator2.isRunning() && (animator = this.U) != null) {
            animator.cancel();
        }
        if (z) {
            i = R.id.j0h;
        } else {
            i = R.id.gqq;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIILJJIL(i), "alpha", 0.1f, 1.0f);
        this.U = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        Animator animator3 = this.U;
        if (animator3 != null) {
            animator3.start();
        }
    }

    public void LJJI(NormalGiftMessage msg) {
        boolean z;
        long duration;
        ImageView imageView;
        GiftTrayInfo trayInfo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((msg instanceof C1638530sdE) && !((C1638530sdE) msg).P) {
            z = false;
        } else {
            z = true;
        }
        C1637880scB c1637880scB = this.E;
        if (c1637880scB != null) {
            Iterator<SeriesTrayInfo> it = c1637880scB.LIZ.iterator();
            duration = 0;
            while (it.hasNext()) {
                duration += it.next().getDuration();
            }
        } else {
            duration = 0;
        }
        IImageModel trayDynamicImg = null;
        if (duration != 0 && ((Boolean) C1638650sdQ.LJJII.getValue(null, C1638650sdQ.LIZ[25])).booleanValue()) {
            if (!z) {
                View viewLJIILJJIL = LJIILJJIL(R.id.j0h);
                if (viewLJIILJJIL != null) {
                    viewLJIILJJIL.setVisibility(8);
                }
                ImageView imageView2 = (ImageView) LJIILJJIL(R.id.gqq);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    return;
                }
                return;
            }
            C1637880scB c1637880scB2 = this.E;
            if (c1637880scB2 == null) {
                return;
            }
            c1637880scB2.LIZ();
            return;
        }
        if (z) {
            if (getShowDynamicGiftIcon()) {
                View viewLJIILJJIL2 = LJIILJJIL(R.id.j0h);
                if (viewLJIILJJIL2 != null) {
                    viewLJIILJJIL2.setVisibility(8);
                }
                ImageView imageView3 = (ImageView) LJIILJJIL(R.id.gqq);
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
            } else {
                View viewLJIILJJIL3 = LJIILJJIL(R.id.j0h);
                if (viewLJIILJJIL3 != null) {
                    viewLJIILJJIL3.setVisibility(0);
                }
            }
            if (!getShowDynamicGiftIcon()) {
                LJJIFFI(msg.o, true, new ALambdaS916S0100000_32(this, 389));
                return;
            }
            IGiftMessage iGiftMessageLJIILLIIL = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null) {
                trayDynamicImg = trayInfo.getTrayDynamicImg();
            }
            LJIIZILJ(trayDynamicImg, AFLambdaS330S0000000_32.get$arr$(151));
            return;
        }
        View viewLJIILJJIL4 = LJIILJJIL(R.id.j0h);
        if (viewLJIILJJIL4 != null) {
            viewLJIILJJIL4.setVisibility(8);
        }
        if (this.a || (imageView = (ImageView) LJIILJJIL(R.id.gqq)) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public void LJJII(NormalGiftMessage msg) {
        List<String> urls;
        int trayLevel;
        int iIntValue;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (GiftUtilsKt.LJIILLIIL()) {
            return;
        }
        long totalMoney = msg.getTotalMoney();
        GiftTrayInfo trayInfo = null;
        if (((Boolean) C1638650sdQ.LJIIZILJ.getValue(null, C1638650sdQ.LIZ[16])).booleanValue()) {
            int iLJI = this.n.LJI(0L);
            View viewLJIILJJIL = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
            if (viewLJIILJJIL != null) {
                viewLJIILJJIL.setBackgroundResource(iLJI);
                return;
            }
            return;
        }
        int iLJI2 = this.n.LJI(totalMoney);
        int iLJII = this.n.LJII(totalMoney);
        if (!this.a) {
            IGiftMessage iGiftMessageLJIILLIIL = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL != null) {
                trayInfo = iGiftMessageLJIILLIIL.getTrayInfo();
            }
            IImageModel iImageModelLIZ = GiftImageFormat.LIZ(trayInfo);
            IImageModel iImageModelLJII = C1637980scL.LJII(msg);
            boolean z = false;
            if (iImageModelLJII != null) {
                Integer numLJI = C1637980scL.LJI(msg);
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 0;
                }
                this.s = iIntValue;
            }
            if (this.x && iImageModelLIZ != null && (urls = iImageModelLIZ.getUrls()) != null && urls.size() > 0) {
                if (trayInfo != null) {
                    trayLevel = (int) trayInfo.getTrayLevel();
                } else {
                    trayLevel = 0;
                }
                this.r = trayLevel;
                View viewLJIILJJIL2 = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
                if (viewLJIILJJIL2 != null && viewLJIILJJIL2.getVisibility() == 0) {
                    z = true;
                }
                if (z) {
                    LJJJ((HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), (HSImageView) LJIILJJIL(R.id.r_q_res_0x7f0a78e4), iImageModelLIZ, this.r, iImageModelLJII);
                    return;
                } else {
                    LJJJ((HSImageView) LJIILJJIL(R.id.r_q_res_0x7f0a78e4), (HSImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), iImageModelLIZ, this.r, iImageModelLJII);
                    return;
                }
            }
            if (iImageModelLJII != null) {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_p_res_0x7f0a78e3);
                if (imageView == null) {
                    return;
                }
                ImageUtil.LJ(imageView, iImageModelLJII, 0);
                return;
            }
            View viewLJIILJJIL3 = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
            if (viewLJIILJJIL3 == null) {
                return;
            }
            viewLJIILJJIL3.setBackgroundResource(iLJI2);
            return;
        }
        View viewLJIILJJIL4 = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
        if (viewLJIILJJIL4 == null) {
            return;
        }
        viewLJIILJJIL4.setBackgroundResource(iLJII);
    }

    public void LJJIII(NormalGiftMessage msg) {
        List<SeriesPlayGiftData> list;
        String strLJIILL;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((C1638080scV.LIZIZ(msg) || !(msg instanceof C1638530sdE)) && (((list = msg.F) == null || list.isEmpty()) && !this.u)) {
            if (this.f) {
                View viewLJIILJJIL = LJIILJJIL(R.id.d8y);
                if (viewLJIILJJIL != null) {
                    viewLJIILJJIL.setVisibility(0);
                }
                TextView textView = (TextView) LJIILJJIL(R.id.d83);
                if (textView != null) {
                    if (GiftUtilsKt.LJIILLIIL()) {
                        strLJIILL = getContext().getString(R.string.__res_0x7f11a2ea, msg.LJIILL());
                    } else {
                        strLJIILL = msg.LJIILL();
                    }
                    textView.setText(strLJIILL);
                }
            }
            long j = msg.k;
            if (j > 1) {
                View viewLJIILJJIL2 = LJIILJJIL(R.id.gn0);
                if (viewLJIILJJIL2 != null) {
                    viewLJIILJJIL2.setVisibility(8);
                }
                View viewLJIILJJIL3 = LJIILJJIL(R.id.j90);
                if (viewLJIILJJIL3 != null) {
                    viewLJIILJJIL3.setVisibility(0);
                }
                TextView textView2 = (TextView) LJIILJJIL(R.id.j_k_res_0x7f0a458c);
                if (textView2 != null) {
                    textView2.setText(String.valueOf(j));
                    return;
                }
                return;
            }
            View viewLJIILJJIL4 = LJIILJJIL(R.id.gn0);
            if (viewLJIILJJIL4 != null) {
                viewLJIILJJIL4.setVisibility(0);
            }
            View viewLJIILJJIL5 = LJIILJJIL(R.id.j90);
            if (viewLJIILJJIL5 == null) {
                return;
            }
            viewLJIILJJIL5.setVisibility(8);
            return;
        }
        View viewLJIILJJIL6 = LJIILJJIL(R.id.d8y);
        if (viewLJIILJJIL6 != null) {
            viewLJIILJJIL6.setVisibility(8);
        }
        View viewLJIILJJIL7 = LJIILJJIL(R.id.j90);
        if (viewLJIILJJIL7 != null) {
            viewLJIILJJIL7.setVisibility(8);
        }
        View viewLJIILJJIL8 = LJIILJJIL(R.id.gn0);
        if (viewLJIILJJIL8 == null) {
            return;
        }
        viewLJIILJJIL8.setVisibility(0);
    }

    public void LJJIIJZLJL(NormalGiftMessage msg) {
        IImageModel avatarThumb;
        String strLIZIZ;
        IImageModel iImageModelLIZJ;
        InterfaceC1703006ev border;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        IImageModel trayHeadImg;
        List<String> urls;
        InterfaceC1703006ev border2;
        IBaseUser iBaseUser;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ImageView imageView = (ImageView) LJIILJJIL(R.id._3z5_res_0x7f0ac27a);
        NormalGiftMessage normalGiftMessage = this.h;
        IImageModel trayHeadImg2 = null;
        if (normalGiftMessage != null && (iBaseUser = normalGiftMessage.e) != null) {
            avatarThumb = iBaseUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        boolean z = true;
        LJIJ(imageView, avatarThumb, true);
        InterfaceC670420QBh interfaceC670420QBhLIZ = C1635900sYz.LIZ();
        IBaseUser iBaseUser2 = msg.e;
        if (iBaseUser2 != null && (border2 = iBaseUser2.getBorder()) != null) {
            strLIZIZ = ((C0AXZ) border2).LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C1604960rl5 c1604960rl5 = (C1604960rl5) interfaceC670420QBhLIZ.getDressData(strLIZIZ, 1, "NormalGiftCombViewV2: loadTrayHeadImage");
        if (c1604960rl5 == null || (iImageModelLIZJ = c1604960rl5.LIZ) == null) {
            IBaseUser iBaseUser3 = msg.e;
            if (iBaseUser3 != null && (border = iBaseUser3.getBorder()) != null) {
                iImageModelLIZJ = ((C0AXZ) border).LIZJ();
            } else {
                iImageModelLIZJ = null;
            }
        }
        if (iImageModelLIZJ != null) {
            ImageView imageView2 = (ImageView) LJIILJJIL(R.id.mlo);
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageLoader.LJFF((HSImageView) LJIILJJIL(R.id.mlo), iImageModelLIZJ);
        }
        if (!this.a) {
            NormalGiftMessage normalGiftMessage2 = this.h;
            if (normalGiftMessage2 != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage2.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayHeadImg = trayInfo2.getTrayHeadImg()) != null && (urls = trayHeadImg.getUrls()) != null && !urls.isEmpty()) {
                z = false;
            }
            if (!z && !this.v && !this.u) {
                ImageView imageView3 = (ImageView) LJIILJJIL(R.id._3z2_res_0x7f0ac277);
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                HSImageView hSImageView = (HSImageView) LJIILJJIL(R.id._3z2_res_0x7f0ac277);
                NormalGiftMessage normalGiftMessage3 = this.h;
                if (normalGiftMessage3 != null && (iGiftMessageLJIILLIIL = normalGiftMessage3.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null) {
                    trayHeadImg2 = trayInfo.getTrayHeadImg();
                }
                ImageLoader.LJFF(hSImageView, trayHeadImg2);
                return;
            }
            ImageView imageView4 = (ImageView) LJIILJJIL(R.id._3z2_res_0x7f0ac277);
            if (imageView4 == null) {
                return;
            }
            imageView4.setVisibility(8);
        }
    }

    public final void LJJIIZ(NormalGiftMessage normalGiftMessage) {
        GiftTrayInfo trayInfo;
        IImageModel trayRightImg;
        DraweeView draweeView;
        if (!this.a && !this.v && !this.u) {
            IGiftMessage iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
            if (iGiftMessageLJIILLIIL != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayRightImg = trayInfo.getTrayRightImg()) != null) {
                ImageView imageView = (ImageView) LJIILJJIL(R.id.j10);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                List<String> urls = trayRightImg.getUrls();
                if (urls != null && !urls.isEmpty() && (draweeView = (DraweeView) LJIILJJIL(R.id.j10)) != null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    List<String> urls2 = trayRightImg.getUrls();
                    Intrinsics.checkNotNullExpressionValue(urls2, "<get-urls>(...)");
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((String) CollectionsKt___CollectionsKt.first((List) urls2));
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    final ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 165);
                    final ALambdaS863S0100000_32 aLambdaS863S0100000_322 = new ALambdaS863S0100000_32(this, 166);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0sJx
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                            if (animatable instanceof AnimatedDrawable2) {
                                final NormalGiftCombViewV2 normalGiftCombViewV2 = this.LIZ;
                                final Function0<Unit> function0 = aLambdaS863S0100000_32;
                                final Function0<Unit> function02 = aLambdaS863S0100000_322;
                                ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0sJw
                                    public int a = -1;

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                                        NormalGiftCombViewV2 normalGiftCombViewV22 = normalGiftCombViewV2;
                                        final Function0<Unit> function03 = function0;
                                        TimonTransmit.android_view_View_post(normalGiftCombViewV22, new Runnable() { // from class: X.0JZl
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                function03.invoke();
                                            }
                                        });
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                        NormalGiftCombViewV2 normalGiftCombViewV22 = normalGiftCombViewV2;
                                        final Function0<Unit> function03 = function02;
                                        TimonTransmit.android_view_View_post(normalGiftCombViewV22, new Runnable() { // from class: X.0JZm
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                function03.invoke();
                                            }
                                        });
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                                        if (i < this.a) {
                                            ((AnimatedDrawable2) animatable).stop();
                                        }
                                        this.a = i;
                                    }
                                });
                            }
                            if (animatable != null) {
                                animatable.start();
                            }
                        }
                    });
                    draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    return;
                }
                return;
            }
            ImageView imageView2 = (ImageView) LJIILJJIL(R.id.j10);
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(8);
        }
    }

    public void setDuration(NormalGiftMessage msg) {
        long duration;
        long jLJIJI;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1637880scB c1637880scB = this.E;
        if (c1637880scB != null) {
            Iterator<SeriesTrayInfo> it = c1637880scB.LIZ.iterator();
            duration = 0;
            while (it.hasNext()) {
                duration += it.next().getDuration();
            }
        } else {
            duration = 0;
        }
        this.d = duration;
        if (duration != 0) {
            return;
        }
        ReadOnlyProperty readOnlyProperty = C1638650sdQ.LJFF;
        KProperty<?>[] kPropertyArr = C1638650sdQ.LIZ;
        if (((Number) readOnlyProperty.getValue(null, kPropertyArr[4])).intValue() == 1) {
            jLJIJI = 2000;
        } else {
            C1637990scM c1637990scM = C1637980scL.LIZ;
            if (((Boolean) C1638650sdQ.LJIIL.getValue(null, kPropertyArr[11])).booleanValue() && (iGiftMessageLJIILLIIL = msg.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && Long.valueOf(trayInfo.getDuration()) != null && trayInfo.getDuration() > 0) {
                jLJIJI = RangesKt___RangesKt.coerceAtLeast((long) (trayInfo.getDuration() / C1637980scL.LJIIIIZZ(msg)), 1000L);
            } else {
                jLJIJI = LJIJI(msg);
            }
        }
        this.d = jLJIJI;
    }

    public void LJJIIJ(NormalGiftMessage msg) {
        String anchorId;
        String idString;
        String name;
        Spanned spannedFromHtml;
        String nickName;
        IRoom room;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TextView textView;
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextView textView2 = (TextView) LJIILJJIL(R.id._32p_res_0x7f0ac2e2);
        String str = "";
        if (textView2 != null) {
            textView2.setText("");
        }
        IBaseUser iBaseUser = msg.e;
        if (iBaseUser != null && (textView = (TextView) LJIILJJIL(R.id._32p_res_0x7f0ac2e2)) != null) {
            textView.setText(C1605830rmU.LIZ(iBaseUser, msg.M));
        }
        IImageModel trayRightImgV2 = null;
        if (msg.getTrayDisplayText() != null) {
            TextView textView3 = (TextView) LJIILJJIL(R.id.jzb);
            if (textView3 != null) {
                InterfaceC1639050se4 interfaceC1639050se4 = (InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class);
                IText trayDisplayText = msg.getTrayDisplayText();
                String str2 = msg.c;
                if (str2 != null) {
                    str = str2;
                }
                textView3.setText(interfaceC1639050se4.JW(trayDisplayText, str));
            }
        } else {
            String str3 = msg.c;
            if (str3 == null) {
                str3 = "";
            }
            TextView textView4 = (TextView) LJIILJJIL(R.id.jzb);
            if (textView4 != null) {
                textView4.setText(str3);
            }
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
                anchorId = room.getAnchorId();
            } else {
                anchorId = null;
            }
            IBaseUser iBaseUser2 = msg.f;
            if (iBaseUser2 != null) {
                idString = iBaseUser2.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(anchorId, idString)) {
                IBaseUser iBaseUser3 = msg.f;
                if (iBaseUser3 != null && (nickName = iBaseUser3.getNickName()) != null) {
                    str = nickName;
                }
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, str, 0, false, 6, (Object) null);
                if (iIndexOf$default != -1) {
                    String strSubstring = str3.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str3.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" <font color = '#FACE15'>");
                    sb.append(strSubstring2);
                    sb.append("</font> ");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strSubstring);
                    sb2.append(strRelease);
                    IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(msg.b, null);
                    if (iGiftLJIIIIZZ != null) {
                        name = iGiftLJIIIIZZ.getName();
                    } else {
                        name = null;
                    }
                    sb2.append(name);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    if (Build.VERSION.SDK_INT >= 24) {
                        spannedFromHtml = Html.fromHtml(strRelease2, 0);
                    } else {
                        spannedFromHtml = Html.fromHtml(strRelease2);
                    }
                    TextView textView5 = (TextView) LJIILJJIL(R.id.jzb);
                    if (textView5 != null) {
                        textView5.setText(spannedFromHtml);
                    }
                }
            }
        }
        if (!this.a) {
            if (this.v && this.w && !this.u) {
                ImageView imageView = (ImageView) LJIILJJIL(R.id.j2b);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                HSImageView hSImageView = (HSImageView) LJIILJJIL(R.id.j2b);
                NormalGiftMessage normalGiftMessage = this.h;
                if (normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null) {
                    trayRightImgV2 = trayInfo.getTrayRightImgV2();
                }
                ImageLoader.LJFF(hSImageView, trayRightImgV2);
            } else {
                ImageView imageView2 = (ImageView) LJIILJJIL(R.id.j2b);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
        }
        LJIILL();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d1  */
    @Override // X.AbstractC1638090scW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r9) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2.LJIIL(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):void");
    }

    public final void LJJIJIL(NormalGiftMessage normalGiftMessage) {
        PointF pointFLIZJ;
        boolean z;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        if (normalGiftMessage == null) {
            return;
        }
        List<String> list = normalGiftMessage.C;
        Intrinsics.checkNotNullExpressionValue(list, "getToUserIDs(...)");
        PointF pointF = this.R;
        C1637890scC c1637890scC = this.y;
        if (pointF != null && c1637890scC != null) {
            PointF pointF2 = new PointF();
            pointF2.x = pointF.x;
            pointF2.y = pointF.y;
            int i = this.z;
            int i2 = this.A;
            PointF pointF3 = new PointF();
            float f = i / 2.0f;
            double radians = Math.toRadians(c1637890scC.LIZIZ());
            if (c1637890scC.LIZIZ() == Integer.MIN_VALUE) {
                pointF3.x = pointF2.x;
                pointF3.y = pointF2.y - (i2 / 2.0f);
            } else {
                int iLIZIZ = c1637890scC.LIZIZ();
                if (-45 <= iLIZIZ && iLIZIZ < 46) {
                    pointF3.x = pointF2.x + f;
                    pointF3.y = (float) (pointF2.y - (Math.tan(radians) * f));
                } else {
                    int iLIZIZ2 = c1637890scC.LIZIZ();
                    if (45 <= iLIZIZ2 && iLIZIZ2 < 91) {
                        float f2 = pointF2.y - (i2 / 2.0f);
                        pointF3.y = f2;
                        pointF3.x = (float) (pointF2.x + (Math.abs(f2 / Math.sin(radians)) * Math.cos(radians)));
                    } else {
                        int iLIZIZ3 = c1637890scC.LIZIZ();
                        if (-90 <= iLIZIZ3 && iLIZIZ3 < -44) {
                            float f3 = pointF2.y + (i2 / 2.0f);
                            pointF3.y = f3;
                            pointF3.x = (float) (pointF2.x + (Math.abs(f3 / Math.sin(radians)) * Math.cos(radians)));
                        }
                    }
                }
            }
            this.V = pointF3;
            if (c1637890scC.LIZ() && list.size() == 1) {
                InterfaceC1637870scA interfaceC1637870scA = this.f6523O;
                if (interfaceC1637870scA != null) {
                    pointFLIZJ = interfaceC1637870scA.LIZJ(list.get(0));
                } else {
                    pointFLIZJ = null;
                }
                boolean zLJJIJ = LJJIJ(pointF2, pointFLIZJ, c1637890scC);
                if (c1637890scC.LIZIZ() != Integer.MIN_VALUE) {
                    z = true;
                } else {
                    z = false;
                }
                float fLIZ = 0.0f;
                if (zLJJIJ) {
                    View viewLJIILJJIL = LJIILJJIL(R.id.gqq);
                    if (viewLJIILJJIL != null) {
                        viewLJIILJJIL.setScaleX(-1.0f);
                    }
                    if (z) {
                        int i3 = -c1637890scC.LIZIZ();
                        int i4 = this.z;
                        int i5 = this.A;
                        if (pointFLIZJ != null) {
                            PointF pointF4 = new PointF();
                            double radians2 = Math.toRadians(i3);
                            float f4 = i4 / 2.0f;
                            if (i3 % 90 == 0) {
                                if (i3 < 0) {
                                    pointF4.x = pointF2.x;
                                    pointF4.y = pointF2.y - (i5 / 2);
                                } else if (i3 == 0) {
                                    pointF4.x = pointF2.x - f4;
                                    pointF4.y = pointF2.y;
                                } else {
                                    pointF4.x = pointF2.x;
                                    pointF4.y = pointF2.y + (i5 / 2);
                                }
                            } else {
                                pointF4.x = pointF2.x - f4;
                                pointF4.y = (float) (pointF2.y + ((Math.tan(radians2) * i4) / 2.0f));
                            }
                            fLIZ = C1638180scf.LIZ(pointF2, pointF4, pointFLIZJ);
                        }
                        this.V = C836470Wks.LIZ(((-180) - (-c1637890scC.LIZIZ())) + fLIZ, pointF2, this.z, this.A);
                        View viewLJIILJJIL2 = LJIILJJIL(R.id.gqq);
                        if (viewLJIILJJIL2 != null) {
                            viewLJIILJJIL2.setRotation(fLIZ);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("needFlip is true, webpAngle is ");
                        sb.append(c1637890scC.LIZIZ());
                        sb.append(", startPointFX is ");
                        PointF pointF5 = this.V;
                        if (pointF5 != null) {
                            fValueOf3 = Float.valueOf(pointF5.x);
                        } else {
                            fValueOf3 = null;
                        }
                        sb.append(fValueOf3);
                        sb.append(", startPointFY is ");
                        PointF pointF6 = this.V;
                        if (pointF6 != null) {
                            fValueOf4 = Float.valueOf(pointF6.y);
                        } else {
                            fValueOf4 = null;
                        }
                        sb.append(fValueOf4);
                        sb.append(", rotation is ");
                        sb.append(fLIZ);
                        C1638910sdq.LIZIZ("NormalGiftCombViewV2", StringBuilderCache.release(sb));
                        return;
                    }
                    PointF pointF7 = new PointF();
                    pointF7.x = pointF2.x - (this.z / 2.0f);
                    pointF7.y = pointF2.y - (this.A / 2.0f);
                    this.V = pointF7;
                    return;
                }
                View viewLJIILJJIL3 = LJIILJJIL(R.id.gqq);
                if (viewLJIILJJIL3 != null) {
                    viewLJIILJJIL3.setScaleX(1.0f);
                }
                if (z) {
                    int i6 = -c1637890scC.LIZIZ();
                    int i7 = this.z;
                    int i8 = this.A;
                    if (pointFLIZJ != null) {
                        double radians3 = Math.toRadians(i6);
                        float f5 = i7 / 2.0f;
                        PointF pointF8 = new PointF();
                        if (i6 % 90 == 0) {
                            if (i6 < 0) {
                                pointF8.x = pointF2.x;
                                pointF8.y = pointF2.y - (i8 / 2);
                            } else if (i6 == 0) {
                                pointF8.x = pointF2.x + f5;
                                pointF8.y = pointF2.y;
                            } else {
                                pointF8.x = pointF2.x;
                                pointF8.y = pointF2.y + (i8 / 2);
                            }
                        } else {
                            pointF8.x = pointF2.x + f5;
                            pointF8.y = (float) (pointF2.y + (Math.tan(radians3) * f5));
                        }
                        fLIZ = C1638180scf.LIZ(pointF2, pointF8, pointFLIZJ);
                    }
                    this.V = C836470Wks.LIZ((-c1637890scC.LIZIZ()) + fLIZ, pointF2, this.z, this.A);
                    View viewLJIILJJIL4 = LJIILJJIL(R.id.gqq);
                    if (viewLJIILJJIL4 != null) {
                        viewLJIILJJIL4.setRotation(fLIZ);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("needFlip is false, webpAngle is ");
                    sb2.append(c1637890scC.LIZIZ());
                    sb2.append(", startPointFX is ");
                    PointF pointF9 = this.V;
                    if (pointF9 != null) {
                        fValueOf = Float.valueOf(pointF9.x);
                    } else {
                        fValueOf = null;
                    }
                    sb2.append(fValueOf);
                    sb2.append(", startPointFY is ");
                    PointF pointF10 = this.V;
                    if (pointF10 != null) {
                        fValueOf2 = Float.valueOf(pointF10.y);
                    } else {
                        fValueOf2 = null;
                    }
                    sb2.append(fValueOf2);
                    sb2.append(", rotation is ");
                    sb2.append(fLIZ);
                    C1638910sdq.LIZIZ("NormalGiftCombViewV2", StringBuilderCache.release(sb2));
                    return;
                }
                PointF pointF11 = new PointF();
                pointF11.x = pointF2.x + (this.z / 2.0f);
                pointF11.y = pointF2.y - (this.A / 2.0f);
                this.V = pointF11;
            }
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJIILIIL(int i, int i2) {
        this.o.LIZLLL(i, i2, this);
    }

    public final void LJIIZILJ(IImageModel iImageModel, final Function0<Unit> function0) {
        List<String> urls;
        DraweeView draweeView;
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null && !urls.isEmpty() && (draweeView = (DraweeView) LJIILJJIL(R.id.gqq)) != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            List<String> urls2 = iImageModel.getUrls();
            Intrinsics.checkNotNullExpressionValue(urls2, "<get-urls>(...)");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((String) CollectionsKt___CollectionsKt.first((List) urls2));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QZh
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    function0.invoke();
                }
            });
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public final void LJJIL(final Function0 function0, boolean z) {
        View viewLJIILJJIL;
        Animator animator;
        Animator animator2 = this.U;
        if (animator2 != null && animator2.isRunning() && (animator = this.U) != null) {
            animator.cancel();
        }
        if (z) {
            viewLJIILJJIL = LJIILJJIL(R.id.j0h);
        } else {
            viewLJIILJJIL = LJIILJJIL(R.id.gqq);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLJIILJJIL, "alpha", 1.0f, 0.1f);
        this.U = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        Animator animator3 = this.U;
        if (animator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator3, new AnimatorListenerAdapter() { // from class: X.03ZZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    function0.invoke();
                }
            });
        }
        Animator animator4 = this.U;
        if (animator4 != null) {
            animator4.start();
        }
    }

    @Override // X.AbstractC1638090scW
    public final void LJII(C1638740sdZ c1638740sdZ, boolean z) {
        Integer numValueOf;
        Animator animatorLIZIZ;
        NormalGiftMessage normalGiftMessage;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPreEffect trayPreEffect;
        IImageModel preEffectImg;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        TrayPreEffect trayPreEffect2;
        IImageModel preEffectImg2;
        IImageModel trayRipple;
        final Long lValueOf;
        int i;
        int i2;
        int i3;
        IGiftMessage iGiftMessageLJIILLIIL3;
        GiftTrayInfo trayInfo3;
        TrayPreEffect trayPreEffect3;
        IGiftMessage iGiftMessageLJIILLIIL4;
        GiftTrayInfo trayInfo4;
        TrayPreEffect trayPreEffect4;
        IGiftMessage iGiftMessageLJIILLIIL5;
        GiftTrayInfo trayInfo5;
        TrayPreEffect trayPreEffect5;
        this.p = c1638740sdZ;
        NormalGiftMessage normalGiftMessage2 = this.h;
        if (normalGiftMessage2 != null && (iGiftMessageLJIILLIIL5 = normalGiftMessage2.LJIILLIIL()) != null && (trayInfo5 = iGiftMessageLJIILLIIL5.getTrayInfo()) != null && (trayPreEffect5 = trayInfo5.getTrayPreEffect()) != null) {
            numValueOf = Integer.valueOf(trayPreEffect5.getPreEffectSource());
        } else {
            numValueOf = null;
        }
        if (C1637980scL.LJFF(numValueOf) && (normalGiftMessage = this.h) != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPreEffect = trayInfo.getTrayPreEffect()) != null && (preEffectImg = trayPreEffect.getPreEffectImg()) != null && preEffectImg.isValid()) {
            NormalGiftMessage normalGiftMessage3 = this.h;
            if (normalGiftMessage3 != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage3.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPreEffect2 = trayInfo2.getTrayPreEffect()) != null && (preEffectImg2 = trayPreEffect2.getPreEffectImg()) != null && preEffectImg2.isValid()) {
                C1635410sYC c1635410sYC = this.T;
                NormalGiftMessage normalGiftMessage4 = this.h;
                if (normalGiftMessage4 != null && (iGiftMessageLJIILLIIL4 = normalGiftMessage4.LJIILLIIL()) != null && (trayInfo4 = iGiftMessageLJIILLIIL4.getTrayInfo()) != null && (trayPreEffect4 = trayInfo4.getTrayPreEffect()) != null) {
                    trayRipple = trayPreEffect4.getTrayRipple();
                } else {
                    trayRipple = null;
                }
                NormalGiftMessage normalGiftMessage5 = this.h;
                if (normalGiftMessage5 != null && (iGiftMessageLJIILLIIL3 = normalGiftMessage5.LJIILLIIL()) != null && (trayInfo3 = iGiftMessageLJIILLIIL3.getTrayInfo()) != null && (trayPreEffect3 = trayInfo3.getTrayPreEffect()) != null) {
                    lValueOf = Long.valueOf(trayPreEffect3.getTrayStartTime());
                } else {
                    lValueOf = null;
                }
                c1635410sYC.getClass();
                C1635000sXX c1635000sXX = c1635410sYC.LJIIJ;
                if (c1635000sXX != null) {
                    c1635000sXX.LIZIZ();
                }
                HSImageView hSImageView = c1635410sYC.LIZ;
                ViewGroup viewGroup = c1635410sYC.LIZIZ;
                TrayWaveControllerView trayWaveControllerView = c1635410sYC.LIZJ;
                InterfaceC1635130sXk interfaceC1635130sXk = c1635410sYC.LJIIIIZZ;
                boolean z2 = c1635410sYC.LJIIIZ;
                final C1635000sXX c1635000sXX2 = new C1635000sXX(hSImageView, viewGroup, trayWaveControllerView, interfaceC1635130sXk, z2, normalGiftMessage4);
                c1635410sYC.LJIIJ = c1635000sXX2;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                if (hSImageView != null) {
                    hSImageView.setController(null);
                    hSImageView.setVisibility(0);
                }
                if (trayWaveControllerView != null) {
                    trayWaveControllerView.LIZ();
                    trayWaveControllerView.a = new ArrayList();
                    trayWaveControllerView.b = new ArrayList();
                    float x = trayWaveControllerView.getX();
                    Context context = trayWaveControllerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C668810Q5c c668810Q5c = new C668810Q5c(context, trayRipple, z2);
                    if (z2) {
                        i = TrayWaveControllerView.d;
                    } else {
                        i = TrayWaveControllerView.c;
                    }
                    AnimatorSet animatorSetLIZ = c668810Q5c.LIZ(x + i, x, 1400L, 800L, 600L);
                    List<AnimatorSet> list = trayWaveControllerView.a;
                    if (list != null) {
                        ((ArrayList) list).add(animatorSetLIZ);
                    }
                    List<C668810Q5c> list2 = trayWaveControllerView.b;
                    if (list2 != null) {
                        ((ArrayList) list2).add(c668810Q5c);
                    }
                    Context context2 = trayWaveControllerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C668810Q5c c668810Q5c2 = new C668810Q5c(context2, trayRipple, z2);
                    if (z2) {
                        i2 = TrayWaveControllerView.f;
                    } else {
                        i2 = TrayWaveControllerView.e;
                    }
                    AnimatorSet animatorSetLIZ2 = c668810Q5c2.LIZ(x + i2, x, 1150L, 750L, 400L);
                    List<AnimatorSet> list3 = trayWaveControllerView.a;
                    if (list3 != null) {
                        ((ArrayList) list3).add(animatorSetLIZ2);
                    }
                    List<C668810Q5c> list4 = trayWaveControllerView.b;
                    if (list4 != null) {
                        ((ArrayList) list4).add(c668810Q5c2);
                    }
                    Context context3 = trayWaveControllerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    C668810Q5c c668810Q5c3 = new C668810Q5c(context3, trayRipple, z2);
                    if (z2) {
                        i3 = TrayWaveControllerView.h;
                    } else {
                        i3 = TrayWaveControllerView.g;
                    }
                    AnimatorSet animatorSetLIZ3 = c668810Q5c3.LIZ(x + i3, x, 850L, 600L, 250L);
                    List<AnimatorSet> list5 = trayWaveControllerView.a;
                    if (list5 != null) {
                        ((ArrayList) list5).add(animatorSetLIZ3);
                    }
                    List<C668810Q5c> list6 = trayWaveControllerView.b;
                    if (list6 != null) {
                        ((ArrayList) list6).add(c668810Q5c3);
                    }
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0sXU
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        C1635000sXX c1635000sXX3 = c1635000sXX2;
                        HSImageView hSImageView2 = c1635000sXX3.LIZ;
                        if (hSImageView2 != null) {
                            hSImageView2.setVisibility(8);
                        }
                        c1635000sXX3.LIZ(false);
                        AnimatedDrawable2 animatedDrawable2 = c1635000sXX3.LJI;
                        if (animatedDrawable2 != null) {
                            animatedDrawable2.stop();
                        }
                        c1635000sXX3.LJI = null;
                        booleanRef.element = true;
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        AnimatedDrawable2 animatedDrawable2;
                        long jLongValue;
                        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            final C1635000sXX c1635000sXX3 = c1635000sXX2;
                            Long l = lValueOf;
                            Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                            booleanRef2.element = true;
                            c1635000sXX3.LJI = animatedDrawable2;
                            FrescoHackExtKt.LIZIZ(animatedDrawable2);
                            AnimatedDrawable2 animatedDrawable22 = c1635000sXX3.LJI;
                            if (animatedDrawable22 != null) {
                                C913230ZlO.LIZ(animatedDrawable22, new ALambdaS557S0200000_32(c1635000sXX3, booleanRef3, 29), AFLambdaS330S0000000_32.get$arr$(153));
                            }
                            AnimatedDrawable2 animatedDrawable23 = c1635000sXX3.LJI;
                            if (animatedDrawable23 != null) {
                                animatedDrawable23.start();
                            }
                            ViewGroup viewGroup2 = c1635000sXX3.LIZIZ;
                            if (viewGroup2 != null) {
                                Runnable runnable = new Runnable() { // from class: X.0sXY
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1635000sXX3.LIZ(true);
                                        final TrayWaveControllerView trayWaveControllerView2 = c1635000sXX3.LIZJ;
                                        if (trayWaveControllerView2 != null) {
                                            trayWaveControllerView2.setVisibility(0);
                                            List<C668810Q5c> list7 = trayWaveControllerView2.b;
                                            if (list7 != null) {
                                                Iterator<T> it = list7.iterator();
                                                while (it.hasNext()) {
                                                    trayWaveControllerView2.addView((View) it.next());
                                                }
                                            }
                                            List<AnimatorSet> list8 = trayWaveControllerView2.a;
                                            if (list8 != null) {
                                                for (AnimatorSet animatorSet : list8) {
                                                    if (animatorSet != null) {
                                                        animatorSet.start();
                                                    }
                                                }
                                            }
                                            TimonTransmit.android_view_View_postDelayed(trayWaveControllerView2, new Runnable() { // from class: X.0sXa
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    trayWaveControllerView2.setVisibility(8);
                                                }
                                            }, 1400L);
                                        }
                                    }
                                };
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 2250;
                                }
                                TimonTransmit.android_view_View_postDelayed(viewGroup2, runnable, jLongValue);
                            }
                        }
                    }
                };
                if (viewGroup != null) {
                    TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0sXW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!booleanRef.element) {
                                C1635000sXX c1635000sXX3 = c1635000sXX2;
                                HSImageView hSImageView2 = c1635000sXX3.LIZ;
                                if (hSImageView2 != null) {
                                    hSImageView2.setVisibility(8);
                                }
                                c1635000sXX3.LIZ(false);
                                AnimatedDrawable2 animatedDrawable2 = c1635000sXX3.LJI;
                                if (animatedDrawable2 != null) {
                                    animatedDrawable2.stop();
                                }
                                c1635000sXX3.LJI = null;
                            }
                        }
                    }, 5000L);
                }
                if (hSImageView != null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(preEffectImg2.getUrls().get(0));
                    pipelineDraweeControllerBuilder.setAutoPlayAnimations(false);
                    hSImageView.setController(pipelineDraweeControllerBuilder.build());
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            animatorLIZIZ = getGiftEntryAnimDegrade();
        } else {
            animatorLIZIZ = this.o.LIZIZ(this, this.I);
        }
        this.e = animatorLIZIZ;
        if (animatorLIZIZ == null) {
            return;
        }
        animatorLIZIZ.start();
    }

    public final void LJIL(NormalGiftMessage normalGiftMessage, boolean z) {
        boolean zLJJIJ;
        boolean z2;
        int width;
        int i;
        Float fValueOf;
        Float fValueOf2;
        boolean z3;
        int multiSendEffectLevel;
        int iLIZIZ;
        String str;
        GiftTrayInfo trayInfo;
        DraweeView draweeView;
        DraweeController controller;
        Animatable animatable;
        PointF pointFLIZJ;
        List<String> list = normalGiftMessage.C;
        Intrinsics.checkNotNullExpressionValue(list, "getToUserIDs(...)");
        boolean zLIZ = false;
        if (list.size() == 1) {
            PointF pointF = this.R;
            InterfaceC1637870scA interfaceC1637870scA = this.f6523O;
            if (interfaceC1637870scA != null) {
                pointFLIZJ = interfaceC1637870scA.LIZJ(list.get(0));
            } else {
                pointFLIZJ = null;
            }
            zLJJIJ = LJJIJ(pointF, pointFLIZJ, this.y);
        } else {
            zLJJIJ = false;
        }
        LJJIJIL(normalGiftMessage);
        if (z && (draweeView = (DraweeView) LJIILJJIL(R.id.gqq)) != null && (controller = draweeView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
            animatable.start();
        }
        C1637970scK c1637970scK = normalGiftMessage.z;
        int type = 15;
        if (c1637970scK != null && c1637970scK.LIZIZ == 15) {
            InterfaceC1637870scA interfaceC1637870scA2 = this.f6523O;
            if (interfaceC1637870scA2 != null && interfaceC1637870scA2.LIZIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (zLJJIJ) {
                    i = this.M;
                } else {
                    int i2 = this.M;
                    View viewLJIILJJIL = LJIILJJIL(R.id.gqq);
                    if (viewLJIILJJIL != null) {
                        width = viewLJIILJJIL.getWidth();
                    } else {
                        width = 0;
                    }
                    i = i2 + width;
                }
                PointF pointF2 = new PointF(i, this.N);
                normalGiftMessage.e.getIdString();
                InterfaceC1637870scA interfaceC1637870scA3 = this.f6523O;
                if (interfaceC1637870scA3 != null) {
                    String strLJIJI = normalGiftMessage.LJIJI();
                    Intrinsics.checkNotNullExpressionValue(strLJIJI, "getUniqueKey(...)");
                    String fromUserId = normalGiftMessage.getFromUserId();
                    List<String> list2 = normalGiftMessage.C;
                    Intrinsics.checkNotNullExpressionValue(list2, "getToUserIDs(...)");
                    ILiteGiftProtocol iLiteGiftProtocol = normalGiftMessage.w;
                    if (iLiteGiftProtocol != null) {
                        type = iLiteGiftProtocol.getType();
                    }
                    if (normalGiftMessage.f6519m == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j = normalGiftMessage.G;
                    IGiftMessage iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
                    if (iGiftMessageLJIILLIIL != null) {
                        multiSendEffectLevel = iGiftMessageLJIILLIIL.getMultiSendEffectLevel();
                    } else {
                        multiSendEffectLevel = 0;
                    }
                    ILiteGiftProtocol iLiteGiftProtocol2 = normalGiftMessage.w;
                    C1637890scC c1637890scC = this.y;
                    if (c1637890scC != null) {
                        zLIZ = c1637890scC.LIZ();
                    }
                    C1637890scC c1637890scC2 = this.y;
                    if (c1637890scC2 != null) {
                        iLIZIZ = c1637890scC2.LIZIZ();
                    } else {
                        iLIZIZ = Integer.MIN_VALUE;
                    }
                    C671840QGt c671840QGt = new C671840QGt(strLJIJI, fromUserId, list2, type, z3, j, multiSendEffectLevel, null, 0L, "", iLiteGiftProtocol2, null, new C1637900scD(zLIZ, iLIZIZ));
                    C1637970scK c1637970scK2 = normalGiftMessage.z;
                    if (c1637970scK2 != null) {
                        str = c1637970scK2.LIZ;
                    } else {
                        str = null;
                    }
                    PointF pointF3 = this.V;
                    if (pointF3 == null) {
                        pointF3 = pointF2;
                    }
                    IGiftMessage iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL();
                    if (iGiftMessageLJIILLIIL2 != null) {
                        trayInfo = iGiftMessageLJIILLIIL2.getTrayInfo();
                    } else {
                        trayInfo = null;
                    }
                    interfaceC1637870scA3.LIZLLL(null, c671840QGt, null, str, null, new C671880QGx(pointF3, list, trayInfo));
                }
                if (this.V == null) {
                    C1638910sdq.LIZ("NormalGiftCombViewV2", "execute fly mic animation, pointF is " + pointF2.x + ", pointF is " + pointF2.y);
                    return;
                }
                StringBuilder sb = new StringBuilder("execute fly mic animation, startPointFX is ");
                PointF pointF4 = this.V;
                if (pointF4 != null) {
                    fValueOf = Float.valueOf(pointF4.x);
                } else {
                    fValueOf = null;
                }
                sb.append(fValueOf);
                sb.append(", startPointFY is ");
                PointF pointF5 = this.V;
                if (pointF5 != null) {
                    fValueOf2 = Float.valueOf(pointF5.y);
                } else {
                    fValueOf2 = null;
                }
                sb.append(fValueOf2);
                C1638910sdq.LIZ("NormalGiftCombViewV2", sb.toString());
                return;
            }
            C1638910sdq.LIZIZ("NormalGiftCombViewV2", "animService can not execute fly mic animation");
        }
    }

    public static boolean LJJIJ(PointF pointF, PointF pointF2, C1637890scC c1637890scC) {
        if (pointF2 == null || pointF == null || c1637890scC == null || !c1637890scC.LIZ() || pointF.x <= pointF2.x) {
            return false;
        }
        return true;
    }

    public final void LJIJ(ImageView imageView, IImageModel iImageModel, boolean z) {
        if (C1646420spx.LJFF()) {
            if (z) {
                ImageUtil.LJIIL(imageView, iImageModel);
                return;
            } else {
                ImageUtil.LJ(imageView, iImageModel, 0);
                return;
            }
        }
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS56S0210000_32(z, imageView, this, 2), 212));
    }

    public final Bitmap LJIJJ(int i, int i2, Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (bitmap != null) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Matrix matrix = new Matrix();
                matrix.postScale(i / width, i2 / height);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.nor.v.v2.nor10", "gnebit", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LJJIFFI(IImageModel iImageModel, final boolean z, final Function1<? super Bitmap, Unit> function1) {
        ResizeOptions resizeOptions;
        if (iImageModel == null) {
            return;
        }
        if (this.P) {
            int iLIZIZ = C1652420szd.LIZIZ(R.dimen.__res_0x7f070be9);
            resizeOptions = new ResizeOptions(iLIZIZ, iLIZIZ);
        } else {
            resizeOptions = null;
        }
        GiftImageLoader.LIZ.getClass();
        Single singleCreate = Single.create(new C1614300s09(iImageModel, resizeOptions, "live_gift_tray"));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleCreate.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.0sJv
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                float fLIZIZ;
                Bitmap bitmapLJIJJ;
                Bitmap bitmap = (Bitmap) obj;
                NormalGiftCombViewV2 normalGiftCombViewV2 = this.a;
                boolean z2 = z;
                if (normalGiftCombViewV2.a) {
                    fLIZIZ = C1621630sBy.LIZIZ(28.0f);
                } else if (normalGiftCombViewV2.f6525t && !normalGiftCombViewV2.u) {
                    fLIZIZ = C1621630sBy.LIZIZ(32.0f);
                } else if (GiftUtilsKt.LJIILLIIL()) {
                    fLIZIZ = C1621630sBy.LIZIZ(24.0f);
                } else {
                    fLIZIZ = C1621630sBy.LIZIZ(40.0f);
                }
                int i = (int) fLIZIZ;
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmapLJIJJ = normalGiftCombViewV2.LJIJJ(i, i, RevBitmapTranslateUtils.LIZ(bitmap));
                } else if (!z2) {
                    return;
                } else {
                    bitmapLJIJJ = normalGiftCombViewV2.LJIJJ(i, i, BitmapFactory.decodeResource(normalGiftCombViewV2.getResources(), R.drawable.__res_0x7f086940));
                }
                if (bitmapLJIJJ != null && !bitmapLJIJJ.isRecycled()) {
                    function1.invoke(bitmapLJIJJ);
                }
            }
        }, C1421050myS.a);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.j = disposableSubscribe;
    }

    public /* synthetic */ NormalGiftCombViewV2(Context context, boolean z, AbstractC955140aqz abstractC955140aqz, int i) {
        this(context, null, 0, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : abstractC955140aqz);
    }

    public final void LJJJ(final HSImageView hSImageView, HSImageView hSImageView2, IImageModel iImageModel, int i, IImageModel iImageModel2) {
        if (hSImageView2 != null) {
            hSImageView2.setController(null);
        }
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        if (iImageModel2 != null) {
            iImageModel = iImageModel2;
        }
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.08iX
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                HSImageView hSImageView3 = hSImageView;
                if (hSImageView3 != null) {
                    hSImageView3.setVisibility(4);
                }
            }
        };
        if (i <= 4) {
            if (C1646420spx.LJFF()) {
                LiveImageUtils.LJIILIIL(hSImageView2, iImageModel, new ImageLoadListener() { // from class: X.0QFN
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final /* synthetic */ void onFailed(IImageModel iImageModel3, Exception exc) {
                        ImageLoadListener.CC.$default$onFailed(this, iImageModel3, exc);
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
                    public final /* synthetic */ void onStarted(IImageModel iImageModel3) {
                        ImageLoadListener.CC.$default$onStarted(iImageModel3, this);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                    public final void onSuccess(IImageModel iImageModel3, int i2, int i3, boolean z) {
                        HSImageView hSImageView3 = hSImageView;
                        if (hSImageView3 != null) {
                            hSImageView3.setVisibility(4);
                        }
                    }
                });
                return;
            } else {
                this.f6522J = LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS477S0200000_4(hSImageView, hSImageView2, 5), 212), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(133), 212));
                return;
            }
        }
        List<String> urls = iImageModel.getUrls();
        if (urls == null || urls.size() < 1) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(iImageModel.getUrls().get(0));
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        if (hSImageView2 == null) {
            return;
        }
        hSImageView2.setController(abstractDraweeControllerBuild);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0sc8] */
    public NormalGiftCombViewV2(Context context, AttributeSet attributeSet, int i, boolean z, AbstractC955140aqz abstractC955140aqz) {
        InterfaceC1637730sbw c1635240sXv;
        Object objLJFF;
        boolean z2;
        boolean z3;
        Typeface typefaceCreateFromAsset;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = abstractC955140aqz;
        this.c = new LinkedHashMap();
        this.f = true;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.j = emptyDisposable;
        this.n = C1638780sdd.LIZ();
        if (z) {
            if (C1646420spx.LIZ()) {
                c1635240sXv = new InterfaceC1637730sbw() { // from class: X.0sY2
                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        float alpha;
                        if (view != null) {
                            alpha = view.getAlpha();
                        } else {
                            alpha = 0.0f;
                        }
                        ObjectAnimatorCompat objectAnimatorCompatLIZ = C1635340sY5.LIZ(view, "alpha", alpha, 1.0f);
                        objectAnimatorCompatLIZ.f = 200L;
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompatLIZ, new AnimatorListenerAdapter() { // from class: X.0sXe
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZ();
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZJ();
                                }
                            }
                        });
                        return objectAnimatorCompatLIZ;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZJ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        ObjectAnimatorCompat objectAnimatorCompatLIZ = C1635340sY5.LIZ(view, "alpha", 1.0f, 0.0f);
                        objectAnimatorCompatLIZ.f = 200L;
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompatLIZ, new AnimatorListenerAdapter() { // from class: X.0sY1
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZIZ();
                                }
                            }
                        });
                        return objectAnimatorCompatLIZ;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        ObjectAnimatorCompat objectAnimatorCompatLIZ = C1635340sY5.LIZ(view, "scaleY", 1.35f, 1.0f);
                        objectAnimatorCompatLIZ.f = 200L;
                        objectAnimatorCompatLIZ.g = new PathInterpolator(0.29f, 0.22f, 0.21f, 1.5f);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompatLIZ, new AnimatorListenerAdapter() { // from class: X.0sXl
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZLLL();
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LJ();
                                }
                            }
                        });
                        return objectAnimatorCompatLIZ;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final void LIZLLL(int i2, int i3, View view) {
                        if (view == null) {
                            return;
                        }
                        view.setX(0.0f);
                        view.setY(i3);
                        view.setAlpha(0.0f);
                    }
                };
            } else if (C1643510slG.LIZ() > 0) {
                c1635240sXv = new InterfaceC1637730sbw() { // from class: X.0sXs
                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        float alpha;
                        if (view != null) {
                            alpha = view.getAlpha();
                        } else {
                            alpha = 0.0f;
                        }
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(view, "alpha", alpha, 1.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(liveDegradeFpsAnimatorOfFloat);
                        animatorSet.setDuration(200L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXh
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZ();
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZJ();
                                }
                            }
                        });
                        return animatorSet;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZJ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(liveDegradeFpsAnimatorOfFloat);
                        animatorSet.setDuration(200L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXt
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZIZ();
                                }
                            }
                        });
                        return animatorSet;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(view, "scaleX", 1.35f, 1.0f);
                        LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat2 = LiveDegradeFpsAnimator.ofFloat(view, "scaleY", 1.35f, 1.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(liveDegradeFpsAnimatorOfFloat, liveDegradeFpsAnimatorOfFloat2);
                        animatorSet.setDuration(200L);
                        animatorSet.setInterpolator(new PathInterpolator(0.29f, 0.22f, 0.21f, 1.5f));
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXr
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZLLL();
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LJ();
                                }
                            }
                        });
                        return animatorSet;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final void LIZLLL(int i2, int i3, View view) {
                        if (view == null) {
                            return;
                        }
                        view.setX(0.0f);
                        view.setY(i3);
                        view.setAlpha(0.0f);
                    }
                };
            } else {
                c1635240sXv = new InterfaceC1637730sbw() { // from class: X.0sXo
                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        float alpha;
                        if (view != null) {
                            alpha = view.getAlpha();
                        } else {
                            alpha = 0.0f;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", alpha, 1.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat);
                        animatorSet.setDuration(200L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXg
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZ();
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZJ();
                                }
                            }
                        });
                        return animatorSet;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZJ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat);
                        animatorSet.setDuration(200L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXp
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZIZ();
                                }
                            }
                        });
                        return animatorSet;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final Animator LIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.35f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.35f, 1.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.setDuration(200L);
                        animatorSet.setInterpolator(new PathInterpolator(0.29f, 0.22f, 0.21f, 1.5f));
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0sXn
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LIZLLL();
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                                if (interfaceC1635130sXk2 != null) {
                                    interfaceC1635130sXk2.LJ();
                                }
                            }
                        });
                        return animatorSet;
                    }

                    @Override // X.InterfaceC1637730sbw
                    public final void LIZLLL(int i2, int i3, View view) {
                        if (view == null) {
                            return;
                        }
                        view.setX(0.0f);
                        view.setY(i3);
                        view.setAlpha(0.0f);
                    }
                };
            }
        } else if (C1646420spx.LIZ()) {
            c1635240sXv = new C1635330sY4();
        } else if (C1643510slG.LIZ() > 0) {
            c1635240sXv = new C1635270sXy();
        } else {
            c1635240sXv = new C1635240sXv();
        }
        this.o = c1635240sXv;
        this.v = ((Boolean) C1638650sdQ.LJIILLIIL.getValue(null, C1638650sdQ.LIZ[15])).booleanValue();
        this.x = true;
        this.G = new InterfaceC1637930scG() { // from class: X.0sc8
            @Override // X.InterfaceC1637930scG
            public final void LIZ(final SeriesTrayInfo seriesTray, final boolean z4) {
                final boolean z5;
                C1637880scB c1637880scB;
                Intrinsics.checkNotNullParameter(seriesTray, "seriesTray");
                final NormalGiftCombViewV2 normalGiftCombViewV2 = this.LIZ;
                normalGiftCombViewV2.getClass();
                if (seriesTray.getDuration() <= 400 && (c1637880scB = normalGiftCombViewV2.E) != null) {
                    c1637880scB.LIZ();
                }
                IImageModel dynamicImage = seriesTray.getDynamicImage();
                if (dynamicImage != null && dynamicImage.isValid() && !normalGiftCombViewV2.a) {
                    View viewLJIILJJIL = normalGiftCombViewV2.LJIILJJIL(R.id.j0h);
                    if (viewLJIILJJIL != null && viewLJIILJJIL.getVisibility() == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    normalGiftCombViewV2.LJIIZILJ(dynamicImage, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2$loadNextSeriesIcon$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            if (!z4) {
                                NormalGiftCombViewV2 normalGiftCombViewV22 = normalGiftCombViewV2;
                                normalGiftCombViewV22.LJJIL(new ALambdaS557S0200000_32(normalGiftCombViewV22, seriesTray, 28), z5);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                IImageModel staticImage = seriesTray.getStaticImage();
                if (staticImage != null && staticImage.isValid()) {
                    normalGiftCombViewV2.LJJIFFI(staticImage, z4, new ALambdaS56S0210000_32(z4, normalGiftCombViewV2, seriesTray, 3));
                }
            }
        };
        this.I = new NormalGiftCombViewV2$normalGiftAnimationCallback$1(this);
        this.M = -1;
        this.N = -1;
        this.f6523O = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getInteractAnimationService();
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1637810sc4.class);
        } else {
            objLJFF = null;
        }
        C1637810sc4 c1637810sc4 = (C1637810sc4) objLJFF;
        if (c1637810sc4 != null && c1637810sc4.b.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        this.P = ((Boolean) GiftImageLoader.LJIIIZ.getValue()).booleanValue();
        this.Q = new ALambdaS863S0100000_32(this, 163);
        this.T = new C1635410sYC();
        if (z) {
            GiftNitaViewInfo giftNitaViewInfo = GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V2_LANDSCAPE_SPLIT;
            if (z2) {
                if (c1637810sc4 != null) {
                    c1637810sc4.LIZIZ(this, giftNitaViewInfo);
                    c1637810sc4.LIZJ(giftNitaViewInfo);
                }
            } else {
                LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4240, this);
            }
            this.S = 0;
            this.z = 0;
            this.A = 0;
        } else {
            if (getPreviewData() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.u = z3;
            int iLIZ = C20866216eH.LIZ();
            InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
            interfaceC1644660sn7DO0.LIZ();
            if (interfaceC1644660sn7DO0.LIZIZ(iLIZ, 4) && !z3) {
                this.f6525t = true;
                GiftNitaViewInfo giftNitaViewInfo2 = GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V3_PK;
                if (z2) {
                    if (c1637810sc4 != null) {
                        c1637810sc4.LIZIZ(this, giftNitaViewInfo2);
                        c1637810sc4.LIZJ(giftNitaViewInfo2);
                    }
                } else {
                    LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4242, this);
                }
                this.S = (C1621630sBy.LIZJ(138.0f) - C1621630sBy.LIZJ(40.0f)) + C1621630sBy.LIZJ(12.0f);
                this.z = C1621630sBy.LIZJ(40.0f);
                this.A = C1621630sBy.LIZJ(40.0f);
                LJIILLIIL(true);
            } else {
                interfaceC1644660sn7DO0.LJFF();
                if (interfaceC1644660sn7DO0.LIZIZ(iLIZ, 64) && !z3) {
                    this.f6525t = true;
                    GiftNitaViewInfo giftNitaViewInfo3 = GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V3_PK;
                    if (z2) {
                        if (c1637810sc4 != null) {
                            c1637810sc4.LIZIZ(this, giftNitaViewInfo3);
                            c1637810sc4.LIZJ(giftNitaViewInfo3);
                        }
                    } else {
                        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4242, this);
                    }
                    this.S = (C1621630sBy.LIZJ(12.0f) + C1621630sBy.LIZJ(138.0f)) - C1621630sBy.LIZJ(40.0f);
                    this.z = C1621630sBy.LIZJ(40.0f);
                    this.A = C1621630sBy.LIZJ(40.0f);
                    LJIILLIIL(true);
                } else if (GiftUtilsKt.LJIILLIIL()) {
                    LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4243, this);
                } else if (GiftUtilsKt.LJIIJJI() && !z3) {
                    this.f6525t = true;
                    GiftNitaViewInfo giftNitaViewInfo4 = GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V3_PK;
                    if (z2) {
                        if (c1637810sc4 != null) {
                            c1637810sc4.LIZIZ(this, giftNitaViewInfo4);
                            c1637810sc4.LIZJ(giftNitaViewInfo4);
                        }
                    } else {
                        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4242, this);
                    }
                    this.S = (C1621630sBy.LIZJ(12.0f) + C1621630sBy.LIZJ(138.0f)) - C1621630sBy.LIZJ(40.0f);
                    this.z = C1621630sBy.LIZJ(40.0f);
                    this.A = C1621630sBy.LIZJ(40.0f);
                    LJIILLIIL(true);
                } else {
                    GiftNitaViewInfo giftNitaViewInfo5 = GiftNitaViewInfo.TTLIVE_VIEW_GIFT_NORMAL_V3;
                    if (z2) {
                        if (c1637810sc4 != null) {
                            c1637810sc4.LIZIZ(this, giftNitaViewInfo5);
                            c1637810sc4.LIZJ(giftNitaViewInfo5);
                        }
                    } else {
                        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4241, this);
                    }
                    this.S = (C1621630sBy.LIZJ(12.0f) + C1621630sBy.LIZJ(168.0f)) - C1621630sBy.LIZJ(50.0f);
                    this.z = C1621630sBy.LIZJ(50.0f);
                    this.A = C1621630sBy.LIZJ(50.0f);
                    LJIILLIIL(false);
                }
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.udz);
        this.H = textView;
        View viewLJIILJJIL = LJIILJJIL(R.id._3z5_res_0x7f0ac27a);
        if (viewLJIILJJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL, new ACListenerS53S0100000_16(this, 13));
        }
        if (!z) {
            View viewLJIILJJIL2 = LJIILJJIL(R.id.r_q_res_0x7f0a78e4);
            if (viewLJIILJJIL2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL2, new ACListenerS53S0100000_16(this, 14));
            }
            View viewLJIILJJIL3 = LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
            if (viewLJIILJJIL3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL3, new ACListenerS53S0100000_16(this, 15));
            }
            View viewLJIILJJIL4 = LJIILJJIL(R.id.hq__res_0x7f0a35f8);
            if (viewLJIILJJIL4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL4, new ACListenerS44S0200000_32(this, context, 1));
            }
            ACListenerS44S0200000_32 aCListenerS44S0200000_32 = new ACListenerS44S0200000_32(this, context, 2);
            View viewLJIILJJIL5 = LJIILJJIL(R.id.h17);
            if (viewLJIILJJIL5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL5, aCListenerS44S0200000_32);
            }
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS44S0200000_32);
            }
        }
        if (!GiftUtilsKt.LJIJI()) {
            try {
                if (z2 && c1637810sc4 != null) {
                    typefaceCreateFromAsset = c1637810sc4.LIZ(context);
                } else {
                    typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "font/ttlive_base_gift_combo_font.ttf");
                }
                TextView textView2 = (TextView) LJIILJJIL(R.id.d9a);
                if (textView2 != null) {
                    textView2.setTypeface(typefaceCreateFromAsset);
                }
                TextView textView3 = (TextView) LJIILJJIL(R.id.d83);
                if (textView3 != null) {
                    textView3.setTypeface(typefaceCreateFromAsset);
                }
                TextView textView4 = (TextView) LJIILJJIL(R.id.j_k_res_0x7f0a458c);
                if (textView4 != null) {
                    textView4.setTypeface(typefaceCreateFromAsset);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.nor10", "<i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C21223317um.LIZJ(4, "NormalGiftCombViewV2", O.C("load font asset exception: ", e.getMessage()), null);
            }
        }
        if (PadConfigUtils.LIZJ()) {
            View viewLJIILJJIL6 = LJIILJJIL(R.id.r_r_res_0x7f0a78e5);
            if (viewLJIILJJIL6 != null) {
                LayoutParamExtensionsKt.LJIIL(viewLJIILJJIL6, C1621630sBy.LIZJ(20.0f));
            }
            View viewLJIILJJIL7 = LJIILJJIL(R.id.hq__res_0x7f0a35f8);
            if (viewLJIILJJIL7 != null) {
                LayoutParamExtensionsKt.LJIIL(viewLJIILJJIL7, C1621630sBy.LIZJ(8.0f));
            }
            this.S -= C1621630sBy.LIZJ(8.0f);
        }
        C1635410sYC c1635410sYC = this.T;
        HSImageView hSImageView = (HSImageView) LJIILJJIL(R.id.hq__res_0x7f0a35f8);
        ViewGroup viewGroup = (ViewGroup) LJIILJJIL(R.id.r_r_res_0x7f0a78e5);
        TrayWaveControllerView trayWaveControllerView = (TrayWaveControllerView) LJIILJJIL(R.id._49m_res_0x7f0aca49);
        View viewLJIILJJIL8 = LJIILJJIL(R.id.d8y);
        View viewLJIILJJIL9 = LJIILJJIL(R.id.j90);
        View viewLJIILJJIL10 = LJIILJJIL(R.id._0sd_res_0x7f0aae5c);
        HSImageView hSImageView2 = (HSImageView) LJIILJJIL(R.id.h17);
        TextView textView5 = this.H;
        LJIILJJIL(R.id.r_p_res_0x7f0a78e3);
        LJIILJJIL(R.id.r_q_res_0x7f0a78e4);
        NormalGiftCombViewV2$normalGiftAnimationCallback$1 normalGiftCombViewV2$normalGiftAnimationCallback$1 = this.I;
        boolean z4 = this.f6525t && !this.u;
        c1635410sYC.LIZ = hSImageView;
        c1635410sYC.LIZIZ = viewGroup;
        c1635410sYC.LIZJ = trayWaveControllerView;
        c1635410sYC.LJFF = viewLJIILJJIL8;
        c1635410sYC.LJII = viewLJIILJJIL9;
        c1635410sYC.LJI = viewLJIILJJIL10;
        c1635410sYC.LIZLLL = hSImageView2;
        c1635410sYC.LJ = textView5;
        c1635410sYC.LJIIIIZZ = normalGiftCombViewV2$normalGiftAnimationCallback$1;
        c1635410sYC.LJIIIZ = z4;
    }
}
