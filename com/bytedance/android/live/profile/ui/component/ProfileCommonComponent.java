package com.bytedance.android.live.profile.ui.component;

import O.O;
import X.C1486650ogG;
import X.C1621630sBy;
import X.C955110aqw;
import X.InterfaceC1636390sZm;
import X.InterfaceC953360ao7;
import X.InterfaceC954800aqR;
import X.InterfaceC955240ar9;
import Y.ACListenerS14S0101000_22;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS59S0100000_22;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileBasicArea;
import com.bytedance.android.live.base.model.user.ProfileConstant$ProfileType;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.ProfileStyleParams;
import com.bytedance.android.live.base.model.user.ShopEntrance;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.ProfileCommonComponent;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class ProfileCommonComponent implements InterfaceC955240ar9 {
    public final InterfaceC953360ao7 LIZ;
    public final Fragment LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public int LJI;
    public final List<String> LJII;

    @Override // X.InterfaceC955240ar9
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZJ() {
    }

    @Override // X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.CommonComponent.INSTANCE;
    }

    public final HSImageView LJI() {
        return (HSImageView) this.LJFF.getValue();
    }

    public final ConstraintLayout LJIIIZ() {
        return (ConstraintLayout) this.LJ.getValue();
    }

    public final TextView LJIIJ() {
        return (TextView) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        int i = this.LJI;
        if (i != 0) {
            this.LIZ.LIZ().pl1(i, "live_personal_card");
        }
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            this.LIZ.LIZIZ().bi(TrackArea.BasicAreaArea, (String) it.next());
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
        ProfileCustomSkin profileCustomSkin;
        final ProfileCustomSkin.GradientColor gradientColor;
        TextView textViewLJIIJ;
        if ((obj instanceof ProfileSkin) && (profileCustomSkin = ((ProfileSkin) obj).skin) != null && (gradientColor = profileCustomSkin.nickNameColor) != null && !TextUtils.isEmpty(gradientColor.from) && !TextUtils.isEmpty(gradientColor.to) && (textViewLJIIJ = LJIIJ()) != null) {
            TimonTransmit.android_view_View_post(textViewLJIIJ, new Runnable() { // from class: X.0aoT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProfileCommonComponent profileCommonComponent = this.a;
                    profileCommonComponent.LIZ(profileCommonComponent.LJIIJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(gradientColor.from), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(gradientColor.to));
                }
            });
        }
    }

    public ProfileCommonComponent(InterfaceC953360ao7 hostBehavior) {
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        this.LIZ = hostBehavior;
        this.LIZIZ = hostBehavior.LIZLLL();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 339));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 341));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 340));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 338));
        this.LJII = new ArrayList();
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileCommonComponent update");
        ConstraintLayout constraintLayoutLJIIIZ = LJIIIZ();
        if (constraintLayoutLJIIIZ != null) {
            constraintLayoutLJIIIZ.setVisibility(8);
        }
        HSImageView hSImageViewLJI = LJI();
        if (hSImageViewLJI != null) {
            hSImageViewLJI.setVisibility(8);
        }
        HSImageView hSImageViewLJI2 = LJI();
        if (hSImageViewLJI2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageViewLJI2, null);
        }
        HSImageView hSImageViewLJI3 = LJI();
        if (hSImageViewLJI3 != null) {
            hSImageViewLJI3.setClickable(false);
        }
        this.LJI = 0;
        ((ArrayList) this.LJII).clear();
        TextView textViewLJIIJ = LJIIJ();
        if (textViewLJIIJ != null) {
            TimonTransmit.android_view_View_post(textViewLJIIJ, new Runnable() { // from class: X.0aoU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLJ = C1621630sBy.LJ(R.color.__res_0x7f062117);
                    ProfileCommonComponent profileCommonComponent = this.a;
                    profileCommonComponent.LIZ(profileCommonComponent.LJIIJ(), iLJ, iLJ);
                }
            });
        }
        LIZLLL(newUser);
        LJII(newUser.mProfileSkin);
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        boolean z;
        IImageModel iImageModel;
        ShopEntrance shopEntrance;
        int i;
        ProfileStyleParams profileStyleParams;
        ProfileStyleParams profileStyleParams2;
        ConstraintLayout constraintLayoutLJIIIZ;
        String strLJJIII;
        ProfileCustomSkin profileCustomSkin;
        ImageView imageView;
        Drawable background;
        TextView textView;
        ImageView imageView2;
        Drawable background2;
        GradientDrawable gradientDrawable;
        IImageModel iImageModel2;
        Intrinsics.checkNotNullParameter(user, "user");
        if (!user.isVcdContentAuthorized()) {
            TextView textViewLJIIJ = LJIIJ();
            if (textViewLJIIJ != null) {
                textViewLJIIJ.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a79f));
                return;
            }
            return;
        }
        TextView textViewLJIIJ2 = LJIIJ();
        String str = "";
        if (textViewLJIIJ2 != null) {
            String displayName = user.getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            textViewLJIIJ2.setText(displayName);
        }
        TextView textViewLJIIJ3 = LJIIJ();
        String displayName2 = user.getDisplayName();
        if (displayName2 == null) {
            displayName2 = "";
        }
        boolean z2 = true;
        LiveAccessibilityHelper.LIZIZ(textViewLJIIJ3, displayName2, true);
        TextView textViewLJIIJ4 = LJIIJ();
        if (textViewLJIIJ4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLJIIJ4, new ACListenerS59S0100000_22(this, 12));
        }
        ((ArrayList) this.LJII).add("user_name");
        BaseProfileInfo baseProfileInfo = user.baseProfileInfo;
        if (baseProfileInfo != null && (iImageModel2 = baseProfileInfo.avatarThumb) != null) {
            ImageLoader.LJI((HSImageView) this.LIZJ.getValue(), iImageModel2, UtilityKotlinExtentionsKt.LJIIJ(72), UtilityKotlinExtentionsKt.LJIIJ(72));
        }
        View view = (View) this.LIZJ.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS59S0100000_22(this, 11));
        }
        View view2 = (View) this.LIZJ.getValue();
        if (view2 != null) {
            view2.setImportantForAccessibility(1);
        }
        View view3 = (View) this.LIZJ.getValue();
        Object[] objArr = new Object[1];
        String displayName3 = user.getDisplayName();
        if (displayName3 != null) {
            str = displayName3;
        }
        objArr[0] = str;
        LiveAccessibilityHelper.LIZIZ(view3, C1621630sBy.LJJIIJ(R.string.__res_0x7f11abf9, objArr), true);
        ((ArrayList) this.LJII).add("avatar");
        String accessibilityText = null;
        if (new SettingKey<Boolean>() { // from class: X.07zU
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && (shopEntrance = user.shopEntrance) != null && (i = shopEntrance.entranceType) != 0 && (((profileStyleParams = user.getProfileStyleParams()) == null || ((int) profileStyleParams.getProfileStyle()) != ProfileConstant$ProfileType.WINDOW.getType()) && (((profileStyleParams2 = user.getProfileStyleParams()) == null || ((int) profileStyleParams2.getProfileStyle()) != ProfileConstant$ProfileType.SHOP.getType()) && (constraintLayoutLJIIIZ = LJIIIZ()) != null))) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayoutLJIIIZ, R.id.o___res_0x7f0a661b);
            if (i == 1) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a51d);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a51e);
            }
            textView2.setText(strLJJIII);
            constraintLayoutLJIIIZ.setVisibility(0);
            this.LJI = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayoutLJIIIZ, new ACListenerS14S0101000_22(this, i, 0));
            ProfileSkin profileSkin = user.mProfileSkin;
            if (profileSkin != null && (profileCustomSkin = profileSkin.skin) != null && profileCustomSkin.honorWallSkin != null && C955110aqw.LIZ.getValue().LJI()) {
                try {
                    Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086344);
                    if ((drawableLJIIJJI instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableLJIIJJI) != null) {
                        gradientDrawable.mutate();
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                        ConstraintLayout constraintLayoutLJIIIZ2 = LJIIIZ();
                        if (constraintLayoutLJIIIZ2 != null) {
                            constraintLayoutLJIIIZ2.setBackground(gradientDrawable);
                        }
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");
                    ConstraintLayout constraintLayoutLJIIIZ3 = LJIIIZ();
                    if (constraintLayoutLJIIIZ3 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayoutLJIIIZ3, R.id.o___res_0x7f0a661a)) != null && (background2 = imageView2.getBackground()) != null) {
                        background2.mutate();
                        background2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC_ATOP);
                    }
                    ConstraintLayout constraintLayoutLJIIIZ4 = LJIIIZ();
                    if (constraintLayoutLJIIIZ4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayoutLJIIIZ4, R.id.o___res_0x7f0a661b)) != null) {
                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        textView.setAlpha(1.0f);
                    }
                    ConstraintLayout constraintLayoutLJIIIZ5 = LJIIIZ();
                    if (constraintLayoutLJIIIZ5 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayoutLJIIIZ5, R.id.o___res_0x7f0a6619)) != null && (background = imageView.getBackground()) != null) {
                        background.mutate();
                        background.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC_ATOP);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.pro128", "losho1entski", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("NewUserProfile", O.C("loadShopEntranceSkin error: ", e.getMessage()));
                }
            }
            ((ArrayList) this.LJII).add("small_shop_entrance");
        }
        ProfileBasicArea profileBasicArea = user.basicArea;
        if (profileBasicArea != null && (iImageModel = profileBasicArea.gradeIcon) != null) {
            HSImageView hSImageViewLJI = LJI();
            if (hSImageViewLJI != null) {
                hSImageViewLJI.setVisibility(0);
            }
            HSImageView hSImageViewLJI2 = LJI();
            if (hSImageViewLJI2 != null) {
                LayoutParamExtensionsKt.LJIILL(hSImageViewLJI2, UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getWidth()));
            }
            HSImageView hSImageViewLJI3 = LJI();
            if (hSImageViewLJI3 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageViewLJI3, UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getHeight()));
            }
            ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).convertHonorImageModel(iImageModel);
            if (new SettingKey<Boolean>() { // from class: X.07zj
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ImageUtil.LJIIIZ(LJI(), iImageModel, null);
            } else {
                ImageLoader.LJFF(LJI(), iImageModel);
            }
            if (ProfileContextKt.LJIIL(this.LIZ.LIZIZ())) {
                HSImageView hSImageViewLJI4 = LJI();
                if (hSImageViewLJI4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageViewLJI4, new ACListenerS35S0200000_22(this, iImageModel, 4));
                }
                HSImageView hSImageViewLJI5 = LJI();
                if (hSImageViewLJI5 != null) {
                    ViewCompat.setAccessibilityDelegate(hSImageViewLJI5, null);
                }
                HSImageView hSImageViewLJI6 = LJI();
                IImageModel.IContent imageContent = iImageModel.getImageContent();
                if (imageContent != null) {
                    accessibilityText = imageContent.getAccessibilityText();
                }
                LiveAccessibilityHelper.LIZIZ(hSImageViewLJI6, accessibilityText, true);
            } else {
                HSImageView hSImageViewLJI7 = LJI();
                if (hSImageViewLJI7 != null) {
                    ViewCompat.setAccessibilityDelegate(hSImageViewLJI7, null);
                }
                HSImageView hSImageViewLJI8 = LJI();
                IImageModel.IContent imageContent2 = iImageModel.getImageContent();
                if (imageContent2 != null) {
                    accessibilityText = imageContent2.getAccessibilityText();
                }
                LiveAccessibilityHelper.addContentDescription(hSImageViewLJI8, accessibilityText, TextView.class);
            }
        }
        TextView textViewLJIIJ5 = LJIIJ();
        if (textViewLJIIJ5 != null) {
            LayoutParamExtensionsKt.LJIILIIL(textViewLJIIJ5, UtilityKotlinExtentionsKt.LJIIJ(16));
        }
        HSImageView hSImageViewLJI9 = LJI();
        if (hSImageViewLJI9 != null) {
            LayoutParamExtensionsKt.LJIIL(hSImageViewLJI9, UtilityKotlinExtentionsKt.LJIIJ(6));
        }
        HSImageView hSImageViewLJI10 = LJI();
        if (hSImageViewLJI10 != null) {
            LayoutParamExtensionsKt.LJIILIIL(hSImageViewLJI10, UtilityKotlinExtentionsKt.LJIIJ(10));
        }
        ConstraintLayout constraintLayoutLJIIIZ6 = LJIIIZ();
        if (constraintLayoutLJIIIZ6 != null) {
            LayoutParamExtensionsKt.LJIILIIL(constraintLayoutLJIIIZ6, UtilityKotlinExtentionsKt.LJIIJ(16));
        }
        HSImageView hSImageViewLJI11 = LJI();
        if (hSImageViewLJI11 != null && hSImageViewLJI11.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        ConstraintLayout constraintLayoutLJIIIZ7 = LJIIIZ();
        if (constraintLayoutLJIIIZ7 == null || constraintLayoutLJIIIZ7.getVisibility() != 0) {
            z2 = false;
        }
        if (z) {
            if (z2) {
                TextView textViewLJIIJ6 = LJIIJ();
                if (textViewLJIIJ6 != null) {
                    LayoutParamExtensionsKt.LJIILIIL(textViewLJIIJ6, 0);
                    return;
                }
                return;
            }
            TextView textViewLJIIJ7 = LJIIJ();
            if (textViewLJIIJ7 != null) {
                LayoutParamExtensionsKt.LJIILIIL(textViewLJIIJ7, 0);
            }
            HSImageView hSImageViewLJI12 = LJI();
            if (hSImageViewLJI12 == null) {
                return;
            }
            LayoutParamExtensionsKt.LJIILIIL(hSImageViewLJI12, UtilityKotlinExtentionsKt.LJIIJ(16));
        }
    }

    public final void LIZ(TextView textView, int i, int i2) {
        if (textView != null) {
            textView.getPaint().setShader(new LinearGradient(0.0f, textView.getHeight(), 0.0f, 0.0f, i, i2, Shader.TileMode.CLAMP));
            textView.invalidate();
        }
    }
}
