package com.bytedance.android.live.profile.ui.component;

import X.C1604960rl5;
import X.C1615660s2L;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1639130seC;
import X.C953670aoc;
import X.C954840aqV;
import X.C955110aqw;
import X.InterfaceC1614280s07;
import X.InterfaceC953360ao7;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import X.InterfaceC955240ar9;
import Y.ATListenerS628S0100000_22;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.IImageModelExt;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.ProfileSkinCustomComponent;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileSkinCustomComponent implements InterfaceC955240ar9 {
    public final InterfaceC953360ao7 LIZ;
    public final Lazy LIZIZ;
    public final ATListenerS628S0100000_22 LIZJ;

    @Override // X.InterfaceC955240ar9
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZJ() {
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.SkinCustom.INSTANCE;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public ProfileSkinCustomComponent(InterfaceC953360ao7 hostBehavior) {
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        this.LIZ = hostBehavior;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 345));
        this.LIZJ = new ATListenerS628S0100000_22(this, 1);
    }

    public static AbstractDraweeController LJIIIZ(IImageModel iImageModel) {
        if (UtilityKotlinExtentionsKt.LJIILJJIL(iImageModel)) {
            return null;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iImageModel));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        return pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
    }

    public final <T extends View> T LJI(int i) {
        View view = this.LIZ.LIZLLL().getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
        if (obj instanceof ProfileSkin) {
            ProfileSkin profileSkin = (ProfileSkin) obj;
            LJIIJ(profileSkin.skin);
            LJIIJJI(profileSkin.skin);
        }
    }

    public final void LJIIJ(ProfileCustomSkin profileCustomSkin) {
        IImageModel iImageModel;
        View view;
        HSImageView hSImageView;
        if (profileCustomSkin == null) {
            return;
        }
        C1604960rl5 c1604960rl5 = (C1604960rl5) C1635900sYz.LIZ().getDressData(profileCustomSkin.avatarBorderDressId, 1, "ProfileSkinCustomComponent: parseCustomSkin");
        if (c1604960rl5 == null || (iImageModel = c1604960rl5.LIZ) == null) {
            iImageModel = profileCustomSkin.avatarBorder;
        }
        if (iImageModel != null && (view = this.LIZ.LIZLLL().getView()) != null && (hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r5h)) != null) {
            if (new SettingKey<Boolean>() { // from class: X.0arZ
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                layoutParams.width = C1621630sBy.LIZJ(94.0f);
                layoutParams.height = C1621630sBy.LIZJ(94.0f);
                hSImageView.requestLayout();
            }
            if (new SettingKey<Boolean>() { // from class: X.0arY
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ImageLoader.LJIILJJIL(hSImageView, iImageModel, null, -1, -1, null, null, true);
            } else {
                ImageLoader.LJFF(hSImageView, iImageModel);
            }
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        String str2;
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin profileCustomSkin2;
        ProfileSkin profileSkin;
        ProfileCustomSkin profileCustomSkin3;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileSkinCustomComponent update");
        C954840aqV c954840aqVLIZIZ = this.LIZ.LIZIZ();
        if (c954840aqVLIZIZ == null) {
            return;
        }
        ProfileCustomSkin profileCustomSkin4 = null;
        if (c954840aqVLIZIZ.tn() != null) {
            NewProfileUser newProfileUserTn = c954840aqVLIZIZ.tn();
            if (newProfileUserTn != null && (profileSkin = newProfileUserTn.mProfileSkin) != null && (profileCustomSkin3 = profileSkin.skin) != null) {
                str = profileCustomSkin3.avatarBorderDressId;
            } else {
                str = null;
            }
            ProfileSkin profileSkin2 = newUser.mProfileSkin;
            if (profileSkin2 != null && (profileCustomSkin2 = profileSkin2.skin) != null) {
                str2 = profileCustomSkin2.avatarBorderDressId;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) LJI(R.id.r5h);
                if (simpleDraweeView != null) {
                    simpleDraweeView.setImageURI((String) null);
                }
                ProfileSkin profileSkin3 = newUser.mProfileSkin;
                if (profileSkin3 != null) {
                    profileCustomSkin = profileSkin3.skin;
                } else {
                    profileCustomSkin = null;
                }
                LJIIJ(profileCustomSkin);
            }
        }
        C954840aqV c954840aqVLIZIZ2 = this.LIZ.LIZIZ();
        if (c954840aqVLIZIZ2 != null && ProfileContextKt.LJFF(c954840aqVLIZIZ2)) {
            View view = this.LIZ.LIZLLL().getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r8s)) != null) {
                C953670aoc.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "#0C161823");
            }
            HSImageView hSImageView = (HSImageView) LJI(R.id.r62);
            if (hSImageView != null) {
                C953670aoc.LIZIZ(hSImageView);
            }
            HSImageView hSImageView2 = (HSImageView) LJI(R.id.r64);
            if (hSImageView2 != null) {
                C953670aoc.LIZIZ(hSImageView2);
                LayoutParamExtensionsKt.LJIIJ(hSImageView2, 0);
            }
            View viewLJI = LJI(R.id.r65);
            if (viewLJI != null) {
                viewLJI.setBackground(null);
            }
            HSImageView hSImageView3 = (HSImageView) LJI(R.id.new_profile_top_skin_image_static_2);
            if (hSImageView3 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageView3, 0);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView3, null);
                C953670aoc.LIZIZ(hSImageView3);
            }
            View viewLJI2 = LJI(R.id.new_profile_top_skin_image);
            if (viewLJI2 != null) {
                LayoutParamExtensionsKt.LJIIJ(viewLJI2, 0);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJI2, null);
                viewLJI2.setBackground(null);
            }
            HSImageView hSImageView4 = (HSImageView) LJI(R.id.new_profile_top_skin_image_extend);
            if (hSImageView4 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageView4, 0);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView4, null);
                C953670aoc.LIZIZ(hSImageView4);
            }
            HSImageView hSImageView5 = (HSImageView) LJI(R.id.r8r);
            if (hSImageView5 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageView5, 0);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView5, null);
                C953670aoc.LIZIZ(hSImageView5);
            }
            View viewLJI3 = LJI(R.id.r8q);
            if (viewLJI3 != null) {
                LayoutParamExtensionsKt.LJIIJ(viewLJI3, 0);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJI3, null);
                viewLJI3.setBackground(null);
            }
            HSImageView hSImageView6 = (HSImageView) LJI(R.id.r8p);
            if (hSImageView6 != null) {
                LayoutParamExtensionsKt.LJIIJ(hSImageView6, 0);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView6, null);
                C953670aoc.LIZIZ(hSImageView6);
            }
            ProfileSkin profileSkin4 = newUser.mProfileSkin;
            if (profileSkin4 != null) {
                profileCustomSkin4 = profileSkin4.skin;
            }
            LJIIJJI(profileCustomSkin4);
        }
    }

    public final void LJIIJJI(ProfileCustomSkin profileCustomSkin) {
        C954840aqV c954840aqVLIZIZ;
        int i;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        IImageModelExt iImageModelExt;
        ProfileCustomSkin.ExtendTopBorder extendTopBorder;
        int i2;
        int iLJJI;
        ProfileCustomSkin.GradientColor gradientColor;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        float[] fArr;
        ResizeOptions resizeOptions;
        String str;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (profileCustomSkin == null || (c954840aqVLIZIZ = this.LIZ.LIZIZ()) == null) {
            return;
        }
        ProfileCustomSkin.BgUI bgUI = profileCustomSkin.bgSkin;
        if (bgUI != null && (str = bgUI.dividerColor) != null && (view2 = this.LIZ.LIZLLL().getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.r8s)) != null) {
            C953670aoc.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, str);
        }
        IImageModel iImageModelNl = c954840aqVLIZIZ.nl(DressType.PanelBgPng);
        if (iImageModelNl != null) {
            if (((InterfaceC954850aqW) this.LIZIZ.getValue()).aa0()) {
                HSImageView hSImageView = (HSImageView) LJI(R.id.r64);
                if (hSImageView != null) {
                    LayoutParamExtensionsKt.LJIIJ(hSImageView, (int) ((((InterfaceC954850aqW) this.LIZIZ.getValue()).En(null) / iImageModelNl.getWidth()) * iImageModelNl.getHeight()));
                    ImageLoader.LJFF(hSImageView, iImageModelNl);
                }
            } else {
                PointF pointF = new PointF(0.5f, 0.0f);
                DraweeView draweeView = (DraweeView) LJI(R.id.r62);
                if (draweeView != null) {
                    int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iImageModelNl.getWidth());
                    int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(iImageModelNl.getHeight());
                    TransmitHandler transmitHandler = ImageLoader.LIZ;
                    if (iImageModelNl.getUrls() != null && iImageModelNl.getUrls().size() != 0) {
                        if (iLJIIJ < 0 || iLJIIJ2 < 0) {
                            iLJIIJ = draweeView.getMeasuredWidth();
                            iLJIIJ2 = draweeView.getMeasuredHeight();
                        }
                        if (iLJIIJ > 0 && iLJIIJ2 > 0) {
                            resizeOptions = new ResizeOptions(iLJIIJ, iLJIIJ2);
                        } else {
                            resizeOptions = null;
                        }
                        ImageRequest[] imageRequestArrLJIIZILJ = ImageLoader.LJIIZILJ(iImageModelNl, resizeOptions, null, false);
                        if (imageRequestArrLJIIZILJ != null && imageRequestArrLJIIZILJ.length != 0) {
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIIZILJ);
                            if (draweeView.getHierarchy() == null) {
                                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(draweeView.getContext().getResources());
                                genericDraweeHierarchyBuilder.setActualImageFocusPoint(pointF);
                                genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                                draweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                            } else {
                                GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
                                genericDraweeHierarchy.setActualImageFocusPoint(pointF);
                                draweeView.setHierarchy(genericDraweeHierarchy);
                            }
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1615660s2L(iImageModelNl, null, false));
                            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                            if (iImageModelNl.getImageContent() != null && !TextUtils.isEmpty(iImageModelNl.getImageContent().getAccessibilityText())) {
                                draweeView.setFocusable(true);
                                draweeView.setImportantForAccessibility(1);
                                LiveAccessibilityHelper.LIZ(draweeView, iImageModelNl.getImageContent().getAccessibilityText());
                            } else {
                                draweeView.setImportantForAccessibility(2);
                            }
                        }
                    }
                }
            }
        }
        ProfileCustomSkin.BgUI bgUI2 = profileCustomSkin.bgSkin;
        if (bgUI2 != null && (gradientColor = bgUI2.bgColor) != null && (view = this.LIZ.LIZLLL().getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r65)) != null) {
            if (this.LIZ.LLIIIL()) {
                float f = 8;
                fArr = new float[]{UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), 0.0f, 0.0f, 0.0f, 0.0f};
            } else {
                float f2 = 8;
                fArr = new float[]{UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2)};
            }
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            try {
                if (!TextUtils.isEmpty(gradientColor.from) && !TextUtils.isEmpty(gradientColor.to)) {
                    GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(gradientColor.from), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(gradientColor.to)});
                    gradientDrawable.mutate();
                    gradientDrawable.setCornerRadii(fArr);
                    gradientDrawable.setGradientType(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundDrawable(gradientDrawable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "paivdra1gracol", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("PaintedSkinHelper", "paintViewDrawableGradientColor error: " + e.getMessage());
            }
        }
        IImageModel iImageModelNl2 = c954840aqVLIZIZ.nl(DressType.BorderPng);
        if (iImageModelNl2 != null) {
            if (((InterfaceC954850aqW) this.LIZIZ.getValue()).aa0()) {
                i2 = R.id.r8r;
            } else {
                i2 = R.id.new_profile_top_skin_image_static_2;
            }
            HSImageView hSImageView2 = (HSImageView) LJI(i2);
            if (hSImageView2 != null) {
                int width = iImageModelNl2.getWidth();
                int height = iImageModelNl2.getHeight();
                if (PadConfigUtils.LIZJ()) {
                    iLJJI = UtilityKotlinExtentionsKt.LJIIJ(375);
                } else {
                    iLJJI = C1621630sBy.LJJI();
                }
                LayoutParamExtensionsKt.LJIIJ(hSImageView2, (int) ((iLJJI / width) * height));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView2, this.LIZJ);
                ImageLoader.LJFF(hSImageView2, iImageModelNl2);
            }
        } else {
            IImageModel iImageModelNl3 = c954840aqVLIZIZ.nl(DressType.Border9Png);
            if (iImageModelNl3 != null) {
                if (((InterfaceC954850aqW) this.LIZIZ.getValue()).aa0()) {
                    i = R.id.r8q;
                } else {
                    i = R.id.new_profile_top_skin_image;
                }
                View view3 = this.LIZ.LIZLLL().getView();
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, i)) != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.LIZJ);
                    if (C1621630sBy.LJIJJ() - 3.0f > 0.01f) {
                        float fLJIJJ = (C1621630sBy.LJIJJ() - 3.0f) * 22;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(fLJIJJ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("density= ");
                        sb.append(C1621630sBy.LJIJJ());
                        sb.append(" transY= ");
                        sb.append(fLJIJJ);
                        ALogger.i("NewUserProfile", StringBuilderCache.release(sb));
                    }
                    LiveImageUtils.LIZLLL(iImageModelNl3, C1639130seC.LIZ(C1621630sBy.LJI()), new InterfaceC1614280s07() { // from class: X.0arb
                        @Override // X.InterfaceC1614280s07
                        public final void onFail() {
                        }

                        @Override // X.InterfaceC1614280s07
                        public final void onNewResult(NinePatchDrawable ninePatchDrawable) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(ninePatchDrawable);
                        }
                    });
                    Boolean value = new SettingKey<Boolean>() { // from class: X.0ara
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    if (value.booleanValue() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if ((iImageModelNl3 instanceof IImageModelExt) && (iImageModelExt = (IImageModelExt) iImageModelNl3) != null) {
                            int iFlexImageTopBorderHeight = (int) iImageModelExt.flexImageTopBorderHeight();
                            if (marginLayoutParams != null) {
                                marginLayoutParams.height = C1621630sBy.LIZJ(iFlexImageTopBorderHeight);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                        }
                    }
                }
            }
        }
        ProfileCustomSkin.BgUI bgUI3 = profileCustomSkin.bgSkin;
        if (bgUI3 != null && (extendTopBorder = bgUI3.extendTopBorder) != null) {
            try {
                if (!C955110aqw.LIZ.getValue().LIZLLL()) {
                    return;
                }
                LIZ(extendTopBorder, c954840aqVLIZIZ);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.ui.com3.pro180", "pacusski", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ProfileSkinCustomComponent", "error: " + e2.getMessage());
            }
        }
    }

    public final void LIZ(ProfileCustomSkin.ExtendTopBorder extendTopBorder, final InterfaceC954850aqW interfaceC954850aqW) {
        int i;
        final HSImageView hSImageView;
        int width;
        if (interfaceC954850aqW.aa0()) {
            i = R.id.r8p;
        } else {
            i = R.id.new_profile_top_skin_image_extend;
        }
        View view = this.LIZ.LIZLLL().getView();
        if (view == null || (hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) == null || extendTopBorder.overlayPicType != ProfileCustomSkin.IMAGE_TYPE_WEBP) {
            return;
        }
        DressType dressType = DressType.BorderLoopWebp;
        IImageModel iImageModelNl = interfaceC954850aqW.nl(dressType);
        int height = 0;
        if (iImageModelNl != null) {
            width = iImageModelNl.getWidth();
        } else {
            width = 0;
        }
        IImageModel iImageModelNl2 = interfaceC954850aqW.nl(dressType);
        if (iImageModelNl2 != null) {
            height = iImageModelNl2.getHeight();
        }
        LayoutParamExtensionsKt.LJIIJ(hSImageView, (int) ((interfaceC954850aqW.En(Boolean.TRUE) / width) * height));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView, this.LIZJ);
        if (interfaceC954850aqW.nl(DressType.BorderEnterWebp) != null && !ProfileContextKt.LJI(interfaceC954850aqW)) {
            ALogger.i("NewUserProfile_ProfilePre", "ProfileSkinCustomComponent call enterWaitForOrRunImmediately");
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0arU
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Object> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ALogger.i("NewUserProfile_ProfilePre", "ProfileSkinCustomComponent enterWaitForOrRunImmediately run");
                    ProfileSkinCustomComponent profileSkinCustomComponent = this.LIZ;
                    IImageModel iImageModelNl3 = interfaceC954850aqW.nl(DressType.BorderEnterWebp);
                    profileSkinCustomComponent.getClass();
                    AbstractDraweeController abstractDraweeControllerLJIIIZ = ProfileSkinCustomComponent.LJIIIZ(iImageModelNl3);
                    if (abstractDraweeControllerLJIIIZ != null) {
                        abstractDraweeControllerLJIIIZ.addControllerListener(new C955430arS(it, this.LIZ, interfaceC954850aqW, hSImageView));
                        hSImageView.setController(abstractDraweeControllerLJIIIZ);
                    } else {
                        it.onComplete();
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            ProfileContextKt.LIZIZ(interfaceC954850aqW, observableCreate);
            return;
        }
        AbstractDraweeController abstractDraweeControllerLJIIIZ = LJIIIZ(interfaceC954850aqW.nl(dressType));
        if (abstractDraweeControllerLJIIIZ != null) {
            hSImageView.setController(abstractDraweeControllerLJIIIZ);
        }
    }
}
