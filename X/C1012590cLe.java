package X;

import O.O;
import Y.ACListenerS36S0200000_23;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondCellIconStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import com.ss.android.ugc.aweme.utils.FileUtils;
import defpackage.v2;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0cLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012590cLe extends C1012580cLd {
    public final C1012610cLg A;
    public final C1012600cLf B;
    public DmtTextView f;
    public AnimationImageView g;
    public SmartImageView h;
    public DmtTextView i;
    public AnimationImageView j;
    public ImageView k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f2795m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f2796t;
    public String u;
    public String v;
    public boolean w;
    public final int x;
    public final int y;
    public final int z;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1(this.w);
    }

    @Override // X.C1012580cLd
    public final void destroy() {
        cancel();
        cancel();
        AnimationImageView animationImageView = this.g;
        AnimationImageView animationImageView2 = null;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView = null;
        }
        animationImageView.setRepeatCount(0);
        AnimationImageView animationImageView3 = this.g;
        if (animationImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView3 = null;
        }
        animationImageView3.clearAnimation();
        AnimationImageView animationImageView4 = this.j;
        if (animationImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            animationImageView4 = null;
        }
        animationImageView4.setRepeatCount(0);
        AnimationImageView animationImageView5 = this.j;
        if (animationImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
        } else {
            animationImageView2 = animationImageView5;
        }
        animationImageView2.clearAnimation();
    }

    @Override // X.C1012580cLd
    public final void D1() {
        if (getMode() == 1) {
            return;
        }
        cancel();
        cancel();
        AnimationImageView animationImageView = this.g;
        AnimationImageView animationImageView2 = null;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView = null;
        }
        animationImageView.playAnimation();
        AnimationImageView animationImageView3 = this.g;
        if (animationImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView3 = null;
        }
        animationImageView3.setRepeatCount(-1);
        AnimationImageView animationImageView4 = this.j;
        if (animationImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            animationImageView4 = null;
        }
        animationImageView4.playAnimation();
        AnimationImageView animationImageView5 = this.j;
        if (animationImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
        } else {
            animationImageView2 = animationImageView5;
        }
        animationImageView2.setRepeatCount(-1);
        setTextColor(false);
        this.w = false;
        getContain().startAnimation(this.B);
    }

    @Override // X.C1012580cLd
    public final void E1() {
        if (getMode() == 1) {
            return;
        }
        cancel();
        cancel();
        AnimationImageView animationImageView = this.g;
        AnimationImageView animationImageView2 = null;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView = null;
        }
        animationImageView.pauseAnimation();
        AnimationImageView animationImageView3 = this.g;
        if (animationImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView3 = null;
        }
        animationImageView3.setRepeatCount(0);
        AnimationImageView animationImageView4 = this.j;
        if (animationImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            animationImageView4 = null;
        }
        animationImageView4.pauseAnimation();
        AnimationImageView animationImageView5 = this.j;
        if (animationImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
        } else {
            animationImageView2 = animationImageView5;
        }
        animationImageView2.setRepeatCount(0);
        setTextColor(true);
        this.w = true;
        getContain().startAnimation(this.A);
    }

    public /* synthetic */ C1012590cLe(Context context) {
        this(context, null, 0);
    }

    private final void setIconLottie(String str) {
        AnimationImageView animationImageView = this.j;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            animationImageView = null;
        }
        animationImageView.setAnimationFromUrl(str);
    }

    private final void setBackgroundLottie(String str) {
        SmartImageView smartImageView = this.h;
        AnimationImageView animationImageView = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            smartImageView = null;
        }
        smartImageView.setVisibility(4);
        AnimationImageView animationImageView2 = this.g;
        if (animationImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView2 = null;
        }
        animationImageView2.setVisibility(0);
        AnimationImageView animationImageView3 = this.g;
        if (animationImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView3 = null;
        }
        animationImageView3.setAnimationFromUrl(str);
        AnimationImageView animationImageView4 = this.g;
        if (animationImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
        } else {
            animationImageView = animationImageView4;
        }
        animationImageView.playAnimation();
    }

    @Override // X.C1012580cLd, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.dia.DiamondCardViewV2", "com_ss_android_ugc_aweme_notmaintenance_diamond_DiamondCardViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBackground(String str) {
        SmartImageView smartImageView = this.h;
        SmartImageView smartImageView2 = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            smartImageView = null;
        }
        smartImageView.setVisibility(0);
        AnimationImageView animationImageView = this.g;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView = null;
        }
        animationImageView.setVisibility(4);
        if (StringsKt__StringsJVMKt.endsWith$default(str, "gif", false, 2, null)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.callerId("diamond");
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            SmartImageView smartImageView3 = this.h;
            if (smartImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            } else {
                smartImageView2 = smartImageView3;
            }
            lightenImageRequestBuilderLoad.into(smartImageView2);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str);
        lightenImageRequestBuilderLoad2.callerId("diamond");
        SmartImageView smartImageView4 = this.h;
        if (smartImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            smartImageView4 = null;
        }
        lightenImageRequestBuilderLoad2.into(smartImageView4);
        SmartImageView smartImageView5 = this.h;
        if (smartImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
            smartImageView5 = null;
        }
        int width = smartImageView5.getWidth();
        SmartImageView smartImageView6 = this.h;
        if (smartImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
        } else {
            smartImageView2 = smartImageView6;
        }
        lightenImageRequestBuilderLoad2.resize(width, smartImageView2.getHeight());
        lightenImageRequestBuilderLoad2.display();
    }

    private final void setIcon(String str) {
        AnimationImageView animationImageView = null;
        if (StringsKt__StringsJVMKt.endsWith$default(str, "gif", false, 2, null)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.callerId("diamond");
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            AnimationImageView animationImageView2 = this.j;
            if (animationImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            } else {
                animationImageView = animationImageView2;
            }
            lightenImageRequestBuilderLoad.intoImageView(animationImageView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str);
        lightenImageRequestBuilderLoad2.resize((int) UIUtils.dip2Px(getContext(), 24.0f), (int) UIUtils.dip2Px(getContext(), 24.0f));
        lightenImageRequestBuilderLoad2.callerId("diamond");
        AnimationImageView animationImageView3 = this.j;
        if (animationImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
        } else {
            animationImageView = animationImageView3;
        }
        lightenImageRequestBuilderLoad2.intoImageView(animationImageView);
        lightenImageRequestBuilderLoad2.display();
    }

    private final void setTextColor(boolean z) {
        DmtTextView dmtTextView = null;
        if (z) {
            if (this.e) {
                DmtTextView dmtTextView2 = this.f;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                } else {
                    dmtTextView = dmtTextView2;
                }
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                return;
            }
            DmtTextView dmtTextView3 = this.f;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            } else {
                dmtTextView = dmtTextView3;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            return;
        }
        if (Intrinsics.areEqual(this.v, "light")) {
            DmtTextView dmtTextView4 = this.f;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                dmtTextView4 = null;
            }
            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            DmtTextView dmtTextView5 = this.i;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
            } else {
                dmtTextView = dmtTextView5;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
            return;
        }
        if (Intrinsics.areEqual(this.v, "dark")) {
            DmtTextView dmtTextView6 = this.f;
            if (dmtTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                dmtTextView6 = null;
            }
            dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
            DmtTextView dmtTextView7 = this.i;
            if (dmtTextView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
            } else {
                dmtTextView = dmtTextView7;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
            return;
        }
        if (this.e) {
            DmtTextView dmtTextView8 = this.f;
            if (dmtTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                dmtTextView8 = null;
            }
            dmtTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
            DmtTextView dmtTextView9 = this.i;
            if (dmtTextView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
            } else {
                dmtTextView = dmtTextView9;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
            return;
        }
        DmtTextView dmtTextView10 = this.f;
        if (dmtTextView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            dmtTextView10 = null;
        }
        dmtTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
        DmtTextView dmtTextView11 = this.i;
        if (dmtTextView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
        } else {
            dmtTextView = dmtTextView11;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
    }

    public final void H1(boolean z) {
        ImageView imageView = null;
        if (z) {
            DmtTextView dmtTextView = this.i;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                dmtTextView = null;
            }
            dmtTextView.setAlpha(0.0f);
            AnimationImageView animationImageView = this.j;
            if (animationImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                animationImageView = null;
            }
            animationImageView.setAlpha(0.0f);
            if (getMode() != 1) {
                SmartImageView smartImageView = this.h;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                    smartImageView = null;
                }
                smartImageView.setAlpha(0.0f);
                AnimationImageView animationImageView2 = this.g;
                if (animationImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView2 = null;
                }
                animationImageView2.setAlpha(0.0f);
                AnimationImageView animationImageView3 = this.g;
                if (animationImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView3 = null;
                }
                animationImageView3.pauseAnimation();
                AnimationImageView animationImageView4 = this.g;
                if (animationImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView4 = null;
                }
                animationImageView4.setRepeatCount(0);
            }
            AnimationImageView animationImageView5 = this.j;
            if (animationImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                animationImageView5 = null;
            }
            animationImageView5.pauseAnimation();
            AnimationImageView animationImageView6 = this.j;
            if (animationImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                animationImageView6 = null;
            }
            animationImageView6.setRepeatCount(0);
        } else {
            DmtTextView dmtTextView2 = this.i;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                dmtTextView2 = null;
            }
            dmtTextView2.setAlpha(1.0f);
            AnimationImageView animationImageView7 = this.j;
            if (animationImageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                animationImageView7 = null;
            }
            animationImageView7.setAlpha(1.0f);
            if (getMode() != 1) {
                SmartImageView smartImageView2 = this.h;
                if (smartImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                    smartImageView2 = null;
                }
                smartImageView2.setAlpha(1.0f);
                AnimationImageView animationImageView8 = this.g;
                if (animationImageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView8 = null;
                }
                animationImageView8.setAlpha(1.0f);
                AnimationImageView animationImageView9 = this.g;
                if (animationImageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView9 = null;
                }
                animationImageView9.setRepeatCount(-1);
                AnimationImageView animationImageView10 = this.g;
                if (animationImageView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView10 = null;
                }
                animationImageView10.playAnimation();
            }
            AnimationImageView animationImageView11 = this.j;
            if (animationImageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                animationImageView11 = null;
            }
            animationImageView11.playAnimation();
            AnimationImageView animationImageView12 = this.j;
            if (animationImageView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                animationImageView12 = null;
            }
            animationImageView12.setRepeatCount(-1);
        }
        if (this.d) {
            ImageView imageView2 = this.k;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arrowIv");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            if (this.e) {
                ImageView imageView3 = this.k;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowIv");
                } else {
                    imageView = imageView3;
                }
                imageView.setImageResource(R.drawable.__res_0x7f084a2d);
            } else {
                ImageView imageView4 = this.k;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowIv");
                } else {
                    imageView = imageView4;
                }
                imageView.setImageResource(R.drawable.__res_0x7f084a2e);
            }
        } else {
            ImageView imageView5 = this.k;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arrowIv");
            } else {
                imageView = imageView5;
            }
            imageView.setVisibility(8);
        }
        setTextColor(z);
    }

    public final void I1(NearbyDiamondCell diamondMessage) {
        List<NearbyDiamondCellIconStruct> list;
        Intrinsics.checkNotNullParameter(diamondMessage, "diamondMessage");
        DmtTextView dmtTextView = this.f;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            dmtTextView = null;
        }
        dmtTextView.setText(diamondMessage.title);
        DmtTextView dmtTextView3 = this.i;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setText(diamondMessage.desc);
        List<NearbyDiamondCellIconStruct> list2 = diamondMessage.icons;
        if (list2 != null) {
            for (NearbyDiamondCellIconStruct nearbyDiamondCellIconStruct : list2) {
                if (Intrinsics.areEqual(nearbyDiamondCellIconStruct.mode, "dark")) {
                    String str = nearbyDiamondCellIconStruct.image;
                    if (str == null) {
                        str = "";
                    }
                    this.l = str;
                    String str2 = nearbyDiamondCellIconStruct.lottie;
                    if (str2 == null) {
                        str2 = "";
                    }
                    this.n = str2;
                }
                if (Intrinsics.areEqual(nearbyDiamondCellIconStruct.mode, "light")) {
                    String str3 = nearbyDiamondCellIconStruct.image;
                    if (str3 == null) {
                        str3 = "";
                    }
                    this.f2795m = str3;
                    String str4 = nearbyDiamondCellIconStruct.lottie;
                    if (str4 == null) {
                        str4 = "";
                    }
                    this.o = str4;
                }
            }
        }
        if (getMode() != 1 && (list = diamondMessage.backgroundImg) != null) {
            for (NearbyDiamondCellIconStruct nearbyDiamondCellIconStruct2 : list) {
                String str5 = "system";
                if (Intrinsics.areEqual(nearbyDiamondCellIconStruct2.mode, "dark")) {
                    String str6 = nearbyDiamondCellIconStruct2.image;
                    if (str6 == null) {
                        str6 = "";
                    }
                    this.p = str6;
                    String str7 = nearbyDiamondCellIconStruct2.lottie;
                    if (str7 == null) {
                        str7 = "";
                    }
                    this.r = str7;
                    String str8 = nearbyDiamondCellIconStruct2.style;
                    if (str8 == null) {
                        str8 = "system";
                    }
                    this.f2796t = str8;
                }
                if (Intrinsics.areEqual(nearbyDiamondCellIconStruct2.mode, "light")) {
                    String str9 = nearbyDiamondCellIconStruct2.image;
                    if (str9 == null) {
                        str9 = "";
                    }
                    this.q = str9;
                    String str10 = nearbyDiamondCellIconStruct2.lottie;
                    if (str10 == null) {
                        str10 = "";
                    }
                    this.s = str10;
                    String str11 = nearbyDiamondCellIconStruct2.style;
                    if (str11 != null) {
                        str5 = str11;
                    }
                    this.u = str5;
                }
            }
        }
        if (this.e) {
            if (!TextUtils.isEmpty(this.n) && !C464000I1j.LIZIZ()) {
                setIconLottie(this.n);
            } else if (!TextUtils.isEmpty(this.l)) {
                setIcon(this.l);
            }
            if (!TextUtils.isEmpty(this.r) && !C464000I1j.LIZIZ()) {
                setBackgroundLottie(this.r);
            } else if (!TextUtils.isEmpty(this.p)) {
                setBackground(this.p);
            }
            this.v = this.f2796t;
            ConstraintLayout view = getContain();
            Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f0849fc);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            Intrinsics.checkNotNullParameter(view, "view");
            view.setBackground(drawable);
        } else {
            if (!TextUtils.isEmpty(this.o) && !C464000I1j.LIZIZ()) {
                setIconLottie(this.o);
            } else if (!TextUtils.isEmpty(this.f2795m)) {
                setIcon(this.f2795m);
            }
            if (!TextUtils.isEmpty(this.s) && !C464000I1j.LIZIZ()) {
                setBackgroundLottie(this.s);
            } else if (!TextUtils.isEmpty(this.q)) {
                setBackground(this.q);
            }
            this.v = this.u;
            ConstraintLayout view2 = getContain();
            Drawable drawable2 = getContext().getResources().getDrawable(R.drawable.__res_0x7f0849fb);
            Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
            Intrinsics.checkNotNullParameter(view2, "view");
            view2.setBackground(drawable2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getContain(), new ACListenerS36S0200000_23(this, diamondMessage, 16));
        this.a = diamondMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0cLg, android.view.animation.Animation] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0cLf, android.view.animation.Animation] */
    public C1012590cLe(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = "";
        this.f2795m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.f2796t = "system";
        this.u = "system";
        this.v = "system";
        int iDip2Px = (int) UIUtils.dip2Px(context, 68.0f);
        this.x = iDip2Px;
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 68.0f);
        this.y = iDip2Px2;
        this.z = (int) UIUtils.dip2Px(context, 200.0f);
        ?? r2 = new Animation() { // from class: X.0cLg
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                if (this.a.getMode() == 1) {
                    return;
                }
                if (this.a.getMode() == 3) {
                    ViewGroup.LayoutParams layoutParams = this.a.getContain().getLayoutParams();
                    layoutParams.width = (int) (UIUtils.dip2Px(context, 114.0f) - (UIUtils.dip2Px(context, 12.0f) * f));
                    layoutParams.height = (int) (UIUtils.dip2Px(context, 56.0f) - (UIUtils.dip2Px(context, 20.0f) * f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getContain(), layoutParams);
                }
                if (this.a.getMode() == 2) {
                    ViewGroup.LayoutParams layoutParams2 = this.a.getContain().getLayoutParams();
                    layoutParams2.height = (int) (UIUtils.dip2Px(context, 56.0f) - (UIUtils.dip2Px(context, 20.0f) * f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getContain(), layoutParams2);
                }
                AnimationImageView animationImageView = this.a.j;
                DmtTextView dmtTextView = null;
                if (animationImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                    animationImageView = null;
                }
                float f2 = 1 - f;
                animationImageView.setAlpha(f2);
                DmtTextView dmtTextView2 = this.a.i;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("descTv");
                    dmtTextView2 = null;
                }
                dmtTextView2.setAlpha(f2);
                SmartImageView smartImageView = this.a.h;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                    smartImageView = null;
                }
                smartImageView.setAlpha(f2);
                AnimationImageView animationImageView2 = this.a.g;
                if (animationImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView2 = null;
                }
                animationImageView2.setAlpha(f2);
                DmtTextView dmtTextView3 = this.a.f;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                    dmtTextView3 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = dmtTextView3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams.topMargin = (int) (UIUtils.dip2Px(context, 12.0f) - (UIUtils.dip2Px(context, 1.0f) * f));
                marginLayoutParams.leftMargin = (int) (UIUtils.dip2Px(context, 38.0f) - (UIUtils.dip2Px(context, 24.0f) * f));
                DmtTextView dmtTextView4 = this.a.f;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                } else {
                    dmtTextView = dmtTextView4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
            }
        };
        this.A = r2;
        ?? r3 = new Animation() { // from class: X.0cLf
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                if (this.a.getMode() == 1) {
                    return;
                }
                if (this.a.getMode() == 3) {
                    ViewGroup.LayoutParams layoutParams = this.a.getContain().getLayoutParams();
                    layoutParams.height = (int) (UIUtils.dip2Px(context, 36.0f) + (UIUtils.dip2Px(context, 20.0f) * f));
                    layoutParams.width = (int) (UIUtils.dip2Px(context, 102.0f) + (UIUtils.dip2Px(context, 12.0f) * f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getContain(), layoutParams);
                }
                if (this.a.getMode() == 2) {
                    ViewGroup.LayoutParams layoutParams2 = this.a.getContain().getLayoutParams();
                    layoutParams2.height = (int) (UIUtils.dip2Px(context, 36.0f) + (UIUtils.dip2Px(context, 20.0f) * f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getContain(), layoutParams2);
                }
                AnimationImageView animationImageView = this.a.j;
                DmtTextView dmtTextView = null;
                if (animationImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                    animationImageView = null;
                }
                animationImageView.setAlpha(f);
                DmtTextView dmtTextView2 = this.a.i;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("descTv");
                    dmtTextView2 = null;
                }
                dmtTextView2.setAlpha(f);
                SmartImageView smartImageView = this.a.h;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                    smartImageView = null;
                }
                smartImageView.setAlpha(f);
                AnimationImageView animationImageView2 = this.a.g;
                if (animationImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
                    animationImageView2 = null;
                }
                animationImageView2.setAlpha(f);
                DmtTextView dmtTextView3 = this.a.f;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                    dmtTextView3 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = dmtTextView3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams.topMargin = (int) (UIUtils.dip2Px(context, 11.0f) + (UIUtils.dip2Px(context, 1.0f) * f));
                marginLayoutParams.leftMargin = (int) (UIUtils.dip2Px(context, 24.0f) + (UIUtils.dip2Px(context, 14.0f) * f));
                DmtTextView dmtTextView4 = this.a.f;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                } else {
                    dmtTextView = dmtTextView4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
            }
        };
        this.B = r3;
        float fDip2Px = UIUtils.dip2Px(context, 375.0f) - UIUtils.getScreenWidth(context);
        if (fDip2Px > 0.0f) {
            this.x = iDip2Px - ((int) (fDip2Px / 2));
        }
        if (this.x < UIUtils.dip2Px(context, 50.0f)) {
            this.x = iDip2Px2;
        }
        View viewInflate = ViewGroup.inflate(context, R.layout.__res_0x7f0d26c8, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        setContain((ConstraintLayout) viewInflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f4_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f4__res_0x7f0a2b9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (AnimationImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f4__res_0x7f0a2b9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (AnimationImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f47);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        r3.setDuration(250L);
        r2.setDuration(250L);
        r3.setAnimationListener(new Animation.AnimationListener() { // from class: X.0cLi
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAnimationEnd: ");
                DmtTextView dmtTextView = this.a.f;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                    dmtTextView = null;
                }
                sb.append((Object) dmtTextView.getText());
                StringBuilderCache.release(sb);
                if (this.a.getMode() == 3) {
                    C1012590cLe c1012590cLe = this.a;
                    if (!c1012590cLe.w) {
                        ViewGroup.LayoutParams layoutParams = c1012590cLe.getContain().getLayoutParams();
                        layoutParams.height = (int) UIUtils.dip2Px(context, 56.0f);
                        layoutParams.width = (int) UIUtils.dip2Px(context, 114.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getContain(), layoutParams);
                    }
                }
            }
        });
        r2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0cLh
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAnimationEnd: ");
                DmtTextView dmtTextView = this.a.f;
                DmtTextView dmtTextView2 = null;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                    dmtTextView = null;
                }
                sb.append((Object) dmtTextView.getText());
                StringBuilderCache.release(sb);
                if (this.a.getMode() == 3) {
                    C1012590cLe c1012590cLe = this.a;
                    if (c1012590cLe.w && 3 == c1012590cLe.getMode()) {
                        ViewGroup.LayoutParams layoutParams = c1012590cLe.getContain().getLayoutParams();
                        layoutParams.height = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 36.0f);
                        layoutParams.width = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 102.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1012590cLe.getContain(), layoutParams);
                        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                        layoutParams2.topToTop = 0;
                        layoutParams2.startToStart = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 11.0f);
                        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 14.0f);
                        DmtTextView dmtTextView3 = c1012590cLe.f;
                        if (dmtTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                        } else {
                            dmtTextView2 = dmtTextView3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams2);
                        c1012590cLe.H1(true);
                        c1012590cLe.w = true;
                    }
                }
            }
        });
        AnimationImageView animationImageView = this.j;
        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = null;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            animationImageView = null;
        }
        animationImageView.setRepeatCount(-1);
        AnimationImageView animationImageView2 = this.g;
        if (animationImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundLottieView");
            animationImageView2 = null;
        }
        animationImageView2.setRepeatCount(-1);
        C531090KlU c531090KlU = C531090KlU.a;
        DmtTextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView = null;
        }
        Intrinsics.checkNotNullParameter(textView, "textView");
        Typeface typeface = C531090KlU.c;
        if (typeface != null && !Intrinsics.areEqual(typeface, Typeface.DEFAULT_BOLD)) {
            textView.setTypeface(C531090KlU.c);
            return;
        }
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        if (!FileUtils.LIZ(c531090KlU.LIZIZ())) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            return;
        }
        File file = new File(c531090KlU.LIZIZ());
        if (!file.exists()) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            return;
        }
        try {
            typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(file);
            C531090KlU.c = typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.dia.do.nea19", "setefonty", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("nearby error create typeface: ", e.getMessage()));
        }
        if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null && !Intrinsics.areEqual(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, Typeface.DEFAULT)) {
            textView.setTypeface(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
        } else {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }
}
