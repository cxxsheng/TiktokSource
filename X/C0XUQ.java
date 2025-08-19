package X;

import Y.AUListenerS1S0102000_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.caption.ExpansionDirection;
import com.ss.android.ugc.aweme.homepage.caption.popview.HomePageCaptionTrigger;
import com.ss.android.ugc.aweme.homepage.caption.view.SmartCircleWithBorderImageView;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.caption.CaptionInfo;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.sidebar.caption.experiment.SideBarCaptionMaxLengthExp;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0XUQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUQ extends SimpleCustomPopViewTask {
    public C824290WFc a;
    public C0XUR b;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        super.dismiss();
        C824290WFc c824290WFc = this.a;
        if (c824290WFc != null) {
            c824290WFc.LIZJ();
        }
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        C0XUR c0xur;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_FAILED && fromState != toState && (c0xur = this.b) != null) {
            c0xur.LIZLLL(CaptionShowFailedReason.UNKNOWN, null);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.08Kt, X.08iv, java.lang.Object] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        UrlModel icon;
        C0WG7 c0wg7;
        View viewUS;
        View viewUS2;
        int width;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        View bubbleAnchorView;
        View bubbleAnchorView2;
        int iIntValue;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        HomePageCaptionTrigger homePageCaptionTrigger = HomePageCaptionTrigger.LIZ;
        homePageCaptionTrigger.getClass();
        C0XUS c0xus = (C0XUS) PopViewManager.LIZLLL(C0LNW.LIZ(homePageCaptionTrigger));
        if (c0xus == null) {
            wrapper.LIZJ();
            C790970Utg.LIZIZ.LIZ("HomePageCaption", "inject data is null!");
            return;
        }
        if (c0xus.LIZ.LIZ) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                wrapper.LIZJ();
                C0XUX c0xux = c0xus.LIZIZ;
                if (c0xux != null) {
                    c0xux.LIZLLL(CaptionShowFailedReason.NOT_IN_MAIN_FRAGMENT, null);
                    return;
                }
                return;
            }
        }
        final C0XUR c0xur = new C0XUR(wrapper, c0xus.LIZIZ, this);
        this.b = c0xur;
        C0WD3 c0wd3 = new C0WD3() { // from class: X.0XUU
            @Override // X.C0WD3
            public final void onClickClose() {
                c0xur.onClickClose();
            }

            @Override // X.C0WD3
            public final void LIZJ(String str) {
                c0xur.LIZJ(str);
            }

            @Override // X.C0WD3
            public final void LIZIZ(CaptionDismissReason reason, String str) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                c0xur.LIZIZ(reason, str);
            }
        };
        C0XUW config = c0xus.LIZ;
        final Context context2 = context.LIZ;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof C0XUT) {
            C0XUT config2 = (C0XUT) config;
            Intrinsics.checkNotNullParameter(config2, "config");
            C2237608ix c2237608ix = new C2237608ix(context2);
            c2237608ix.getBackGroundView().setBackgroundColor(config2.LJI);
            c2237608ix.setTextColor(config2.LJII);
            c2237608ix.setCloseColor(config2.LJIIIIZZ);
            c2237608ix.getIconFromView().setBackgroundResource(config2.LJIIIZ);
            Integer num = config2.LJIIJ;
            if (num != null) {
                c2237608ix.setToIcon(num.intValue());
            }
            String str = config2.LJIIJJI;
            if (str != null && str.length() > 0) {
                Integer num2 = config2.LJIIJ;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = config2.LJIIIZ;
                }
                c2237608ix.b = true;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.with(c2237608ix.getContext());
                lightenImageRequestBuilderLoad.into(c2237608ix.getAvatarView());
                lightenImageRequestBuilderLoad.placeholder(iIntValue);
                lightenImageRequestBuilderLoad.LJIJI = iIntValue;
                lightenImageRequestBuilderLoad.display();
            }
            c2237608ix.setText(config2.LJIIL);
            c2237608ix.getIconFromView().setVisibility(8);
            int startWidth = c2237608ix.getStartWidth();
            int captionEndWidth = c2237608ix.getCaptionEndWidth();
            ArrayList arrayList = new ArrayList();
            View backGroundView = c2237608ix.getBackGroundView();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0102000_1(captionEndWidth, startWidth, backGroundView, 25));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(backGroundView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(400L);
            arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{objectAnimatorOfFloat, valueAnimatorOfFloat}));
            View iconLayoutView = c2237608ix.getIconLayoutView();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(iconLayoutView, "scaleX", 1.0f, 0.75f);
            objectAnimatorOfFloat2.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(iconLayoutView, "scaleY", 1.0f, 0.75f);
            objectAnimatorOfFloat3.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(iconLayoutView, "translationX", 0.0f, DuxUnitExtensionKt.dp2px(4.0f));
            objectAnimatorOfFloat4.setDuration(400L);
            arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4}));
            DuxTextView textView = c2237608ix.getTextView();
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat5.setStartDelay(200L);
            objectAnimatorOfFloat5.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView, "translationX", -DuxUnitExtensionKt.dp2px(4.0f), 0.0f);
            objectAnimatorOfFloat6.setDuration(400L);
            arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat5, objectAnimatorOfFloat6}));
            if (c2237608ix.a) {
                View iconFromView = c2237608ix.getIconFromView();
                View iconToView = c2237608ix.getIconToView();
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(iconFromView, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat7.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(iconToView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat8.setDuration(400L);
                arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat7, objectAnimatorOfFloat8}));
            }
            if (c2237608ix.b) {
                SmartCircleWithBorderImageView avatarView = c2237608ix.getAvatarView();
                View iconLayoutView2 = c2237608ix.getIconLayoutView();
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(avatarView, "scaleX", 0.0f, 1.0f);
                objectAnimatorOfFloat9.setStartDelay(1000L);
                objectAnimatorOfFloat9.setDuration(580L);
                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(avatarView, "scaleY", 0.0f, 1.0f);
                objectAnimatorOfFloat10.setStartDelay(1000L);
                objectAnimatorOfFloat10.setDuration(580L);
                ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(avatarView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat11.setStartDelay(1000L);
                objectAnimatorOfFloat11.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(iconLayoutView2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat12.setStartDelay(1000L);
                objectAnimatorOfFloat12.setDuration(200L);
                arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat11, objectAnimatorOfFloat12}));
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C0XF5 homeSideBarEntranceAbility = ezHomePage.getHomeSideBarEntranceAbility();
            if (homeSideBarEntranceAbility != null && (bubbleAnchorView2 = homeSideBarEntranceAbility.getBubbleAnchorView()) != null) {
                InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(C1021840caZ.LIZIZ(), "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat13.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(bubbleAnchorView2, "scaleX", 1.0f, 0.75f);
                objectAnimatorOfFloat14.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(bubbleAnchorView2, "scaleY", 1.0f, 0.75f);
                objectAnimatorOfFloat15.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat16 = ObjectAnimator.ofFloat(bubbleAnchorView2, "translationX", 0.0f, DuxUnitExtensionKt.dp2px(4.0f));
                objectAnimatorOfFloat16.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(bubbleAnchorView2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat17.setDuration(400L);
                arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat13, objectAnimatorOfFloat14, objectAnimatorOfFloat15, objectAnimatorOfFloat16, objectAnimatorOfFloat17}));
            }
            int startWidth2 = c2237608ix.getStartWidth();
            int captionEndWidth2 = c2237608ix.getCaptionEndWidth();
            ArrayList arrayList2 = new ArrayList();
            View backGroundView2 = c2237608ix.getBackGroundView();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(captionEndWidth2, startWidth2, backGroundView2, 26));
            ObjectAnimator objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(backGroundView2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat18.setDuration(300L);
            arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{objectAnimatorOfFloat18, valueAnimatorOfFloat2}));
            View iconLayoutView3 = c2237608ix.getIconLayoutView();
            ObjectAnimator objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(iconLayoutView3, "scaleX", 0.75f, 1.0f);
            objectAnimatorOfFloat19.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(iconLayoutView3, "scaleY", 0.75f, 1.0f);
            objectAnimatorOfFloat20.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat21 = ObjectAnimator.ofFloat(iconLayoutView3, "translationX", DuxUnitExtensionKt.dp2px(4.0f), 0.0f);
            objectAnimatorOfFloat21.setDuration(300L);
            arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat19, objectAnimatorOfFloat20, objectAnimatorOfFloat21}));
            DuxTextView textView2 = c2237608ix.getTextView();
            ObjectAnimator objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat22.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat23 = ObjectAnimator.ofFloat(textView2, "translationX", 0.0f, -DuxUnitExtensionKt.dp2px(4.0f));
            objectAnimatorOfFloat23.setDuration(300L);
            arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat22, objectAnimatorOfFloat23}));
            if (c2237608ix.a) {
                View iconFromView2 = c2237608ix.getIconFromView();
                View iconToView2 = c2237608ix.getIconToView();
                ObjectAnimator objectAnimatorOfFloat24 = ObjectAnimator.ofFloat(iconFromView2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat24.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat25 = ObjectAnimator.ofFloat(iconToView2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat25.setDuration(300L);
                arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat24, objectAnimatorOfFloat25}));
            }
            if (c2237608ix.b) {
                SmartCircleWithBorderImageView avatarView2 = c2237608ix.getAvatarView();
                View iconLayoutView4 = c2237608ix.getIconLayoutView();
                ObjectAnimator objectAnimatorOfFloat26 = ObjectAnimator.ofFloat(avatarView2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat26.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat27 = ObjectAnimator.ofFloat(iconLayoutView4, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat27.setDuration(300L);
                arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat26, objectAnimatorOfFloat27}));
            }
            C0XF5 homeSideBarEntranceAbility2 = ezHomePage.getHomeSideBarEntranceAbility();
            if (homeSideBarEntranceAbility2 != null && (bubbleAnchorView = homeSideBarEntranceAbility2.getBubbleAnchorView()) != null) {
                InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
                ObjectAnimator objectAnimatorOfFloat28 = ObjectAnimator.ofFloat(C1021840caZ.LIZIZ(), "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat28.setStartDelay(300L);
                objectAnimatorOfFloat28.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat29 = ObjectAnimator.ofFloat(bubbleAnchorView, "scaleX", 0.75f, 1.0f);
                objectAnimatorOfFloat29.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat30 = ObjectAnimator.ofFloat(bubbleAnchorView, "scaleY", 0.75f, 1.0f);
                objectAnimatorOfFloat30.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat31 = ObjectAnimator.ofFloat(bubbleAnchorView, "translationX", DuxUnitExtensionKt.dp2px(4.0f), 0.0f);
                objectAnimatorOfFloat31.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat32 = ObjectAnimator.ofFloat(bubbleAnchorView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat32.setDuration(300L);
                arrayList2.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat28, objectAnimatorOfFloat29, objectAnimatorOfFloat30, objectAnimatorOfFloat31, objectAnimatorOfFloat32}));
            }
            c0wg7 = new C0WG7(c2237608ix, arrayList, arrayList2);
        } else if (config instanceof C0XUV) {
            C0XUV config3 = (C0XUV) config;
            Intrinsics.checkNotNullParameter(config3, "config");
            ?? r3 = new AbstractC2142408Kt(context2) { // from class: X.08iv
                public ImageView a;
                public TextView b;
                public ImageView c;
                public SmartImageView d;
                public View e;
                public CaptionInfo f;
                public float g;
                public int h;
                public float i;
                public boolean j;
                public int k;
                public final int l;

                /* renamed from: m, reason: collision with root package name */
                public final HashMap<View, String> f1295m;

                @Override // X.AbstractC2142408Kt
                public final boolean LIZ() {
                    return false;
                }

                public final CaptionInfo getCaptionInfo() {
                    return this.f;
                }

                @Override // X.AbstractC2142408Kt
                public Map<View, String> getClickableViewMap() {
                    return this.f1295m;
                }

                @Override // X.AbstractC2142408Kt
                public View getCloseView() {
                    return this.c;
                }

                public final ImageView getSearchBtnIV() {
                    return this.a;
                }

                public final ImageView getSearchCloseIV() {
                    return this.c;
                }

                public final View getSearchDivider() {
                    return this.e;
                }

                public final SmartImageView getSearchIconIV() {
                    return this.d;
                }

                public final TextView getSearchTV() {
                    return this.b;
                }

                public final TextView getTextView() {
                    return this.b;
                }

                private final long getCurrentTime() {
                    return System.currentTimeMillis() / 1000;
                }

                @Override // X.AbstractC2142408Kt
                public int getCaptionHeight() {
                    return DuxUnitExtensionKt.dp2px(44);
                }

                private final long getCaptionEndTime() {
                    String extra;
                    CaptionInfo captionInfo = this.f;
                    if (captionInfo == null || (extra = captionInfo.getExtra()) == null) {
                        return -1L;
                    }
                    return new JSONObject(extra).optLong("end_time", -1L);
                }

                @Override // X.AbstractC2142408Kt
                public int getCaptionEndWidth() {
                    TextView textView3;
                    LIZIZ();
                    if (this.h <= 0) {
                        if (this.i <= 0.0f && (textView3 = this.b) != null) {
                            this.i = textView3.getPaint().measureText(textView3.getText().toString());
                        }
                        this.h = (int) (getOtherWidth() + this.i);
                    }
                    return this.h;
                }

                private final int getOtherWidth() {
                    int i;
                    int i2;
                    int i3;
                    SmartImageView smartImageView;
                    ViewGroup.LayoutParams layoutParams3;
                    ViewGroup.LayoutParams layoutParams4;
                    ViewGroup.LayoutParams layoutParams5;
                    ViewGroup.LayoutParams layoutParams6;
                    LIZIZ();
                    if (this.k <= 0) {
                        ImageView imageView = this.c;
                        int i4 = 0;
                        if (imageView != null && (layoutParams6 = imageView.getLayoutParams()) != null) {
                            i = layoutParams6.width;
                        } else {
                            i = 0;
                        }
                        ImageView imageView2 = this.a;
                        if (imageView2 != null && (layoutParams5 = imageView2.getLayoutParams()) != null) {
                            i2 = layoutParams5.width;
                        } else {
                            i2 = 0;
                        }
                        View view = this.e;
                        if (view != null && (layoutParams4 = view.getLayoutParams()) != null) {
                            i3 = layoutParams4.width;
                        } else {
                            i3 = 0;
                        }
                        SmartImageView smartImageView2 = this.d;
                        if (smartImageView2 != null && smartImageView2.getVisibility() == 0 && (smartImageView = this.d) != null && (layoutParams3 = smartImageView.getLayoutParams()) != null) {
                            i4 = layoutParams3.width;
                        }
                        this.k = (int) (FunctoolsKt.LIZJ(42) + i + i2 + i3 + i4);
                    }
                    return this.k;
                }

                public final void LIZIZ() {
                    ViewGroup.LayoutParams layoutParams3;
                    if (!this.j) {
                        C1FJ4 c1fj4 = C1FJ4.LIZ;
                        if (C1FJ4.LIZ()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -2));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i0e).getLayoutParams().height = -2;
                            ImageView imageView = this.a;
                            ViewGroup.MarginLayoutParams marginLayoutParams = null;
                            if (imageView != null) {
                                layoutParams3 = imageView.getLayoutParams();
                            } else {
                                layoutParams3 = null;
                            }
                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                            }
                            if (marginLayoutParams != null) {
                                float f = 6;
                                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            ImageView imageView2 = this.c;
                            if (imageView2 != null) {
                                imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            }
                            ViewExtensionsKt.LIZ(this, c1fj4.x3(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            this.j = true;
                        }
                    }
                }

                public final void setCaptionInfo(CaptionInfo captionInfo) {
                    this.f = captionInfo;
                }

                public final void setSearchBtnIV(ImageView imageView) {
                    this.a = imageView;
                }

                public final void setSearchCloseIV(ImageView imageView) {
                    this.c = imageView;
                }

                public final void setSearchDivider(View view) {
                    this.e = view;
                }

                public final void setSearchIconIV(SmartImageView smartImageView) {
                    this.d = smartImageView;
                }

                public final void setSearchTV(TextView textView3) {
                    this.b = textView3;
                }

                private final void setTextNew(String str2) {
                    TextView textView3 = this.b;
                    if (textView3 != null) {
                        textView3.setText(str2);
                        float fMeasureText = textView3.getPaint().measureText(str2);
                        int otherWidth = ((int) fMeasureText) + getOtherWidth() + 1;
                        float fLIZ = SideBarCaptionMaxLengthExp.LIZ() * ScreenUtils.getScreenWidth(getContext());
                        float f = otherWidth;
                        if (f > fLIZ) {
                            textView3.setEllipsize(TextUtils.TruncateAt.END);
                            textView3.setMaxWidth((int) (fMeasureText - (f - fLIZ)));
                            this.h = (int) fLIZ;
                            return;
                        }
                        this.h = otherWidth;
                    }
                }

                @Override // X.AbstractC2142408Kt, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.cap1.v.SearchCaptionView", "com_ss_android_ugc_aweme_homepage_caption_view_SearchCaptionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.l = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                    HashMap<View, String> map = new HashMap<>();
                    this.f1295m = map;
                    FrameLayout.inflate(context2, R.layout.__res_0x7f0d20d9, this);
                    this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mok);
                    this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._28s_res_0x7f0abd88);
                    this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhh);
                    this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhi);
                    this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._35t_res_0x7f0ac35f);
                    ImageView imageView = this.a;
                    if (imageView != null) {
                        map.put(imageView, "iv_btn_search_caption");
                    }
                    TextView textView3 = this.b;
                    if (textView3 != null) {
                        map.put(textView3, "tv_search_caption");
                    }
                }

                public final void setText(String str2) {
                    if (str2 != null && str2.length() != 0) {
                        C1FJ4 c1fj4 = C1FJ4.LIZ;
                        if (C1FJ4.LIZ()) {
                            LIZIZ();
                            setTextNew(str2);
                            return;
                        }
                        TextView textView3 = this.b;
                        if (textView3 != null) {
                            int iDp2px = UnitUtils.dp2px(80.0d);
                            float fMeasureText = textView3.getPaint().measureText(str2);
                            float fMin = Math.min(((this.l - iDp2px) - ((int) (((FunctoolsKt.LIZJ(16) + FunctoolsKt.LIZJ(32)) + FunctoolsKt.LIZJ(30)) + FunctoolsKt.LIZJ(12)))) - this.g, FunctoolsKt.LIZJ(ReportExperiment.MASK_REPORT));
                            if (fMeasureText > fMin) {
                                str2 = TextUtils.ellipsize(str2, textView3.getPaint(), fMin, TextUtils.TruncateAt.END).toString();
                                fMeasureText = fMin;
                            }
                            this.i = fMeasureText;
                        }
                        TextView textView4 = this.b;
                        if (textView4 != null) {
                            textView4.setText(str2);
                        }
                    }
                }

                public final void setToIcon(UrlModel urlModel) {
                    int iDp2px;
                    ViewGroup.LayoutParams layoutParams3 = null;
                    if (urlModel != null) {
                        Integer width2 = urlModel.getWidth();
                        Integer height = urlModel.getHeight();
                        if (width2 != null && height != null && width2.intValue() > 0 && height.intValue() > 0) {
                            iDp2px = (int) (((UnitUtils.dp2px(14.0d) * 1.0f) / height.intValue()) * width2.intValue());
                        } else {
                            iDp2px = 0;
                        }
                        if (urlModel != null && urlModel.getHeight().intValue() > 0 && urlModel.getWidth().intValue() > 0 && iDp2px <= UnitUtils.dp2px(42.0d)) {
                            SmartImageView smartImageView = this.d;
                            if (smartImageView != null) {
                                ViewGroup.LayoutParams layoutParams4 = smartImageView.getLayoutParams();
                                if (layoutParams4 != null) {
                                    layoutParams4.width = iDp2px;
                                    layoutParams4.height = UnitUtils.dp2px(14.0d);
                                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
                                        this.g = marginLayoutParams.leftMargin + iDp2px + marginLayoutParams.rightMargin;
                                    }
                                    layoutParams3 = layoutParams4;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
                            }
                            if (this.d != null) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
                                lightenImageRequestBuilderLoad2.resize(iDp2px, UnitUtils.dp2px(14.0d));
                                lightenImageRequestBuilderLoad2.into(this.d);
                                lightenImageRequestBuilderLoad2.display();
                                return;
                            }
                            return;
                        }
                    }
                    UIUtils.setViewVisibility(this.d, 8);
                }
            };
            r3.setCaptionInfo(config3.LJII);
            CaptionInfo captionInfo = r3.getCaptionInfo();
            if (captionInfo != null) {
                icon = captionInfo.getIcon();
            } else {
                icon = null;
            }
            r3.setToIcon(icon);
            r3.setText(config3.LJI);
            ArrayList arrayList3 = new ArrayList();
            ObjectAnimator objectAnimatorOfFloat33 = ObjectAnimator.ofFloat((Object) r3, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat33.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat34 = ObjectAnimator.ofFloat((Object) r3, "translationX", r3.getCaptionEndWidth() * 1.0f, 0.0f);
            objectAnimatorOfFloat34.setDuration(400L);
            arrayList3.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat33, objectAnimatorOfFloat34}));
            SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
            InterfaceC1057950dWo searchEntranceAbility = searchEntranceService.getSearchEntranceAbility();
            if (searchEntranceAbility != null && (viewUS2 = searchEntranceAbility.uS()) != null) {
                InterfaceC1021830caY interfaceC1021830caY3 = C1021840caZ.LIZ;
                ObjectAnimator objectAnimatorOfFloat35 = ObjectAnimator.ofFloat(C1021840caZ.LIZIZ(), "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat35.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat36 = ObjectAnimator.ofFloat(viewUS2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat36.setDuration(400L);
                arrayList3.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat35, objectAnimatorOfFloat36}));
            }
            ArrayList arrayList4 = new ArrayList();
            ObjectAnimator objectAnimatorOfFloat37 = ObjectAnimator.ofFloat((Object) r3, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat37.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat38 = ObjectAnimator.ofFloat((Object) r3, "translationX", 0.0f, r3.getCaptionEndWidth() * 1.0f);
            objectAnimatorOfFloat38.setDuration(300L);
            arrayList4.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat37, objectAnimatorOfFloat38}));
            InterfaceC1057950dWo searchEntranceAbility2 = searchEntranceService.getSearchEntranceAbility();
            if (searchEntranceAbility2 != null && (viewUS = searchEntranceAbility2.uS()) != null) {
                InterfaceC1021830caY interfaceC1021830caY4 = C1021840caZ.LIZ;
                ObjectAnimator objectAnimatorOfFloat39 = ObjectAnimator.ofFloat(C1021840caZ.LIZIZ(), "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat39.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat40 = ObjectAnimator.ofFloat(viewUS, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat40.setDuration(300L);
                arrayList4.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat39, objectAnimatorOfFloat40}));
            }
            c0wg7 = new C0WG7(r3, arrayList3, arrayList4);
        } else {
            c0xur.LIZLLL(CaptionShowFailedReason.PARAMS_ERROR, null);
            return;
        }
        long j = config.LJ;
        AbstractC2142408Kt captionView = c0wg7.LIZ;
        List<Animator> showAnimList = c0wg7.LIZIZ;
        List<Animator> hideAnimList = c0wg7.LIZJ;
        boolean z = config.LJFF;
        Intrinsics.checkNotNullParameter(captionView, "captionView");
        Intrinsics.checkNotNullParameter(showAnimList, "showAnimList");
        Intrinsics.checkNotNullParameter(hideAnimList, "hideAnimList");
        C824290WFc c824290WFc = new C824290WFc(captionView);
        c824290WFc.LIZIZ = j;
        ((ArrayList) c824290WFc.LJ).addAll(showAnimList);
        ((ArrayList) c824290WFc.LJFF).addAll(hideAnimList);
        c824290WFc.LJI = c0wd3;
        c824290WFc.LJIILIIL = z;
        this.a = c824290WFc;
        View view = config.LIZJ;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        if (config.LIZIZ == ExpansionDirection.LEFT_TO_RIGHT) {
            ViewGroup.LayoutParams layoutParams3 = c0wg7.LIZ.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.gravity = 19;
            }
            width = iArr[0];
        } else {
            ViewGroup.LayoutParams layoutParams4 = c0wg7.LIZ.getLayoutParams();
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.gravity = 21;
            }
            width = (iArr[0] + view.getWidth()) - c0wg7.LIZ.getCaptionEndWidth();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c824290WFc, view, 51, width, (iArr[1] + (view.getHeight() / 2)) - (c0wg7.LIZ.getCaptionHeight() / 2));
        c0xur.LIZ();
    }
}
