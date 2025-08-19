package X;

import O.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyGeckoResBackupReverseExp;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011030cJ8 extends PoiMallCardStyleNewCommonModulePresenter {
    public LottieAnimationView I;

    /* renamed from: J, reason: collision with root package name */
    public LottieAnimationView f2794J;
    public C1012450cLQ K;
    public C1012450cLQ L;
    public boolean M;
    public final GeckoResourceLoader N = new GeckoResourceLoader("nearby_resource_feeds_shop_card");

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void W() {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void X() {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void Y() {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final C1010560cIN Z() {
        return C1010600cIR.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void b0() {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.I;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && (lottieAnimationView = this.I) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void c0() {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3;
        if (this.M && (lottieAnimationView = this.I) != null && lottieAnimationView.getVisibility() == 0 && (lottieAnimationView2 = this.I) != null && !lottieAnimationView2.isAnimating() && (lottieAnimationView3 = this.I) != null) {
            lottieAnimationView3.resumeAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter, X.AbstractC1011080cJD
    public final void unBindSafe() {
        V();
        this.M = false;
        this.L = null;
        this.K = null;
        LottieAnimationView lottieAnimationView = this.f2794J;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.I;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.cancelAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void d0() {
        C1012450cLQ c1012450cLQ;
        C1012450cLQ c1012450cLQ2;
        if (!this.b) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.I;
        if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 0 && (c1012450cLQ2 = this.K) != null && c1012450cLQ2.LJII) {
            lottieAnimationView.setProgress(0.0f);
            lottieAnimationView.playAnimation();
            this.M = true;
        }
        LottieAnimationView lottieAnimationView2 = this.f2794J;
        if (lottieAnimationView2 != null && lottieAnimationView2.getVisibility() == 0 && (c1012450cLQ = this.L) != null && c1012450cLQ.LJII) {
            lottieAnimationView2.setProgress(0.0f);
            lottieAnimationView2.playAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter, X.AbstractC1011080cJD
    public final void T() {
        super.T();
        LottieAnimationView lottieAnimationView = new LottieAnimationView(getView().getContext());
        this.I = lottieAnimationView;
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.I, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f2794J = new LottieAnimationView(getView().getContext());
        LottieAnimationView lottieAnimationView2 = this.I;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        FrameLayout frameLayout3 = this.f8746m;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        }
        FrameLayout frameLayout4 = this.f8746m;
        if (frameLayout4 != null) {
            frameLayout4.addView(this.f2794J, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter
    public final void a0() {
        final String str;
        C1010560cIN c1010560cIN = C1010600cIR.LIZ;
        SmartImageView smartImageView = this.f;
        if (smartImageView != null) {
            smartImageView.setPlaceholderImage(c1010560cIN.LIZLLL);
        }
        final LottieAnimationView lottieAnimationView = this.f2794J;
        final String str2 = null;
        Object[] objArr = 0;
        if (lottieAnimationView != null) {
            final C1012450cLQ c1012450cLQ = new C1012450cLQ("/loc_lottie.json", "/images/", lottieAnimationView, new InterfaceC1012470cLS() { // from class: X.0cJE
                @Override // X.InterfaceC1012470cLS
                public final void LIZ() {
                }

                @Override // X.InterfaceC1012470cLS
                public final void LIZIZ() {
                    lottieAnimationView.setRepeatCount(0);
                    if (lottieAnimationView.getVisibility() == 0 && this.u) {
                        lottieAnimationView.setProgress(0.0f);
                        lottieAnimationView.playAnimation();
                    }
                }
            }, this.N);
            this.L = c1012450cLQ;
            final Context context = getQContext().context();
            if (NearbyGeckoResBackupReverseExp.LIZ()) {
                str = "/nearby_loc_back_up.png";
            } else {
                str = null;
            }
            final InterfaceC1148090fsC interfaceC1148090fsC = new InterfaceC1148090fsC() { // from class: X.0cJG
                @Override // X.InterfaceC1148090fsC
                public final void onFail() {
                }

                @Override // X.InterfaceC1148090fsC
                public final void onSuccess(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    LottieAnimationView lottieAnimationView2 = this.LIZ.f2794J;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setImageBitmap(bitmap);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(context, "context");
            c1012450cLQ.LJII = false;
            C1010680cIZ.LIZ(new Callable() { // from class: X.0cLN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1012450cLQ c1012450cLQ2 = c1012450cLQ;
                    final String strLJIIJ = c1012450cLQ2.LJ.LJIIJ(c1012450cLQ2.LIZ, str, context, interfaceC1148090fsC);
                    if (strLJIIJ != null && strLJIIJ.length() != 0) {
                        final C1012450cLQ c1012450cLQ3 = c1012450cLQ;
                        final Context context2 = context;
                        c1012450cLQ3.LJFF = new InterfaceC1148280fsV() { // from class: X.0fsS
                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                                if (lottieImageAsset == null) {
                                    return null;
                                }
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inScaled = true;
                                options.inDensity = context2.getResources().getDisplayMetrics().densityDpi;
                                try {
                                    GeckoResourceLoader geckoResourceLoader = c1012450cLQ3.LJ;
                                    new StringBuilder();
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(geckoResourceLoader.LJFF(O.C(c1012450cLQ3.LIZIZ, File.separator, lottieImageAsset.getFileName())), options);
                                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.NearbyLottiePrepareHelper$initLottieResource$1$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log("NearbyLottiePrepare", O.C("get lottie image res failed: ", lottieImageAsset.getFileName()));
                                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                                }
                            }

                            @Override // X.InterfaceC1148280fsV
                            public final void fetchBitmapAsync(LottieImageAsset lottieImageAsset, InterfaceC1903780zX3<Bitmap> interfaceC1903780zX3) {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inScaled = true;
                                options.inDensity = context2.getResources().getDisplayMetrics().densityDpi;
                                try {
                                    GeckoResourceLoader geckoResourceLoader = c1012450cLQ3.LJ;
                                    new StringBuilder();
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(geckoResourceLoader.LJFF(O.C(c1012450cLQ3.LIZIZ, File.separator, lottieImageAsset.getFileName())), options);
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                        ((C1903790zX4) interfaceC1903780zX3).onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                    } else {
                                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.NearbyLottiePrepareHelper$initLottieResource$1$1", "fetchBitmapAsync", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log("NearbyLottiePrepare", O.C("get lottie image res failed: ", lottieImageAsset.getFileName()));
                                    ((C1903790zX4) interfaceC1903780zX3).onFailed();
                                }
                            }
                        };
                        c1012450cLQ3.LJI = new InterfaceC1903800zX5(strLJIIJ, c1012450cLQ3) { // from class: X.0cLO
                            public final /* synthetic */ C1012450cLQ LIZ;

                            @Override // X.InterfaceC1903800zX5
                            public final void LIZ(String str3) {
                                final C1012450cLQ c1012450cLQ4 = this.LIZ;
                                C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0cLR
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1012450cLQ4.LIZLLL.LIZ();
                                    }
                                });
                            }

                            @Override // X.InterfaceC1903800zX5
                            public final void LIZIZ(final LottieComposition lottieComposition) {
                                final C1012450cLQ c1012450cLQ4 = this.LIZ;
                                C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0cLP
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LottieComposition lottieComposition2 = lottieComposition;
                                        if (lottieComposition2 != null) {
                                            C1012450cLQ c1012450cLQ5 = c1012450cLQ4;
                                            c1012450cLQ5.LJII = true;
                                            c1012450cLQ5.LIZJ.setComposition(lottieComposition2);
                                            c1012450cLQ5.LIZJ.setImageAssetDelegate(c1012450cLQ5.LJFF);
                                            c1012450cLQ5.LIZJ.useHardwareAcceleration(true);
                                            c1012450cLQ5.LIZLLL.LIZIZ();
                                        }
                                    }
                                });
                            }

                            {
                                this.LIZ = c1012450cLQ3;
                            }
                        };
                        LottieCompositionFactory.fromJsonFileAsync(strLJIIJ, null, c1012450cLQ3.LJFF, c1012450cLQ3.LJI);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        final LottieAnimationView lottieAnimationView2 = this.I;
        if (lottieAnimationView2 != null) {
            final C1012450cLQ c1012450cLQ2 = new C1012450cLQ("/card_bg/data.json", "/card_bg/images/", lottieAnimationView2, new InterfaceC1012470cLS() { // from class: X.0cJ9
                @Override // X.InterfaceC1012470cLS
                public final void LIZ() {
                }

                @Override // X.InterfaceC1012470cLS
                public final void LIZIZ() {
                    lottieAnimationView2.setRepeatCount(-1);
                    if (lottieAnimationView2.getVisibility() == 0 && this.u) {
                        lottieAnimationView2.setProgress(0.0f);
                        lottieAnimationView2.playAnimation();
                        C1011030cJ8 c1011030cJ8 = this;
                        c1011030cJ8.M = true;
                        if (!c1011030cJ8.f8747t) {
                            CrashlyticsWrapper.log("PoiMallCardStyleNew", "page not resume when res ready, pause immediately.");
                            this.b0();
                        }
                    }
                }
            }, this.N);
            this.K = c1012450cLQ2;
            final Context context2 = getQContext().context();
            Intrinsics.checkNotNullParameter(context2, "context");
            c1012450cLQ2.LJII = false;
            final Object[] objArr2 = objArr == true ? 1 : 0;
            C1010680cIZ.LIZ(new Callable() { // from class: X.0cLN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1012450cLQ c1012450cLQ22 = c1012450cLQ2;
                    final String strLJIIJ = c1012450cLQ22.LJ.LJIIJ(c1012450cLQ22.LIZ, str2, context2, objArr2);
                    if (strLJIIJ != null && strLJIIJ.length() != 0) {
                        final C1012450cLQ c1012450cLQ3 = c1012450cLQ2;
                        final Context context22 = context2;
                        c1012450cLQ3.LJFF = new InterfaceC1148280fsV() { // from class: X.0fsS
                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                                if (lottieImageAsset == null) {
                                    return null;
                                }
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inScaled = true;
                                options.inDensity = context22.getResources().getDisplayMetrics().densityDpi;
                                try {
                                    GeckoResourceLoader geckoResourceLoader = c1012450cLQ3.LJ;
                                    new StringBuilder();
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(geckoResourceLoader.LJFF(O.C(c1012450cLQ3.LIZIZ, File.separator, lottieImageAsset.getFileName())), options);
                                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.NearbyLottiePrepareHelper$initLottieResource$1$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log("NearbyLottiePrepare", O.C("get lottie image res failed: ", lottieImageAsset.getFileName()));
                                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                                }
                            }

                            @Override // X.InterfaceC1148280fsV
                            public final void fetchBitmapAsync(LottieImageAsset lottieImageAsset, InterfaceC1903780zX3<Bitmap> interfaceC1903780zX3) {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inScaled = true;
                                options.inDensity = context22.getResources().getDisplayMetrics().densityDpi;
                                try {
                                    GeckoResourceLoader geckoResourceLoader = c1012450cLQ3.LJ;
                                    new StringBuilder();
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(geckoResourceLoader.LJFF(O.C(c1012450cLQ3.LIZIZ, File.separator, lottieImageAsset.getFileName())), options);
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                        ((C1903790zX4) interfaceC1903780zX3).onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                    } else {
                                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.NearbyLottiePrepareHelper$initLottieResource$1$1", "fetchBitmapAsync", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log("NearbyLottiePrepare", O.C("get lottie image res failed: ", lottieImageAsset.getFileName()));
                                    ((C1903790zX4) interfaceC1903780zX3).onFailed();
                                }
                            }
                        };
                        c1012450cLQ3.LJI = new InterfaceC1903800zX5(strLJIIJ, c1012450cLQ3) { // from class: X.0cLO
                            public final /* synthetic */ C1012450cLQ LIZ;

                            @Override // X.InterfaceC1903800zX5
                            public final void LIZ(String str3) {
                                final C1012450cLQ c1012450cLQ4 = this.LIZ;
                                C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0cLR
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1012450cLQ4.LIZLLL.LIZ();
                                    }
                                });
                            }

                            @Override // X.InterfaceC1903800zX5
                            public final void LIZIZ(final LottieComposition lottieComposition) {
                                final C1012450cLQ c1012450cLQ4 = this.LIZ;
                                C1010680cIZ.LIZIZ(new Runnable() { // from class: X.0cLP
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LottieComposition lottieComposition2 = lottieComposition;
                                        if (lottieComposition2 != null) {
                                            C1012450cLQ c1012450cLQ5 = c1012450cLQ4;
                                            c1012450cLQ5.LJII = true;
                                            c1012450cLQ5.LIZJ.setComposition(lottieComposition2);
                                            c1012450cLQ5.LIZJ.setImageAssetDelegate(c1012450cLQ5.LJFF);
                                            c1012450cLQ5.LIZJ.useHardwareAcceleration(true);
                                            c1012450cLQ5.LIZLLL.LIZIZ();
                                        }
                                    }
                                });
                            }

                            {
                                this.LIZ = c1012450cLQ3;
                            }
                        };
                        LottieCompositionFactory.fromJsonFileAsync(strLJIIJ, null, c1012450cLQ3.LJFF, c1012450cLQ3.LJI);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        this.N.LJIIIZ(this.f, "/shopcard_bg.png", NearbyGeckoResBackupReverseExp.LIZ(), R.drawable.__res_0x7f084a63, null);
        this.N.LJIIIIZZ(this.i, "/nearby_feed_mall_card_poi_bg_android.png", NearbyGeckoResBackupReverseExp.LIZ(), 480, R.drawable.__res_0x7f084a68);
    }
}
