package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTaIconUrl;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTabGuideIcon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NPW extends FrameLayout {
    public final AtomicBoolean a;
    public AnimatedDrawable2 b;
    public final Lazy c;
    public DuxBadgeView d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public C0NPX j;
    public Function1<? super String, Unit> k;
    public C0NPS l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f1839m;
    public final Lazy n;

    /* renamed from: getBottomLine, reason: collision with other method in class */
    public final View m13getBottomLine() {
        return getBottomLine();
    }

    private final ImageView getBottomLine() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final C0NPZ getControllerListener() {
        return (C0NPZ) this.n.getValue();
    }

    private final SimpleDraweeView getTabAvatarIcon() {
        return (SimpleDraweeView) this.g.getValue();
    }

    private final View getTitleViewContainer() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final SmartImageView getImageView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final SmartImageView getLottieView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final DuxTextView getTextView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final void setText(String str) {
        getTextView().setText(str);
        if (!this.a.get() && getImageView().getVisibility() != 0) {
            getTextView().setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.tab14.MallCategoryTabItemView", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_tablayout_MallCategoryTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBadgeVisible(boolean z) {
        if (this.d == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxBadgeView duxBadgeView = new DuxBadgeView(context, null, 30);
            duxBadgeView.setMode(1);
            duxBadgeView.setBadgeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxBadgeView.getContext(), R.color.__res_0x7f060885));
            this.d = duxBadgeView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C047S.LIZ(7));
            layoutParams.gravity = 8388661;
            layoutParams.bottomMargin = C047S.LIZ(2);
            addView(this.d, layoutParams);
        }
        if (z) {
            FrameLayout frameLayout = this.f1839m;
            if (frameLayout != null) {
                frameLayout.setPadding(0, 0, C047S.LIZ(6), 0);
            }
            DuxBadgeView duxBadgeView2 = this.d;
            if (duxBadgeView2 != null) {
                duxBadgeView2.setVisibility(0);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.f1839m;
        if (frameLayout2 != null) {
            frameLayout2.setPadding(0, 0, 0, 0);
        }
        DuxBadgeView duxBadgeView3 = this.d;
        if (duxBadgeView3 == null) {
            return;
        }
        duxBadgeView3.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NPW(Context context) {
        int i;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new AtomicBoolean(false);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 881));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 878));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 879));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 880));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 876));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI()) {
            i = R.layout.__res_0x7f0d0782;
        } else {
            i = R.layout.__res_0x7f0d0735;
        }
        this.f1839m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(context).inflate(i, this), R.id.i74);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 877));
    }

    private final void setImageUrl(C0NPY c0npy) {
        long jLongValue;
        long jLongValue2;
        String str = c0npy.LIZJ;
        if (str != null && str.length() != 0 && !this.a.get()) {
            if (c0npy.LJ > 1.0f) {
                SmartImageView imageView = getImageView();
                ViewGroup.LayoutParams layoutParams = getImageView().getLayoutParams();
                layoutParams.height = (int) (layoutParams.height * c0npy.LJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
            String str2 = c0npy.LIZJ;
            IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
            if (iECImageXService != null) {
                getImageView().setVisibility(0);
                SmartImageView imageView2 = getImageView();
                Long l = c0npy.LIZ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                float f = jLongValue;
                Long l2 = c0npy.LIZIZ;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 1;
                }
                imageView2.setAspectRatio(f / jLongValue2);
                iECImageXService.bindByImageX(getImageView(), getControllerListener(), str2, "ec_na_mall", "ec_na_mall_top_category_tab", new HashMap<>(), ECImageCustomDiskCacheHelper.LIZ("ec_na_mall", "ec_na_mall_top_category_tab", str2));
            }
        }
    }

    private final void setTabAvatar(C0NPX c0npx) {
        String str;
        GenericDraweeHierarchy genericDraweeHierarchyBuild;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C593050N7s c593050N7s;
        C593060N7t c593060N7t;
        ArrayDeque<String> arrayDeque;
        C593050N7s c593050N7s2;
        C593060N7t c593060N7t2;
        ArrayDeque<String> arrayDeque2;
        MallCategoryTaIconUrl iconUrl;
        List<String> urlList;
        String str2 = c0npx.LIZJ;
        MallCategoryTabGuideIcon mallCategoryTabGuideIcon = c0npx.LJIJ;
        Resources resources = null;
        if (mallCategoryTabGuideIcon != null && (iconUrl = mallCategoryTabGuideIcon.getIconUrl()) != null && (urlList = iconUrl.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str = null;
        }
        Set<String> set = c0npx.LJIJI;
        if (set != null && !CollectionsKt___CollectionsKt.contains(set, str2) && str != null && str.length() != 0) {
            Integer feedType = c0npx.LJIJ.getFeedType();
            String feedId = c0npx.LJIJ.getFeedId();
            if (!c0npx.LIZ && feedId != null && feedId.length() != 0 && feedType != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(feedType);
                sb.append('_');
                sb.append(feedId);
                String strRelease = StringBuilderCache.release(sb);
                if (feedType.intValue() == 15) {
                    Map<String, C593050N7s> map = c0npx.LJIJJ;
                    if (map != null && (c593050N7s2 = map.get(str2)) != null && (c593060N7t2 = c593050N7s2.LJFF) != null && (arrayDeque2 = c593060N7t2.LIZIZ) != null) {
                        C597550NPa.LIZ(arrayDeque2, strRelease);
                    }
                } else {
                    Map<String, C593050N7s> map2 = c0npx.LJIJJ;
                    if (map2 != null && (c593050N7s = map2.get(str2)) != null && (c593060N7t = c593050N7s.LJFF) != null && (arrayDeque = c593060N7t.LIZ) != null) {
                        C597550NPa.LIZ(arrayDeque, strRelease);
                    }
                }
            }
            SimpleDraweeView tabAvatarIcon = getTabAvatarIcon();
            if (tabAvatarIcon != null) {
                tabAvatarIcon.setVisibility(0);
            }
            SimpleDraweeView tabAvatarIcon2 = getTabAvatarIcon();
            if (tabAvatarIcon2 == null || (genericDraweeHierarchyBuild = tabAvatarIcon2.getHierarchy()) == null) {
                SimpleDraweeView tabAvatarIcon3 = getTabAvatarIcon();
                if (tabAvatarIcon3 != null) {
                    resources = tabAvatarIcon3.getResources();
                }
                genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(resources).build();
            }
            RoundingParams roundingParams = genericDraweeHierarchyBuild.getRoundingParams();
            if (roundingParams == null) {
                roundingParams = new RoundingParams();
            }
            roundingParams.setRoundAsCircle(true);
            if (c0npx.LIZIZ) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060825);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060823);
            }
            roundingParams.setBorder(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, C047S.LIZ(Float.valueOf(0.5f)));
            genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
            SimpleDraweeView tabAvatarIcon4 = getTabAvatarIcon();
            if (tabAvatarIcon4 != null) {
                tabAvatarIcon4.setHierarchy(genericDraweeHierarchyBuild);
            }
            SimpleDraweeView tabAvatarIcon5 = getTabAvatarIcon();
            if (tabAvatarIcon5 != null) {
                tabAvatarIcon5.setImageURI(str);
            }
            C0NPS c0nps = this.l;
            if (c0nps != null) {
                c0nps.LIZ(1, str2, c0npx.LIZ);
                return;
            }
            return;
        }
        SimpleDraweeView tabAvatarIcon6 = getTabAvatarIcon();
        if (tabAvatarIcon6 == null) {
            return;
        }
        tabAvatarIcon6.setVisibility(8);
    }

    public static final void LIZJ(C0NPW c0npw, C0NPX c0npx) {
        String str;
        c0npw.a.set(false);
        c0npw.getLottieView().setVisibility(8);
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        C0NPY c0npy = c0npx.LJIIIIZZ;
        if (c0npy != null) {
            str = c0npy.LIZJ;
        } else {
            str = null;
        }
        if (loaderUtils.isNotNullOrEmpty(str)) {
            C0NPY c0npy2 = c0npx.LJIIIIZZ;
            if (c0npy2 != null) {
                c0npw.setImageUrl(c0npy2);
                return;
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        c0npw.setText(c0npx.LJII);
    }

    public final void LIZIZ(C0NPM c0npm, Function1 onShowAnimationCallback) {
        String str;
        String str2;
        String str3;
        C0NPX c0npx;
        C0NPY c0npy;
        C0NPX c0npx2;
        C0NPY c0npy2;
        long jLongValue;
        Long l;
        Long l2;
        C0NPY c0npy3;
        Long l3;
        C0NPY c0npy4;
        Long l4;
        Intrinsics.checkNotNullParameter(onShowAnimationCallback, "onShowAnimationCallback");
        C0NPX c0npx3 = this.j;
        if (c0npx3 != null && (str = c0npx3.LJIILL) != null && str.length() != 0) {
            C0NPX c0npx4 = this.j;
            if (c0npx4 != null) {
                str2 = c0npx4.LJIILL;
                str3 = c0npx4.LJIILL;
            } else {
                str2 = null;
                str3 = null;
            }
            if ((Intrinsics.areEqual(str2, str3) && this.a.get()) || (c0npx = this.j) == null || c0npx.LJIIIIZZ == null || c0npx == null || (c0npy = c0npx.LJIIIIZZ) == null || c0npy.LIZ == null) {
                return;
            }
            long jLongValue2 = 0;
            if ((c0npx != null && (c0npy4 = c0npx.LJIIIIZZ) != null && (l4 = c0npy4.LIZ) != null && l4.longValue() == 0) || (c0npx2 = this.j) == null || (c0npy2 = c0npx2.LJIIIIZZ) == null || c0npy2.LIZIZ == null) {
                return;
            }
            if (c0npx2 != null && (c0npy3 = c0npx2.LJIIIIZZ) != null && (l3 = c0npy3.LIZIZ) != null && l3.longValue() == 0) {
                return;
            }
            C0NPX c0npx5 = this.j;
            if (c0npx5 != null) {
                String str4 = c0npx5.LJIILL;
                if (str4 != null) {
                    getLottieView().setVisibility(0);
                    SmartImageView lottieView = getLottieView();
                    C0NPY c0npy5 = c0npx5.LJIIIIZZ;
                    if (c0npy5 != null && (l2 = c0npy5.LIZ) != null) {
                        jLongValue2 = l2.longValue();
                    }
                    float f = jLongValue2;
                    C0NPY c0npy6 = c0npx5.LJIIIIZZ;
                    if (c0npy6 != null && (l = c0npy6.LIZIZ) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 1;
                    }
                    lottieView.setAspectRatio(f / jLongValue);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str4);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C597560NPb(c0npx5, this, c0npm, onShowAnimationCallback));
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    getLottieView().setAnimation(null);
                    getLottieView().setController(abstractDraweeControllerBuild);
                    return;
                }
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    public final void LIZ(C0NPX tabItemModel, Function0<Boolean> enableBottomLineShow, Function1<? super String, Unit> onShowImageCallback, C0NPS c0nps) {
        Intrinsics.checkNotNullParameter(tabItemModel, "tabItemModel");
        Intrinsics.checkNotNullParameter(enableBottomLineShow, "enableBottomLineShow");
        Intrinsics.checkNotNullParameter(onShowImageCallback, "onShowImageCallback");
        this.j = tabItemModel;
        this.l = c0nps;
        String str = tabItemModel.LIZJ;
        ViewExtensionFunctionsKt.setMargin(getTitleViewContainer(), 0, 0, 0, tabItemModel.LJIIIZ);
        if (tabItemModel.LJIIZILJ) {
            setBadgeVisible(false);
            SimpleDraweeView tabAvatarIcon = getTabAvatarIcon();
            if (tabAvatarIcon != null) {
                tabAvatarIcon.setVisibility(8);
            }
            getTextView().setTextSize(1, tabItemModel.LJI);
            getTextView().setTextColor(tabItemModel.LJ);
            getTextView().setTypeface(Typeface.create("PingFangSC-Medium", 1));
            VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(getResources(), tabItemModel.LJIIJ, null);
            int i = tabItemModel.LJIIJJI;
            if (vectorDrawableCompatCreate != null) {
                vectorDrawableCompatCreate.setTint(i);
            }
            getBottomLine().setImageDrawable(vectorDrawableCompatCreate);
            if (enableBottomLineShow.invoke().booleanValue()) {
                getBottomLine().setVisibility(0);
            } else {
                getBottomLine().setVisibility(4);
            }
            ViewGroup.LayoutParams layoutParams = getImageView().getLayoutParams();
            layoutParams.height = tabItemModel.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getImageView(), layoutParams);
            ViewGroup.LayoutParams layoutParams2 = getLottieView().getLayoutParams();
            layoutParams2.height = tabItemModel.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLottieView(), layoutParams2);
            setText(tabItemModel.LJII);
            C0NPY c0npy = tabItemModel.LJIIIIZZ;
            if (c0npy != null) {
                if (c0npy.LIZLLL != null || c0npy.LIZJ != null) {
                    this.k = onShowImageCallback;
                    if (c0npy != null) {
                        setImageUrl(c0npy);
                        return;
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                return;
            }
            return;
        }
        Map<String, Boolean> map = tabItemModel.LJIJJLI;
        if (map != null && Intrinsics.areEqual(map.get(str), Boolean.TRUE)) {
            setBadgeVisible(true);
            if (c0nps != null) {
                c0nps.LIZ(2, str, tabItemModel.LIZ);
            }
        } else {
            setBadgeVisible(false);
        }
        setTabAvatar(tabItemModel);
        getTextView().setTextSize(1, tabItemModel.LJFF);
        getTextView().setTextColor(tabItemModel.LIZLLL);
        getTextView().setTypeface(Typeface.create("PingFangSC-Medium", 0));
        getBottomLine().setVisibility(4);
        ViewGroup.LayoutParams layoutParams3 = getImageView().getLayoutParams();
        layoutParams3.height = tabItemModel.LJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getImageView(), layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = getLottieView().getLayoutParams();
        layoutParams4.height = tabItemModel.LJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLottieView(), layoutParams4);
        setText(tabItemModel.LJII);
        C0NPY c0npy2 = tabItemModel.LJIIIIZZ;
        if (c0npy2 == null || c0npy2.LIZJ == null) {
            return;
        }
        this.k = onShowImageCallback;
        if (c0npy2 != null) {
            setImageUrl(c0npy2);
        } else {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }
}
