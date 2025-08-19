package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo;

import X.C040M;
import X.C0AJ7;
import X.C0XNL;
import X.C10951049y;
import X.C1486800ogV;
import X.C15O4;
import X.C15OF;
import X.C1621630sBy;
import X.C1644710snC;
import X.C1645240so3;
import X.C1649330sue;
import X.C1650630swk;
import X.C21223317um;
import X.InterfaceC1486810ogW;
import Y.AConsumerS124S0100000_37;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.ComboHintInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.ExtraComboHint;
import com.bytedance.android.livesdk.gift.model.ExtraComboHintData;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.ComboProgressAnimationViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ComboProgressAnimationViewNew extends FrameLayout {
    public int a;
    public AnimatorSet b;
    public AnimatorSet c;
    public AnimatorSet d;
    public AnimatorSet e;
    public boolean f;
    public boolean g;
    public final int h;
    public boolean i;
    public final ArrayList<C1644710snC> j;
    public ILiteGiftProtocol k;
    public IGiftBuffInfo l;

    /* renamed from: m, reason: collision with root package name */
    public DIYGiftCardInfo f6467m;
    public boolean n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public final Map<Integer, Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6468t;
    public ExtraComboHintData u;
    public ExtraComboHint v;
    public final HSImageView w;
    public final View x;
    public final TextView y;

    public final IGiftBuffInfo getBuffInfo() {
        return this.l;
    }

    public final int getComboButtonStyle() {
        return this.p;
    }

    public final DIYGiftCardInfo getDiyInfo() {
        return this.f6467m;
    }

    public final ILiteGiftProtocol getGift() {
        return this.k;
    }

    private final C0AJ7 getTargetGiftComboHint() {
        IGiftBuffInfo iGiftBuffInfo = this.l;
        if (iGiftBuffInfo != null) {
            IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftBuffInfo.getBuffGiftId(), null);
            if (iGiftLJIIIIZZ == null) {
                return null;
            }
            return C1645240so3.LIZ(iGiftLJIIIIZZ);
        }
        ILiteGiftProtocol iLiteGiftProtocol = this.k;
        if (iLiteGiftProtocol == null) {
            return null;
        }
        return C1645240so3.LIZ(iLiteGiftProtocol);
    }

    public final void LIZ() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.b;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.b;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Long lValueOf;
        ILiteGiftProtocol iLiteGiftProtocol = this.k;
        if (iLiteGiftProtocol != null) {
            lValueOf = Long.valueOf(iLiteGiftProtocol.getId());
        } else {
            lValueOf = null;
        }
        LJIIIZ(lValueOf);
        super.onDetachedFromWindow();
        Disposable disposable = this.f6468t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJ() {
        if (this.a > this.h && !this.i) {
            HSImageView hSImageView = this.w;
            if (hSImageView != null) {
                hSImageView.setScaleX(0.0f);
            }
            HSImageView hSImageView2 = this.w;
            if (hSImageView2 != null) {
                hSImageView2.setScaleY(0.0f);
            }
        }
        Object systemService = getContext().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(50L);
    }

    public final void LJI() {
        Disposable disposable = this.f6468t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f6468t = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 54), 15), new AConsumerS124S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(123), 15));
    }

    private final List<ExtraComboHint> getComboHintList() {
        Object objLJFF;
        GiftExtraInfo giftExtraInfoLJIIJ;
        ComboHintInfo comboHintInfo;
        GiftExtraInfo giftExtraInfoLJIIJ2;
        ComboHintInfo comboHintInfo2;
        List<ExtraComboHint> comboHintList;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
        } else {
            objLJFF = null;
        }
        GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
        if (giftExtraRepo == null) {
            return null;
        }
        IGiftBuffInfo iGiftBuffInfo = this.l;
        if (iGiftBuffInfo != null && (giftExtraInfoLJIIJ2 = giftExtraRepo.LJIIJ(iGiftBuffInfo.getBuffGiftId())) != null && (comboHintInfo2 = giftExtraInfoLJIIJ2.getComboHintInfo()) != null && (comboHintList = comboHintInfo2.getComboHintList()) != null) {
            return comboHintList;
        }
        DIYGiftCardInfo dIYGiftCardInfo = this.f6467m;
        if (dIYGiftCardInfo != null) {
            ComboHintInfo comboHintInfo3 = dIYGiftCardInfo.getComboHintInfo();
            if (comboHintInfo3 == null) {
                return null;
            }
            return comboHintInfo3.getComboHintList();
        }
        ILiteGiftProtocol iLiteGiftProtocol = this.k;
        if (iLiteGiftProtocol == null || (giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(iLiteGiftProtocol.getId())) == null || (comboHintInfo = giftExtraInfoLJIIJ.getComboHintInfo()) == null) {
            return null;
        }
        return comboHintInfo.getComboHintList();
    }

    public final void LJFF() {
        Long lValueOf;
        this.a = 0;
        this.g = false;
        HSImageView hSImageView = this.w;
        if (hSImageView != null) {
            hSImageView.setScaleX(0.0f);
        }
        HSImageView hSImageView2 = this.w;
        if (hSImageView2 != null) {
            hSImageView2.setScaleY(0.0f);
        }
        LIZ();
        ((LinkedHashMap) this.s).clear();
        ILiteGiftProtocol iLiteGiftProtocol = this.k;
        if (iLiteGiftProtocol != null) {
            lValueOf = Long.valueOf(iLiteGiftProtocol.getId());
        } else {
            lValueOf = null;
        }
        LJIIIZ(lValueOf);
        View view = this.x;
        if (view != null) {
            view.setVisibility(8);
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            C10951049y.LIZ(animatorSet);
        }
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            C10951049y.LIZ(animatorSet2);
        }
        AnimatorSet animatorSet3 = this.d;
        if (animatorSet3 != null) {
            C10951049y.LIZ(animatorSet3);
        }
        AnimatorSet animatorSet4 = this.b;
        if (animatorSet4 != null) {
            C10951049y.LIZ(animatorSet4);
        }
    }

    public final void setBuffInfo(IGiftBuffInfo iGiftBuffInfo) {
        this.l = iGiftBuffInfo;
    }

    public final void setDiyInfo(DIYGiftCardInfo dIYGiftCardInfo) {
        this.f6467m = dIYGiftCardInfo;
    }

    public final void setGroupSend(boolean z) {
        this.n = z;
    }

    public final void setSeriesSend(boolean z) {
        this.o = z;
    }

    public final void LJIIIZ(Long l) {
        if (l != null) {
            long jLongValue = l.longValue();
            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserId);
            sb.append(jLongValue);
            String strRelease = StringBuilderCache.release(sb);
            HashMap<String, Boolean> mapLJIIIIZZ = C1649330sue.LJIIIIZZ();
            mapLJIIIIZZ.put(strRelease, Boolean.valueOf(this.q));
            C1649330sue.LJLI.setValue(null, C1649330sue.LIZ[75], mapLJIIIIZZ);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.new67.com206", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_newcombo_ComboProgressAnimationViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setComboButtonStyle(int i) {
        Drawable drawableLJIIJJI;
        this.p = i;
        View view = this.x;
        if (view != null) {
            if (i == 1) {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086851);
                Intrinsics.checkNotNull(drawableLJIIJJI);
            } else {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086833);
                Intrinsics.checkNotNull(drawableLJIIJJI);
            }
            view.setBackground(drawableLJIIJJI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0103 A[EDGE_INSN: B:100:0x0103->B:80:0x0103 BREAK  A[LOOP:2: B:53:0x00ad->B:74:0x00f0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0054 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setGift(com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r10) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.ComboProgressAnimationViewNew.setGift(com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol):void");
    }

    public static int LIZIZ(int i, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            int iMin = 99999;
            while (it.hasNext()) {
                ExtraComboHintData extraComboHintData = (ExtraComboHintData) it.next();
                if (extraComboHintData.getCount() > i) {
                    iMin = Math.min(iMin, ((int) extraComboHintData.getCount()) - i);
                }
            }
            if (iMin != 99999) {
                return iMin;
            }
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboProgressAnimationViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<C1644710snC> arrayList = new ArrayList<>();
        this.j = arrayList;
        this.s = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d380e, this);
        this.w = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yrn);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d86);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d83);
        this.y = textView;
        int size = GiftManagerKt.LJIILL().size();
        if (size > 0) {
            this.h = GiftManagerKt.LJIILL().get(size - 1).LIZ;
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(GiftManagerKt.LJIILL());
        }
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "font/ttlive_gift_combo_opt.ttf");
            if (textView != null) {
                textView.setTypeface(typefaceCreateFromAsset);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.new67.com206", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load font asset exception: ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "ComboProgressAnimationViewNew", StringBuilderCache.release(sb), null);
        }
    }

    public final void LJII(long j, boolean z) {
        AnimatorSet animatorSet;
        View view = this.x;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        if (!z && (animatorSet = this.b) != null && animatorSet.isRunning()) {
            return;
        }
        AnimatorSet animatorSet2 = this.d;
        if (animatorSet2 != null) {
            C10951049y.LIZ(animatorSet2);
        }
        View view2 = this.x;
        if (view2 == null) {
            return;
        }
        AnimatorSet animatorSetLIZJ = C15OF.LIZJ(view2, 0.0f, 1.05f);
        animatorSetLIZJ.setDuration(250L);
        animatorSetLIZJ.setStartDelay(j);
        animatorSetLIZJ.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(view2, 1.05f, 1.0f);
        animatorSetLIZJ2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.setStartDelay(j);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(250L);
        objectAnimatorOfFloat2.setStartDelay(j + 1000);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSetLIZJ, animatorSetLIZJ2);
        AnimatorSet animatorSet4 = new AnimatorSet();
        final ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 296);
        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new C15O4() { // from class: X.15O3
            public DelegateAnimatorListener _d_p;

            @Override // X.C15O4, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                aLambdaS916S0100000_32.invoke(animation);
            }
        });
        this.c = animatorSet4;
        AnimatorSet animatorSet5 = new AnimatorSet();
        C15OF.LIZ(animatorSet5, new ALambdaS921S0100000_37(this, 55));
        this.d = animatorSet5;
        AnimatorSet animatorSet6 = this.c;
        if (animatorSet6 != null) {
            animatorSet6.playTogether(animatorSet3, objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet7 = this.d;
        if (animatorSet7 != null) {
            animatorSet7.play(objectAnimatorOfFloat2);
        }
        AnimatorSet animatorSet8 = this.c;
        if (animatorSet8 != null) {
            animatorSet8.start();
        }
        AnimatorSet animatorSet9 = this.d;
        if (animatorSet9 == null) {
            return;
        }
        animatorSet9.start();
    }

    public final void LJIIIIZZ(final boolean z, final boolean z2) {
        this.i = z;
        LIZ();
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            C10951049y.LIZ(animatorSet);
        }
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null) {
            C10951049y.LIZ(animatorSet2);
        }
        AnimatorSet animatorSet3 = this.d;
        if (animatorSet3 != null) {
            C10951049y.LIZ(animatorSet3);
        }
        HSImageView hSImageView = this.w;
        View view = this.x;
        if (hSImageView != null && view != null) {
            TextView textView = this.y;
            if (textView != null) {
                textView.setScaleX(1.0f);
            }
            TextView textView2 = this.y;
            if (textView2 != null) {
                textView2.setScaleY(1.0f);
            }
            HSImageView hSImageView2 = this.w;
            if (hSImageView2 != null) {
                hSImageView2.setScaleX(0.0f);
            }
            HSImageView hSImageView3 = this.w;
            if (hSImageView3 != null) {
                hSImageView3.setScaleY(1.0f);
            }
            AnimatorSet animatorSetLIZJ = C15OF.LIZJ(view, 1.0f, 0.0f);
            animatorSetLIZJ.setDuration(150L);
            animatorSetLIZJ.setInterpolator(new PathInterpolator(0.26f, 0.0f, 0.6f, 0.2f));
            C15OF.LIZ(animatorSetLIZJ, new ALambdaS921S0100000_37(this, 57));
            AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(hSImageView, 0.0f, 1.05f);
            animatorSetLIZJ2.setStartDelay(100L);
            animatorSetLIZJ2.setDuration(250L);
            animatorSetLIZJ2.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
            AnimatorSet animatorSetLIZJ3 = C15OF.LIZJ(hSImageView, 1.05f, 1.0f);
            animatorSetLIZJ3.setDuration(200L);
            animatorSetLIZJ3.setStartDelay(350L);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hSImageView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setStartDelay(100L);
            objectAnimatorOfFloat.setDuration(250L);
            AnimatorSet animatorSetLIZJ4 = C15OF.LIZJ(hSImageView, 1.0f, 0.0f);
            animatorSetLIZJ4.setDuration(150L);
            animatorSetLIZJ4.setStartDelay(1100L);
            animatorSetLIZJ4.setInterpolator(new PathInterpolator(0.26f, 0.0f, 0.6f, 0.2f));
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(animatorSetLIZJ, animatorSetLIZJ2, animatorSetLIZJ3, objectAnimatorOfFloat, animatorSetLIZJ4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new C040M() { // from class: X.0szH
                public DelegateAnimatorListener _d_p;

                @Override // X.C040M, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    int size;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.a;
                    if (comboProgressAnimationViewNew.g && z && (size = GiftManagerKt.LJIILL().size()) > 0) {
                        ImageLoader.LJIIIIZZ(comboProgressAnimationViewNew.w, GiftManagerKt.LJIILL().get(size - 1).LIZIZ, new ImageLoadListener() { // from class: X.0szE
                            public final /* synthetic */ boolean LIZIZ = true;

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final void onFailed(IImageModel iImageModel, Exception exc) {
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                                ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z3) {
                                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z3);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                                ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z3) {
                                float f;
                                HSImageView hSImageView4 = comboProgressAnimationViewNew.w;
                                ViewGroup.LayoutParams layoutParams = null;
                                if (hSImageView4 != null && hSImageView4.getLayoutParams() != null) {
                                    float f2 = i / i2;
                                    HSImageView hSImageView5 = comboProgressAnimationViewNew.w;
                                    if (hSImageView5 != null && (layoutParams = hSImageView5.getLayoutParams()) != null) {
                                        layoutParams.height = (int) comboProgressAnimationViewNew.getContext().getResources().getDimension(R.dimen.__res_0x7f070bb8);
                                        layoutParams.width = (int) (layoutParams.height * f2);
                                    }
                                    HSImageView hSImageView6 = comboProgressAnimationViewNew.w;
                                    if (hSImageView6 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView6, layoutParams);
                                    }
                                }
                                if (!C1638080scV.LJ()) {
                                    if (new SecureRandom().nextInt(10) % 2 == 0) {
                                        f = -5.0f;
                                    } else {
                                        f = 5.0f;
                                    }
                                    HSImageView hSImageView7 = comboProgressAnimationViewNew.w;
                                    if (hSImageView7 != null) {
                                        hSImageView7.setRotation(f);
                                    }
                                }
                                if (this.LIZIZ) {
                                    comboProgressAnimationViewNew.LJIIIIZZ(false, false);
                                }
                            }
                        });
                    }
                    if (z2) {
                        this.a.f = false;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z3) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z3);
                    this.a.getClass();
                    if (z2) {
                        this.a.f = true;
                    }
                    final ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.a;
                    HSImageView hSImageView4 = comboProgressAnimationViewNew.w;
                    if (hSImageView4 != null) {
                        TimonTransmit.android_view_View_postDelayed(hSImageView4, new Runnable() { // from class: X.0zU1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                comboProgressAnimationViewNew.LJII(100L, true);
                            }
                        }, 1100L);
                    }
                }
            });
            this.b = animatorSet4;
            animatorSet4.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 1194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.ComboProgressAnimationViewNew.LIZLLL(int, int):void");
    }

    public final void LIZJ(final ExtraComboHintData each, final int i, final int i2, final String showTime) {
        Intrinsics.checkNotNullParameter(each, "each");
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        ImageLoader.LJIIIIZZ(this.w, each.getHintImg(), new ImageLoadListener() { // from class: X.0sz5
            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onFailed(IImageModel iImageModel, Exception exc) {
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
            public final void onStarted(IImageModel iImageModel) {
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onSuccess(IImageModel iImageModel, int i3, int i4, boolean z) {
                float f;
                ViewGroup.LayoutParams layoutParams;
                HSImageView hSImageView = this.LIZ.w;
                Long lValueOf = null;
                if (hSImageView != null && hSImageView.getLayoutParams() != null) {
                    float f2 = i3 / i4;
                    HSImageView hSImageView2 = this.LIZ.w;
                    if (hSImageView2 != null) {
                        layoutParams = hSImageView2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = (int) this.LIZ.getContext().getResources().getDimension(R.dimen.__res_0x7f070bb8);
                            layoutParams.width = (int) (layoutParams.height * f2);
                        }
                    } else {
                        layoutParams = null;
                    }
                    HSImageView hSImageView3 = this.LIZ.w;
                    if (hSImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                    }
                }
                if (!C1638080scV.LJ()) {
                    if (new SecureRandom().nextInt(10) % 2 == 0) {
                        f = -5.0f;
                    } else {
                        f = 5.0f;
                    }
                    HSImageView hSImageView4 = this.LIZ.w;
                    if (hSImageView4 != null) {
                        hSImageView4.setRotation(f);
                    }
                }
                this.LIZ.LJIIIIZZ(true, true);
                ILiteGiftProtocol gift = this.LIZ.getGift();
                if (gift != null) {
                    lValueOf = Long.valueOf(gift.getId());
                }
                C1645650soi.LJIILL(i, Integer.valueOf(i2), lValueOf, showTime, each.getName());
            }
        });
    }
}
