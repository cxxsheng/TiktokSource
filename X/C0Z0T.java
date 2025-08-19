package X;

import O.O;
import Y.ACallableS24S1200000_21;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.AwardAtmosphere;
import com.ss.android.ugc.aweme.discover.model.AwardText;
import com.ss.android.ugc.aweme.discover.model.FreeChargeInfoStruct;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Z0T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z0T {
    public final FrameLayout LIZ;
    public final ViewGroup LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public FreeChargeInfoStruct LJ;
    public final SmartImageView LJFF;
    public final SmartImageView LJI;
    public final LottieAnimationView LJII;
    public final LinearLayout LJIIIIZZ;
    public final DmtTextView LJIIIZ;
    public final DmtTextView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final DmtTextView LJIIL;
    public final DmtTextView LJIILIIL;
    public final DmtTextView LJIILJJIL;
    public final DmtTextView LJIILL;
    public final DmtTextView LJIILLIIL;
    public final C0Z0X LJIIZILJ;
    public final C0Z0U LJIJ;
    public final int LJIJI;

    public final void LJ() {
        if (this.LJ == null) {
            return;
        }
        QmiHandler.removeMessages2(this.LJIJ, this.LJIJI);
    }

    public final void LIZLLL() {
        String text;
        AwardText awardExpiredTitle;
        if (this.LJ == null) {
            return;
        }
        LJ();
        LinearLayout linearLayout = this.LJIIIIZZ;
        if (linearLayout != null) {
            ViewExtensionsKt.LJIIJJI(linearLayout, false);
        }
        DmtTextView dmtTextView = this.LJIILLIIL;
        if (dmtTextView != null) {
            ViewExtensionsKt.LJIIJJI(dmtTextView, true);
        }
        DmtTextView dmtTextView2 = this.LJIILLIIL;
        if (dmtTextView2 != null) {
            FreeChargeInfoStruct freeChargeInfoStruct = this.LJ;
            if (freeChargeInfoStruct == null || (awardExpiredTitle = freeChargeInfoStruct.getAwardExpiredTitle()) == null || (text = awardExpiredTitle.getText()) == null) {
                text = "";
            }
            dmtTextView2.setText(text);
        }
    }

    public final void LJFF() {
        Long awardExpireTime;
        if (this.LJ == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        FreeChargeInfoStruct freeChargeInfoStruct = this.LJ;
        if (freeChargeInfoStruct != null && (awardExpireTime = freeChargeInfoStruct.getAwardExpireTime()) != null && jCurrentTimeMillis < awardExpireTime.longValue()) {
            DmtTextView dmtTextView = this.LJIILLIIL;
            if (dmtTextView != null) {
                ViewExtensionsKt.LJIIJJI(dmtTextView, false);
            }
            LinearLayout linearLayout = this.LJIIIIZZ;
            if (linearLayout != null) {
                ViewExtensionsKt.LJIIJJI(linearLayout, true);
            }
            QmiHandler.removeMessages2(this.LJIJ, this.LJIJI);
            sendEmptyMessage(this.LJIJI);
            return;
        }
        LIZLLL();
    }

    public final void LIZJ(float f) {
        DmtTextView dmtTextView = this.LJIIIZ;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(1, f);
        }
        DmtTextView dmtTextView2 = this.LJIIJ;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(1, f);
        }
        DmtTextView dmtTextView3 = this.LJIIJJI;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextSize(1, f);
        }
        DmtTextView dmtTextView4 = this.LJIIL;
        if (dmtTextView4 != null) {
            dmtTextView4.setTextSize(1, f);
        }
        DmtTextView dmtTextView5 = this.LJIILIIL;
        if (dmtTextView5 != null) {
            dmtTextView5.setTextSize(1, f);
        }
        DmtTextView dmtTextView6 = this.LJIILJJIL;
        if (dmtTextView6 != null) {
            dmtTextView6.setTextSize(1, f);
        }
        DmtTextView dmtTextView7 = this.LJIILL;
        if (dmtTextView7 != null) {
            dmtTextView7.setTextSize(1, f);
        }
        DmtTextView dmtTextView8 = this.LJIILLIIL;
        if (dmtTextView8 != null) {
            dmtTextView8.setTextSize(1, f);
        }
    }

    public final void LIZ(FreeChargeInfoStruct freeChargeInfoStruct) {
        Long awardExpireTime;
        String frameUrl;
        AwardText awardText;
        String text;
        String text2;
        AwardText awardText2;
        String frameUrl2;
        String absolutePath;
        Context context;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        this.LJ = freeChargeInfoStruct;
        if (freeChargeInfoStruct == null) {
            FrameLayout frameLayout = this.LIZ;
            if (frameLayout != null) {
                ViewExtensionsKt.LJIIJJI(frameLayout, false);
            }
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIJJI(viewGroup, false);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.LIZ;
        if (frameLayout2 != null) {
            ViewExtensionsKt.LJIIJJI(frameLayout2, true);
        }
        ViewGroup viewGroup2 = this.LIZIZ;
        if (viewGroup2 != null) {
            ViewExtensionsKt.LJIIJJI(viewGroup2, true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        FreeChargeInfoStruct freeChargeInfoStruct2 = this.LJ;
        String titleUrl = null;
        if (freeChargeInfoStruct2 != null) {
            awardExpireTime = freeChargeInfoStruct2.getAwardExpireTime();
        } else {
            awardExpireTime = null;
        }
        String str = "";
        if (awardExpireTime != null && jCurrentTimeMillis < awardExpireTime.longValue()) {
            try {
                ViewGroup viewGroup3 = this.LIZIZ;
                if (viewGroup3 == null || (context = viewGroup3.getContext()) == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context)) == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) == null) {
                    absolutePath = "";
                }
                new StringBuilder();
                String str2 = File.separator;
                File file = new File(O.C(absolutePath, str2, "offlineX"));
                C1181120gjT.LIZ("SearchCommodityFreeOrder_Lottie", O.C("rootDirFile ", file.getPath()));
                String channelPath = ResLoadUtils.getChannelPath(file, C1532150pre.LJ.LIZ(), "ecom_search_free_charge");
                C1181120gjT.LIZ("SearchCommodityFreeOrder_Lottie", O.C("resourcePath ", channelPath));
                if (channelPath != null && channelPath.length() != 0) {
                    new StringBuilder();
                    final String strC = O.C(channelPath, str2, "images");
                    new StringBuilder();
                    String strC2 = O.C(channelPath, str2, "guide.json");
                    LottieAnimationView lottieAnimationView = this.LJII;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegateOpt() { // from class: X.0fek
                            @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                            public final boolean forbidBitmapCopy() {
                                return true;
                            }

                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset asset) {
                                Intrinsics.checkNotNullParameter(asset, "asset");
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(strC, asset.getFileName()).getAbsolutePath());
                            }
                        });
                    }
                    LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(strC2), "cachefreeorderlottie");
                    lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0Z0V
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            LottieAnimationView lottieAnimationView2 = this.LIZ.LJII;
                            if (lottieAnimationView2 != null) {
                                ViewExtensionsKt.LJIIJJI(lottieAnimationView2, true);
                            }
                            LottieAnimationView lottieAnimationView3 = this.LIZ.LJII;
                            if (lottieAnimationView3 != null) {
                                lottieAnimationView3.setComposition(lottieComposition);
                            }
                            C0Z0T c0z0t = this.LIZ;
                            LottieAnimationView lottieAnimationView4 = c0z0t.LJII;
                            if (lottieAnimationView4 != null) {
                                lottieAnimationView4.addAnimatorListener(c0z0t.LJIIZILJ);
                            }
                            LottieAnimationView lottieAnimationView5 = this.LIZ.LJII;
                            if (lottieAnimationView5 != null) {
                                lottieAnimationView5.playAnimation();
                            }
                        }
                    });
                    lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0Z0W
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            LottieAnimationView lottieAnimationView2 = this.LIZ.LJII;
                            if (lottieAnimationView2 != null) {
                                ViewExtensionsKt.LJIIJJI(lottieAnimationView2, false);
                            }
                            C0Z0T c0z0t = this.LIZ;
                            c0z0t.getClass();
                            Task.call(new ACallableS24S1200000_21(null, "lottieGeckoJsonFile 解析失败", c0z0t, 0));
                        }
                    });
                } else {
                    Task.call(new ACallableS24S1200000_21(null, "resourcePath is null", this, 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.sea272", "lolot", "java/lang/Exception", ProfileManager.VERSION);
                Task.call(new ACallableS24S1200000_21(e, "lottie 播放失败", this, 0));
            }
        }
        if (this.LIZJ) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, UnitUtils.dp2px(21.0d));
            layoutParams.leftToLeft = 0;
            layoutParams.rightToRight = 0;
            layoutParams.topToTop = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UnitUtils.dp2px(9.0d);
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(9.0d);
            SmartImageView smartImageView = this.LJI;
            if (smartImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            }
            LIZJ(12.0f);
            SmartImageView smartImageView2 = this.LJFF;
            AwardAtmosphere doubleAtmosphere = freeChargeInfoStruct.getDoubleAtmosphere();
            if (doubleAtmosphere != null) {
                frameUrl2 = doubleAtmosphere.getFrameUrl();
            } else {
                frameUrl2 = null;
            }
            LIZIZ(frameUrl2, smartImageView2);
            SmartImageView smartImageView3 = this.LJI;
            AwardAtmosphere doubleAtmosphere2 = freeChargeInfoStruct.getDoubleAtmosphere();
            if (doubleAtmosphere2 != null) {
                titleUrl = doubleAtmosphere2.getTitleUrl();
            }
            LIZIZ(titleUrl, smartImageView3);
        } else {
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, UnitUtils.dp2px(19.0d));
            layoutParams2.leftToLeft = 0;
            layoutParams2.rightToRight = 0;
            layoutParams2.topToTop = 0;
            SmartImageView smartImageView4 = this.LJI;
            if (smartImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView4, layoutParams2);
            }
            LIZJ(11.0f);
            SmartImageView smartImageView5 = this.LJFF;
            AwardAtmosphere singleAtmosphere = freeChargeInfoStruct.getSingleAtmosphere();
            if (singleAtmosphere != null) {
                frameUrl = singleAtmosphere.getFrameUrl();
            } else {
                frameUrl = null;
            }
            LIZIZ(frameUrl, smartImageView5);
            SmartImageView smartImageView6 = this.LJI;
            AwardAtmosphere singleAtmosphere2 = freeChargeInfoStruct.getSingleAtmosphere();
            if (singleAtmosphere2 != null) {
                titleUrl = singleAtmosphere2.getTitleUrl();
            }
            LIZIZ(titleUrl, smartImageView6);
        }
        DmtTextView dmtTextView = this.LJIILLIIL;
        if (dmtTextView != null) {
            ViewExtensionsKt.LJIIJJI(dmtTextView, false);
        }
        LinearLayout linearLayout = this.LJIIIIZZ;
        if (linearLayout != null) {
            ViewExtensionsKt.LJIIJJI(linearLayout, true);
        }
        DmtTextView dmtTextView2 = this.LJIIL;
        if (dmtTextView2 != null) {
            List<AwardText> awardExpiringDes = freeChargeInfoStruct.getAwardExpiringDes();
            if (awardExpiringDes == null || (awardText2 = (AwardText) CollectionsKt___CollectionsKt.getOrNull(awardExpiringDes, 0)) == null || (text2 = awardText2.getText()) == null) {
                text2 = "";
            }
            dmtTextView2.setText(text2);
        }
        DmtTextView dmtTextView3 = this.LJIILIIL;
        if (dmtTextView3 != null) {
            List<AwardText> awardExpiringDes2 = freeChargeInfoStruct.getAwardExpiringDes();
            if (awardExpiringDes2 != null && (awardText = (AwardText) CollectionsKt___CollectionsKt.getOrNull(awardExpiringDes2, 1)) != null && (text = awardText.getText()) != null) {
                str = text;
            }
            dmtTextView3.setText(str);
        }
        LJFF();
    }

    public static void LIZIZ(String str, SmartImageView smartImageView) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(str)));
            lightenImageRequestBuilderLoad.callerId("SearchCommodityFreeOrder");
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Z0X] */
    public C0Z0T(FrameLayout frameLayout, ViewGroup viewGroup, boolean z, Lifecycle lifecycle) {
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        LottieAnimationView lottieAnimationView;
        LinearLayout linearLayout;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        DmtTextView dmtTextView4;
        DmtTextView dmtTextView5;
        DmtTextView dmtTextView6;
        DmtTextView dmtTextView7;
        this.LIZ = frameLayout;
        this.LIZIZ = viewGroup;
        this.LIZJ = z;
        if (frameLayout != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.jkd);
        } else {
            smartImageView = null;
        }
        this.LJFF = smartImageView;
        if (viewGroup != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jki);
        } else {
            smartImageView2 = null;
        }
        this.LJI = smartImageView2;
        if (viewGroup != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jkg);
        } else {
            lottieAnimationView = null;
        }
        this.LJII = lottieAnimationView;
        if (viewGroup != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e96);
        } else {
            linearLayout = null;
        }
        this.LJIIIIZZ = linearLayout;
        if (viewGroup != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e9_);
        } else {
            dmtTextView = null;
        }
        this.LJIIIZ = dmtTextView;
        if (viewGroup != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e_a_res_0x7f0a261f);
        } else {
            dmtTextView2 = null;
        }
        this.LJIIJ = dmtTextView2;
        if (viewGroup != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e_e_res_0x7f0a2623);
        } else {
            dmtTextView3 = null;
        }
        this.LJIIJJI = dmtTextView3;
        if (viewGroup != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e97);
        } else {
            dmtTextView4 = null;
        }
        this.LJIIL = dmtTextView4;
        if (viewGroup != null) {
            dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e9__res_0x7f0a261b);
        } else {
            dmtTextView5 = null;
        }
        this.LJIILIIL = dmtTextView5;
        if (viewGroup != null) {
            dmtTextView6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e_c_res_0x7f0a2621);
        } else {
            dmtTextView6 = null;
        }
        this.LJIILJJIL = dmtTextView6;
        if (viewGroup != null) {
            dmtTextView7 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e_d_res_0x7f0a2622);
        } else {
            dmtTextView7 = null;
        }
        this.LJIILL = dmtTextView7;
        this.LJIILLIIL = viewGroup != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jkf) : null;
        if (lifecycle != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0YKN
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C0Z0T c0z0t = this.a;
                    if (!c0z0t.LIZLLL) {
                        return;
                    }
                    c0z0t.LJ();
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    C0Z0T c0z0t = this.a;
                    if (!c0z0t.LIZLLL) {
                        return;
                    }
                    c0z0t.LJ();
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    C0Z0T c0z0t = this.a;
                    if (!c0z0t.LIZLLL) {
                        return;
                    }
                    c0z0t.LJFF();
                }
            });
        }
        this.LJIIZILJ = new Animator.AnimatorListener() { // from class: X.0Z0X
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView2 = this.a.LJII;
                if (lottieAnimationView2 != null) {
                    ViewExtensionsKt.LJIIJJI(lottieAnimationView2, false);
                }
                LottieAnimationView lottieAnimationView3 = this.a.LJII;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.removeAllAnimatorListeners();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView2 = this.a.LJII;
                if (lottieAnimationView2 != null) {
                    ViewExtensionsKt.LJIIJJI(lottieAnimationView2, false);
                }
                LottieAnimationView lottieAnimationView3 = this.a.LJII;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.removeAllAnimatorListeners();
                }
            }
        };
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Z0U
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Long awardExpireTime;
                String strValueOf;
                String strValueOf2;
                String strValueOf3;
                CharSequence text;
                CharSequence text2;
                DmtTextView dmtTextView8;
                DmtTextView dmtTextView9;
                DmtTextView dmtTextView10;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                FreeChargeInfoStruct freeChargeInfoStruct = this.r.LJ;
                CharSequence text3 = null;
                if (freeChargeInfoStruct != null && (awardExpireTime = freeChargeInfoStruct.getAwardExpireTime()) != null) {
                    if (jCurrentTimeMillis >= awardExpireTime.longValue()) {
                        this.r.LIZLLL();
                        return;
                    }
                    long jLongValue = awardExpireTime.longValue() - jCurrentTimeMillis;
                    long j = jLongValue / 3600;
                    long j2 = 60;
                    long j3 = jLongValue - ((j * j2) * j2);
                    long j4 = j3 / j2;
                    long j5 = j3 - (j2 * j4);
                    if (String.valueOf(j).length() < 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('0');
                        sb.append(j);
                        strValueOf = StringBuilderCache.release(sb);
                    } else {
                        strValueOf = String.valueOf(j);
                    }
                    if (String.valueOf(j4).length() < 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('0');
                        sb2.append(j4);
                        strValueOf2 = StringBuilderCache.release(sb2);
                    } else {
                        strValueOf2 = String.valueOf(j4);
                    }
                    if (String.valueOf(j5).length() < 2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('0');
                        sb3.append(j5);
                        strValueOf3 = StringBuilderCache.release(sb3);
                    } else {
                        strValueOf3 = String.valueOf(j5);
                    }
                    DmtTextView dmtTextView11 = this.r.LJIIIZ;
                    if (dmtTextView11 != null) {
                        text = dmtTextView11.getText();
                    } else {
                        text = null;
                    }
                    if (!TextUtils.equals(text, strValueOf) && (dmtTextView10 = this.r.LJIIIZ) != null) {
                        dmtTextView10.setText(strValueOf);
                    }
                    DmtTextView dmtTextView12 = this.r.LJIIJ;
                    if (dmtTextView12 != null) {
                        text2 = dmtTextView12.getText();
                    } else {
                        text2 = null;
                    }
                    if (!TextUtils.equals(text2, strValueOf2) && (dmtTextView9 = this.r.LJIIJ) != null) {
                        dmtTextView9.setText(strValueOf2);
                    }
                    DmtTextView dmtTextView13 = this.r.LJIIJJI;
                    if (dmtTextView13 != null) {
                        text3 = dmtTextView13.getText();
                    }
                    if (!TextUtils.equals(text3, strValueOf3) && (dmtTextView8 = this.r.LJIIJJI) != null) {
                        dmtTextView8.setText(strValueOf3);
                    }
                    QmiHandler.removeMessages2(this, this.r.LJIJI);
                    sendEmptyMessageDelayed(this.r.LJIJI, 500L);
                    return;
                }
                this.r.LIZLLL();
            }
        };
        QmiHandler.setName2(transmitHandler, "SearchCommodityFreeOrder_<init>_countdownHandler");
        this.LJIJ = (C0Z0U) transmitHandler;
        this.LJIJI = 789;
    }
}
