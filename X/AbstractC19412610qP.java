package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbility;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbilityControlWhiteList;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import defpackage.v2;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10qP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19412610qP extends FrameLayout implements IProfileCardEntryView {
    public IProfileCardEntryView.CardAppearance a;
    public String b;
    public int c;
    public UrlModel d;
    public boolean e;
    public final Lazy f;

    public boolean LIZIZ(String str) {
        return false;
    }

    public boolean LIZLLL(String str, boolean z, long j, Runnable runnable) {
        return false;
    }

    public void LJIJ(View view) {
    }

    public void LJIJI(UrlModel urlModel, String str, int i, Runnable runnable) {
    }

    public void LJIJJ() {
    }

    public abstract void LJIJJLI(UrlModel urlModel);

    public abstract void LJIL(CharSequence charSequence);

    public abstract void LJJ(CharSequence charSequence);

    public abstract SmartImageView getIconView();

    public View getPointView() {
        return null;
    }

    public abstract /* synthetic */ boolean getPointVisible();

    public DmtTextView getSubTitle() {
        return null;
    }

    public View getTitleView() {
        return null;
    }

    public final String getCardId() {
        return this.b;
    }

    public final int getCardType() {
        return this.c;
    }

    public final IProfileCardEntryView.CardAppearance getMAppearance() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public IProfileCardEntryView.CardAppearance getShowingAreaAndStyle() {
        return this.a;
    }

    public final IProfileCardEntryView getCardEntryViewImplA() {
        return getCardEntryViewImpl();
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public IProfileCardEntryView.CardAppearance.CurrentPage getCurrentPage() {
        return this.a.LIZLLL;
    }

    private final IProfileCardEntryView getCardEntryViewImpl() {
        return (IProfileCardEntryView) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public CharSequence getSubTitleText() {
        DmtTextView subTitle = getSubTitle();
        if (subTitle != null) {
            return subTitle.getText();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIIIZZ() {
        CardEntryAbility cardEntryAbility = CardEntryAbility.SHAKE_ICON;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
        } else {
            LJIJJ();
        }
    }

    public final void setCardId(String str) {
        this.b = str;
    }

    public final void setCardType(int i) {
        this.c = i;
    }

    public final void setMAppearance(IProfileCardEntryView.CardAppearance cardAppearance) {
        Intrinsics.checkNotNullParameter(cardAppearance, "<set-?>");
        this.a = cardAppearance;
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJ(UrlModel urlModel) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.BIND_IMAGE;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
        } else {
            FrescoHelper.LIZJ(getIconView(), urlModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJI(UrlModel urlModel) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.ICON_URL;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
        } else {
            LJIJJLI(urlModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJII(int i) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.SET_TEXT_COLOR;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
            return;
        }
        DmtTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setTextColor(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void setCustomSubTitleView(View view) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.CUSTOM_SUBTITLE;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
        } else {
            LJIJ(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public void setImageDrawable(Drawable drawable) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.SET_IMAGE_DRAWABLE;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
            return;
        }
        SmartImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setImageDrawable(drawable);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public void setImageResource(int i) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.SET_IMAGE_RESOURCE;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
            return;
        }
        SmartImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setImageResource(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public void setSubTitleOnClickListener(View.OnClickListener onClickListener) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.SET_SUBTITLE_CLICK;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
            return;
        }
        DmtTextView subTitle = getSubTitle();
        if (subTitle != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(subTitle, onClickListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILJJIL(CharSequence charSequence) {
        DmtTextView dmtTextView;
        CardEntryAbility cardEntryAbility = CardEntryAbility.TITLE;
        int i = this.c;
        View titleView = getTitleView();
        CharSequence text = null;
        if ((titleView instanceof DmtTextView) && (dmtTextView = (DmtTextView) titleView) != null) {
            text = dmtTextView.getText();
        }
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, i, String.valueOf(text), String.valueOf(charSequence))) {
            LJJI(cardEntryAbility);
        } else {
            LJJ(charSequence);
        }
    }

    public final void LJJI(CardEntryAbility cardEntryAbility) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardID = ");
        sb.append(this.c);
        sb.append(" 能力");
        sb.append(cardEntryAbility);
        sb.append("被管控了");
        PandaLog.LIZLLL("CardEntry", StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.BaseCardEntryView", "com_ss_android_ugc_aweme_profile_cardentry_BaseCardEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(X.C19408410pj r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView$CardAppearance r0 = r2.a
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView$CardAppearance$CardShowingPage r1 = r0.LIZ
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView$CardAppearance$CardShowingPage r0 = com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView.CardAppearance.CardShowingPage.SERVICE_PAGE
            if (r1 == r0) goto L34
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView$CardAppearance$CardShowingPage r0 = com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView.CardAppearance.CardShowingPage.CARD_ENTRY_PAGE
            if (r1 == r0) goto L34
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.iconDark
        L19:
            r2.LJIJJLI(r0)
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            java.lang.String r0 = r0.title
            r2.LJJ(r0)
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            java.lang.String r0 = r0.subtitle
            r2.LJIL(r0)
        L2a:
            r0 = 0
            r2.LJIILLIIL(r0)
            return
        L2f:
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.iconLight
            goto L19
        L34:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            r1 = 0
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct r0 = r0.editPageInfo
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.iconUrlDark
        L43:
            r2.LJIJJLI(r0)
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct r0 = r0.editPageInfo
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.title
        L4e:
            r2.LJJ(r0)
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct r0 = r0.editPageInfo
            if (r0 == 0) goto L59
            java.lang.String r1 = r0.subtitle
        L59:
            r2.LJIL(r1)
            goto L2a
        L5d:
            r0 = r1
            goto L4e
        L5f:
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r3.LIZLLL
            com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct r0 = r0.editPageInfo
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.iconUrlLight
            goto L43
        L68:
            r0 = r1
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC19412610qP.LIZJ(X.10pj):void");
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIIZ(CharSequence charSequence) {
        int i;
        boolean z;
        if (charSequence != null) {
            String string = charSequence.toString();
            int length = string.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            if (string.subSequence(i2, length + 1).toString().length() != 0) {
                LJIL(charSequence);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILL(int i, int i2) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.SET_ICON_BORDER;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(i, i2);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SmartImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setPadding(i, i, i, i);
            iconView.setBackground(gradientDrawable);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILIIL(UrlModel urlModel, BaseControllerListener baseControllerListener) {
        DraweeController draweeController;
        Animatable animatable;
        CardEntryAbility cardEntryAbility = CardEntryAbility.BIND_ALPHA_GIF_IMAGE;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
            return;
        }
        SmartImageView iconView = getIconView();
        if (iconView != null && urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList);
            if (!urlList.isEmpty()) {
                if (iconView.getTag() != null) {
                    iconView.setController((DraweeController) iconView.getTag());
                    Object tag = iconView.getTag();
                    if ((tag instanceof DraweeController) && (draweeController = (DraweeController) tag) != null && (animatable = draweeController.getAnimatable()) != null) {
                        animatable.start();
                        return;
                    }
                    return;
                }
                if (iconView.getContext() != null) {
                    iconView.getContext().getApplicationContext();
                }
                ImageRequest[] imageRequestArrLJIILJJIL = FrescoHelper.LJIILJJIL(urlModel, null, null, null, Bitmap.Config.ARGB_8888);
                if (imageRequestArrLJIILJJIL == null || imageRequestArrLJIILJJIL.length == 0) {
                    return;
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(iconView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                imageRequestArrLJIILJJIL[0].getSourceUri();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883810z0q(baseControllerListener));
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                iconView.setController(abstractDraweeControllerBuild);
                GenericDraweeHierarchy hierarchy = iconView.getHierarchy();
                hierarchy.setFadeDuration(0);
                hierarchy.setPlaceholderImage(new ColorDrawable(0));
                iconView.setTag(abstractDraweeControllerBuild);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIJ(UrlModel urlModel, String str, int i, Runnable runnable) {
        CardEntryAbility cardEntryAbility = CardEntryAbility.DYNAMIC_ICON;
        if (CardEntryAbilityControlWhiteList.LIZ(cardEntryAbility, this.c, null, null)) {
            LJJI(cardEntryAbility);
        } else {
            LJIJI(urlModel, str, i, runnable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19412610qP(int i, Context context, IProfileCardEntryView.CardAppearance mAppearance, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAppearance, "mAppearance");
        this.a = mAppearance;
        this.b = str;
        this.c = i;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 526));
    }

    public final void LJIIZILJ(SmartImageView smartImageView, int i, int i2, UrlModel urlModel, int i3) {
        List<String> urlList;
        if (this.e && Intrinsics.areEqual(urlModel, this.d)) {
            return;
        }
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            List<String> urlList2 = urlModel.getUrlList();
            if (urlList2 != null) {
                if (!(urlList2 instanceof Collection) || !urlList2.isEmpty()) {
                    for (String str : urlList2) {
                        if (str == null || str.length() == 0) {
                        }
                    }
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i3);
                lightenImageRequestBuilderLoad.LJIILIIL = i;
                lightenImageRequestBuilderLoad.LJIILJJIL = i2;
                lightenImageRequestBuilderLoad.LJIJI = i3;
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad2.LJIILIIL = i;
            lightenImageRequestBuilderLoad2.LJIILJJIL = i2;
            lightenImageRequestBuilderLoad2.LJIJI = i3;
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
            break;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(i3);
        lightenImageRequestBuilderLoad3.LJIILIIL = i;
        lightenImageRequestBuilderLoad3.LJIILJJIL = i2;
        lightenImageRequestBuilderLoad3.LJIJI = i3;
        lightenImageRequestBuilderLoad3.into(smartImageView);
        lightenImageRequestBuilderLoad3.display();
        this.d = urlModel;
        this.e = true;
    }
}
