package X;

import Y.AObjectS521S0100000_43;
import android.graphics.drawable.Animatable;
import android.os.Message;
import android.text.TextUtils;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17AO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AO {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C17AO.class, "ANIM_GAP_MILLS", "getANIM_GAP_MILLS()J", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C17AO.class, "TOOLBAR_PK_LEAD_ANIM_FIX", "getTOOLBAR_PK_LEAD_ANIM_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("toolbar_pk_entrance_anim_gap_mills", 600L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("toolbar_pk_lead_anim_fix", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }

    public static final C17AP LIZ(LottieAnimationView view, String str, InterfaceC212565180i interfaceC212565180i) {
        Intrinsics.checkNotNullParameter(view, "view");
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.02VN
            {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Runnable runnable;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        Object obj = msg.obj;
                        if ((obj instanceof Runnable) && (runnable = (Runnable) obj) != null) {
                            runnable.run();
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ToolbarButtonHelperKt_loadGiftImage_handler");
        final C02VN c02vn = (C02VN) transmitHandler;
        final C212563180g c212563180g = new C212563180g(interfaceC212565180i);
        ImageLoadListener imageLoadListener = new ImageLoadListener() { // from class: X.180e
            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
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
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                final AnimatedDrawable2 animatedDrawable2;
                AnimationBackend animationBackend;
                if (animatable instanceof AnimatedDrawable2) {
                    animatedDrawable2 = (AnimatedDrawable2) animatable;
                } else {
                    animatedDrawable2 = null;
                }
                c212563180g.LIZ();
                if (animatedDrawable2 != null && (animationBackend = animatedDrawable2.getAnimationBackend()) != null) {
                    animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend) { // from class: X.0zFY
                        public final int LIZ = 999;

                        @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                        public final int getLoopCount() {
                            return this.LIZ;
                        }

                        @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationBackend
                        public final boolean hasCacheFrame(int i) {
                            if (((Boolean) C17AO.LIZJ.getValue(null, C17AO.LIZ[1])).booleanValue()) {
                                return true;
                            }
                            return super.hasCacheFrame(i);
                        }
                    });
                }
                if (animatedDrawable2 != null) {
                    final int frameCount = animatedDrawable2.getFrameCount();
                    final C212563180g c212563180g2 = c212563180g;
                    final C02VN c02vn2 = c02vn;
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.180d
                        public int a = -1;

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            c212563180g2.LIZLLL();
                            C02VN c02vn3 = c02vn2;
                            final C212563180g c212563180g3 = c212563180g2;
                            c02vn3.sendMessageDelayed(c02vn3.obtainMessage(1, new Runnable() { // from class: X.180h
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c212563180g3.LIZIZ();
                                }
                            }), ((Number) C17AO.LIZIZ.getValue(null, C17AO.LIZ[0])).longValue());
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                            if (i < this.a || i >= frameCount - 1) {
                                animatedDrawable2.stop();
                            }
                            this.a = i;
                        }
                    });
                }
                C02VN c02vn3 = c02vn;
                final C212563180g c212563180g3 = c212563180g;
                c02vn3.sendMessageDelayed(c02vn3.obtainMessage(1, new Runnable() { // from class: X.180f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c212563180g3.LIZJ();
                        AnimatedDrawable2 animatedDrawable22 = animatedDrawable2;
                        if (animatedDrawable22 != null) {
                            animatedDrawable22.start();
                        }
                    }
                }), ((Number) C17AO.LIZIZ.getValue(null, C17AO.LIZ[0])).longValue());
            }
        };
        if (!TextUtils.isEmpty(str) && ImageUtil.LIZIZ(view.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(view.getContext());
            c1615680s2NLJIIJJI.LJII(str);
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJIIZILJ = false;
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, imageLoadListener, false);
            c1615680s2NLJIIJJI.LJFF(view);
        }
        return new C17AP(new AObjectS521S0100000_43(c02vn, 220));
    }
}
