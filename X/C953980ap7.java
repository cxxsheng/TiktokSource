package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HonorWallBg;
import com.bytedance.android.live.base.model.user.HonorWallContent;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ap7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C953980ap7 extends FrameLayout implements InterfaceC954130apM {
    public InterfaceC954850aqW a;
    public ViewGroup b;
    public HSImageView c;
    public LiveViewStub d;
    public LiveViewStub e;
    public InterfaceC953990ap8 f;
    public InterfaceC953990ap8 g;

    public final InterfaceC953990ap8 getBusinessViewHolder() {
        return this.g;
    }

    public InterfaceC954850aqW getProfileContext() {
        return this.a;
    }

    public final InterfaceC953990ap8 getTitleViewHolder() {
        return this.f;
    }

    @Override // X.InterfaceC954060apF
    public final void LIZIZ() {
        this.f.LIZIZ();
        this.g.LIZIZ();
    }

    @Override // X.InterfaceC954060apF
    public final void onViewDestroy() {
        this.f.onViewDestroy();
        this.g.onViewDestroy();
    }

    @Override // X.InterfaceC954060apF
    public final void onViewShow() {
        this.f.onViewShow();
        this.g.onViewShow();
    }

    @Override // X.InterfaceC954060apF
    public final void initView() throws Throwable {
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_HONOUR_CARD_NEW;
            Context context = getContext();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d405d, this, true);
        }
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r8m);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7r);
        this.d = (LiveViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yxh);
        this.e = (LiveViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yxf);
        LiveViewStub liveViewStub = this.d;
        if (liveViewStub != null) {
            this.f.LJI(liveViewStub);
        }
        LiveViewStub liveViewStub2 = this.e;
        if (liveViewStub2 != null) {
            this.g.LJI(liveViewStub2);
        }
    }

    @Override // X.InterfaceC954140apN
    public void setProfileContext(InterfaceC954850aqW interfaceC954850aqW) {
        this.a = interfaceC954850aqW;
    }

    public final void setBusinessViewHolder(InterfaceC953990ap8 interfaceC953990ap8) {
        Intrinsics.checkNotNullParameter(interfaceC953990ap8, "<set-?>");
        this.g = interfaceC953990ap8;
    }

    public final void setTitleViewHolder(InterfaceC953990ap8 interfaceC953990ap8) {
        Intrinsics.checkNotNullParameter(interfaceC953990ap8, "<set-?>");
        this.f = interfaceC953990ap8;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.hon1.ite.sta49.sta50", "com_bytedance_android_live_profile_standard_honour_items_standardv3_StandardHonourCardViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIZILJ(HonorWallElement honorWallElement) {
        HonorWallBg honorWallBg;
        boolean z;
        int iLJIIJ;
        int iLJIIJ2;
        int iLJIIJ3;
        String colorEnd;
        HonorWallContent honorWallContent = honorWallElement.getHonorWallContent();
        if (honorWallContent != null && (honorWallBg = honorWallContent.getHonorWallBg()) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            int iLJIIJ4 = 0;
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(1);
            gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(8));
            gradientDrawable.setGradientRadius(UtilityKotlinExtentionsKt.LJIIIZ(80));
            gradientDrawable.setGradientCenter(0.0f, 0.0f);
            String colorStart = honorWallBg.getColorStart();
            if (colorStart != null && colorStart.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (colorEnd = honorWallBg.getColorEnd()) != null && colorEnd.length() != 0) {
                try {
                    gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(honorWallBg.getColorStart()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(honorWallBg.getColorEnd())});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.hon1.ite.sta49.sta50", "inba", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse background color error: ");
                    sb.append(e.getMessage());
                    ALogger.e("StandardHonourCardViewV3", StringBuilderCache.release(sb));
                    SafetyGuard.ensureNotReachHere(e, (String) null);
                }
            }
            String borderColor = honorWallBg.getBorderColor();
            if (borderColor != null && borderColor.length() != 0) {
                try {
                    gradientDrawable.setStroke((int) UtilityKotlinExtentionsKt.LJIIIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(honorWallBg.getBorderColor()));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.sta7.hon1.ite.sta49.sta50", "inba", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parse background border error: ");
                    sb2.append(e2.getMessage());
                    ALogger.e("StandardHonourCardViewV3", StringBuilderCache.release(sb2));
                    SafetyGuard.ensureNotReachHere(e2, (String) null);
                }
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.setBackground(gradientDrawable);
            }
            HSImageView hSImageView = this.c;
            if (hSImageView != null) {
                IImageModel icon = honorWallBg.getIcon();
                if (icon != null) {
                    iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(icon.getWidth());
                } else {
                    iLJIIJ3 = 0;
                }
                LayoutParamExtensionsKt.LJIILL(hSImageView, iLJIIJ3);
            }
            HSImageView hSImageView2 = this.c;
            if (hSImageView2 != null) {
                IImageModel icon2 = honorWallBg.getIcon();
                if (icon2 != null) {
                    iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(icon2.getHeight());
                } else {
                    iLJIIJ2 = 0;
                }
                LayoutParamExtensionsKt.LJIIJ(hSImageView2, iLJIIJ2);
            }
            HSImageView hSImageView3 = this.c;
            IImageModel icon3 = honorWallBg.getIcon();
            IImageModel icon4 = honorWallBg.getIcon();
            if (icon4 != null) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(icon4.getWidth());
            } else {
                iLJIIJ = 0;
            }
            IImageModel icon5 = honorWallBg.getIcon();
            if (icon5 != null) {
                iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(icon5.getHeight());
            }
            ImageLoader.LJI(hSImageView3, icon3, iLJIIJ, iLJIIJ4);
        }
    }

    @Override // X.InterfaceC954130apM
    public final void LJIIJ(InterfaceC953990ap8 interfaceC953990ap8, InterfaceC953990ap8 interfaceC953990ap82) {
        if (interfaceC953990ap8 != null) {
            this.f = interfaceC953990ap8;
        }
        if (interfaceC953990ap82 != null) {
            this.g = interfaceC953990ap82;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C953980ap7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C953930ap2();
        this.g = new C953930ap2();
    }

    @Override // X.InterfaceC954060apF
    public final void LJIILLIIL(InterfaceC954050apE item, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        ProfileText honorWallTopDisplay;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        LJIIZILJ(elementInfo);
        InterfaceC953990ap8 interfaceC953990ap8 = this.f;
        HonorWallContent honorWallContent = elementInfo.getHonorWallContent();
        ProfileText honorWallBottomDisplay = null;
        if (honorWallContent != null) {
            honorWallTopDisplay = honorWallContent.getHonorWallTopDisplay();
        } else {
            honorWallTopDisplay = null;
        }
        interfaceC953990ap8.LJIIJJI(honorWallTopDisplay, elementInfo, profileUser, profileContext);
        InterfaceC953990ap8 interfaceC953990ap82 = this.g;
        HonorWallContent honorWallContent2 = elementInfo.getHonorWallContent();
        if (honorWallContent2 != null) {
            honorWallBottomDisplay = honorWallContent2.getHonorWallBottomDisplay();
        }
        interfaceC953990ap82.LJIIJJI(honorWallBottomDisplay, elementInfo, profileUser, profileContext);
    }

    @Override // X.InterfaceC954060apF
    public final void LJIIIZ(InterfaceC954050apE item, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        ProfileText honorWallTopDisplay;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.drawable.__res_0x7f087063);
        }
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView, -2);
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView2, -2);
        }
        HSImageView hSImageView3 = this.c;
        if (hSImageView3 != null) {
            C953670aoc.LIZIZ(hSImageView3);
        }
        LJIIZILJ(elementInfo);
        InterfaceC953990ap8 interfaceC953990ap8 = this.f;
        HonorWallContent honorWallContent = elementInfo.getHonorWallContent();
        ProfileText honorWallBottomDisplay = null;
        if (honorWallContent != null) {
            honorWallTopDisplay = honorWallContent.getHonorWallTopDisplay();
        } else {
            honorWallTopDisplay = null;
        }
        interfaceC953990ap8.LJFF(honorWallTopDisplay, elementInfo, profileUser, profileContext);
        InterfaceC953990ap8 interfaceC953990ap82 = this.g;
        HonorWallContent honorWallContent2 = elementInfo.getHonorWallContent();
        if (honorWallContent2 != null) {
            honorWallBottomDisplay = honorWallContent2.getHonorWallBottomDisplay();
        }
        interfaceC953990ap82.LJFF(honorWallBottomDisplay, elementInfo, profileUser, profileContext);
    }
}
