package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.cardlist.anchor.list.AnchorInflowCardAdapter;
import com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer;
import com.bytedance.android.shopping.feed.fragment.CustomNestedRollingChildBehavior;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DOR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOR extends AbstractC334310Cws {

    /* renamed from: t, reason: collision with root package name */
    public static final float f1511t;
    public static final float u;
    public static final int v;
    public static final int w;
    public View d;
    public View e;
    public C0DE8 f;
    public ECDraweeView g;
    public ViewGroup h;
    public CustomNestedRollingChildBehavior j;
    public View k;
    public C0D8U l;

    /* renamed from: m, reason: collision with root package name */
    public C342730DOy f1512m;
    public final String n;
    public C0DJI o;
    public Integer p;
    public Integer q;
    public Integer r;
    public AnchorV3Param s;

    public final int getFullBackgroundRes(float f) {
        double d = f;
        return (1.0d > d || d > 90.0d) ? (91.0d > d || d > 180.0d) ? (181.0d > d || d > 270.0d) ? (271.0d > d || d > 360.0d) ? R.drawable.__res_0x7f081a1a : R.drawable.__res_0x7f081a20 : R.drawable.__res_0x7f081a1c : R.drawable.__res_0x7f081a22 : R.drawable.__res_0x7f081a1e;
    }

    @Override // X.AbstractC334310Cws, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/feed/cardlist/anchor/container/AnchorInflowPageFragment";
    }

    @Override // X.AbstractC334310Cws, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorInflowPageFragment";
    }

    public C0DOR() {
        C0E5M c0e5m = C0E5M.LIZ;
        String strCreate = c0e5m.create("ec_anchor_inflow_card_list_duration");
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(strCreate);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("initial");
            interfaceC338530D8u.LIZ("container_create_duration_start");
        }
        this.n = strCreate;
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(this.n);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("container_create_duration_end");
        }
    }

    static {
        Integer numValueOf = Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        f1511t = C357840Dtj.LIZIZ(numValueOf);
        u = C357840Dtj.LIZIZ(numValueOf);
        v = C357840Dtj.LIZIZ(32);
        w = C357840Dtj.LIZIZ(114);
    }

    public final void vV() {
        Integer num;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        float fIntValue;
        FrameLayout.LayoutParams layoutParams;
        List<ECUrlModel> images;
        int i;
        ProductFeedViewModel productFeedViewModel;
        ECDraweeView eCDraweeView = this.g;
        if (eCDraweeView != null && (num = this.q) != null) {
            int iIntValue = num.intValue();
            Integer num2 = this.r;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                C0DE8 c0de8 = this.f;
                if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                    PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                    ECUrlModel eCUrlModel = null;
                    if (baseInfo != null && (images = baseInfo.getImages()) != null) {
                        C0DE8 c0de82 = this.f;
                        if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null) {
                            i = productFeedViewModel.e;
                        } else {
                            i = 0;
                        }
                        eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images, i);
                    }
                    ViewGroup.LayoutParams layoutParams2 = eCDraweeView.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.width = iIntValue;
                        layoutParams.height = iIntValue2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
                    }
                    ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
                    Integer num3 = this.p;
                    float fIntValue2 = 0.0f;
                    if (num3 != null) {
                        fIntValue = num3.intValue();
                    } else {
                        fIntValue = 0.0f;
                    }
                    eCDraweeView.setTranslationY(fIntValue);
                    Integer num4 = this.p;
                    if (num4 != null) {
                        fIntValue2 = num4.intValue();
                    }
                    eCDraweeView.setTranslationX(fIntValue2);
                    C337470D4s.LJI(eCDraweeView, true, 16.0f, 16.0f, 16.0f, 16.0f);
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String sourceBtmToken;
        super.onCreate(bundle);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        AnchorV3Param anchorV3Param = this.s;
        if (anchorV3Param != null) {
            sourceBtmToken = anchorV3Param.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b7365.c0.d0", sourceBtmToken);
    }

    public final void setInflowHeadImageView(ECDraweeView eCDraweeView) {
        ViewGroup.LayoutParams layoutParams;
        int[] iArr = new int[2];
        if (eCDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(eCDraweeView, iArr);
            this.p = Integer.valueOf(iArr[0]);
            this.q = Integer.valueOf(eCDraweeView.getWidth());
            this.r = Integer.valueOf(eCDraweeView.getHeight());
            View view = this.k;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = eCDraweeView.getHeight();
                layoutParams.width = eCDraweeView.getWidth();
                View view2 = this.k;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
            }
        }
        vV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) throws IllegalAccessException, IllegalArgumentException {
        RecyclerView recyclerView;
        ViewGroup viewGroup;
        RecyclerView recyclerView2;
        if (!z) {
            CustomNestedRollingChildBehavior customNestedRollingChildBehavior = this.j;
            if (customNestedRollingChildBehavior != null) {
                C342730DOy c342730DOy = this.f1512m;
                if (c342730DOy != null) {
                    recyclerView2 = c342730DOy.LIZIZ().e;
                } else {
                    recyclerView2 = null;
                }
                customNestedRollingChildBehavior.LJFF(recyclerView2);
            }
            View view = this.e;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            uV(null, true);
            C342730DOy c342730DOy2 = this.f1512m;
            if (c342730DOy2 != null) {
                C0DOY c0doyLIZ = c342730DOy2.LIZ();
                if (!c0doyLIZ.i) {
                    c0doyLIZ.i = true;
                    C0DE8 c0de8 = c0doyLIZ.b;
                    if (c0de8 != null && !c0doyLIZ.l.contains(c0de8)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c0de8);
                        List<? extends Object> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) c0doyLIZ.l);
                        c0doyLIZ.l = listPlus;
                        Observer<List<Object>> observer = c0doyLIZ.d;
                        if (observer != null) {
                            observer.onChanged(listPlus);
                        }
                    }
                }
            }
            C342730DOy c342730DOy3 = this.f1512m;
            if (c342730DOy3 != null && (recyclerView = c342730DOy3.LIZIZ().e) != null) {
                ViewGroup viewGroup2 = this.h;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                ViewParent parent = recyclerView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, recyclerView);
                }
                if (recyclerView.getLayoutParams() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                }
                ViewGroup viewGroup3 = this.h;
                if (viewGroup3 != null) {
                    viewGroup3.addView(recyclerView);
                }
            }
            C342730DOy c342730DOy4 = this.f1512m;
            if (c342730DOy4 != null) {
                c342730DOy4.LJ();
                return;
            }
            return;
        }
        C342730DOy c342730DOy5 = this.f1512m;
        if (c342730DOy5 == null) {
            return;
        }
        Iterator it = ((ArrayList) c342730DOy5.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C0DOW) it.next()).onUnload();
        }
    }

    public final void uV(Animator.AnimatorListener animatorListener, final boolean z) {
        Integer num;
        int iIntValue;
        View view;
        final ECDraweeView eCDraweeView = this.g;
        if (eCDraweeView != null && (num = this.q) != null) {
            int iIntValue2 = num.intValue();
            Integer num2 = this.r;
            if (num2 != null && (iIntValue = num2.intValue()) >= 0 && iIntValue2 >= 0) {
                float f = f1511t;
                float f2 = u;
                int i = v;
                int i2 = w;
                if (!z && (view = this.k) != null) {
                    view.setVisibility(0);
                }
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleX", 1.0f, f / iIntValue2), PropertyValuesHolder.ofFloat("scaleY", 1.0f, f2 / iIntValue), PropertyValuesHolder.ofFloat("translationX", 0.0f, i), PropertyValuesHolder.ofFloat("translationY", 0.0f, i2), PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f));
                valueAnimatorOfPropertyValuesHolder.setDuration(350L);
                valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: X.0DOU
                    public final /* synthetic */ C0DOR c;

                    {
                        this.c = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        View view2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ECDraweeView eCDraweeView2 = eCDraweeView;
                        Object animatedValue = it.getAnimatedValue("scaleX");
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        eCDraweeView2.setScaleX(((Float) animatedValue).floatValue());
                        ECDraweeView eCDraweeView3 = eCDraweeView;
                        Object animatedValue2 = it.getAnimatedValue("scaleY");
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        eCDraweeView3.setScaleY(((Float) animatedValue2).floatValue());
                        ECDraweeView eCDraweeView4 = eCDraweeView;
                        Object animatedValue3 = it.getAnimatedValue("translationX");
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        eCDraweeView4.setTranslationX(((Float) animatedValue3).floatValue());
                        ECDraweeView eCDraweeView5 = eCDraweeView;
                        Object animatedValue4 = it.getAnimatedValue("translationY");
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        eCDraweeView5.setTranslationY(((Float) animatedValue4).floatValue());
                        if (!z && (view2 = this.c.e) != null) {
                            Object animatedValue5 = it.getAnimatedValue("alpha");
                            Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                            view2.setAlpha(((Float) animatedValue5).floatValue());
                        }
                    }
                });
                if (animatorListener != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, animatorListener);
                }
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter(this) { // from class: X.0DOS
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ C0DOR b;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        eCDraweeView.setVisibility(8);
                        View view2 = this.b.k;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        C342730DOy c342730DOy;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        eCDraweeView.setVisibility(0);
                        eCDraweeView.setPivotX(0.0f);
                        eCDraweeView.setPivotY(0.0f);
                        if (!z && (c342730DOy = this.b.f1512m) != null) {
                            c342730DOy.LIZIZ().u7(false);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        eCDraweeView.setVisibility(8);
                        View view2 = this.b.k;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        if (!z) {
                            C342730DOy c342730DOy = this.b.f1512m;
                            if (c342730DOy != null) {
                                c342730DOy.LIZIZ().u7(true);
                            }
                            C342730DOy c342730DOy2 = this.b.f1512m;
                            if (c342730DOy2 != null) {
                                C0DOY c0doyLIZ = c342730DOy2.LIZ();
                                if (c0doyLIZ.i) {
                                    c0doyLIZ.i = false;
                                    List<? extends Object> list = c0doyLIZ.l;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : list) {
                                        if (!(obj instanceof C0DE8)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    c0doyLIZ.l = arrayList;
                                    Observer<List<Object>> observer = c0doyLIZ.d;
                                    if (observer != null) {
                                        observer.onChanged(arrayList);
                                    }
                                }
                            }
                        }
                    }

                    {
                        this.b = this;
                    }
                });
                if (!z) {
                    valueAnimatorOfPropertyValuesHolder.reverse();
                } else {
                    valueAnimatorOfPropertyValuesHolder.start();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0DOZ] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0DOT] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0DOy, com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0DOx] */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, IllegalArgumentException {
        ViewGroup.LayoutParams layoutParams;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        ECUrlModel eCUrlModel;
        List<ECUrlModel> images;
        int i;
        ProductFeedViewModel productFeedViewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c5h);
        C0DE8 c0de8 = this.f;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
            if (baseInfo != null && (images = baseInfo.getImages()) != null) {
                C0DE8 c0de82 = this.f;
                if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null) {
                    i = productFeedViewModel.e;
                } else {
                    i = 0;
                }
                eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images, i);
            } else {
                eCUrlModel = null;
            }
            ImageHelper.LJI(eCUrlModel, new C1886380z4z("ec_inflow_search", "ec_inflow_search_default"), new ALambdaS477S0200000_4(this, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ble), 7));
        }
        this.g = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lfz);
        vV();
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c5i);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        final AnchorInflowCardAdapter anchorInflowCardAdapter = new AnchorInflowCardAdapter(this, this.s);
        recyclerView.setAdapter(anchorInflowCardAdapter);
        recyclerView.setItemAnimator(null);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9q);
        CustomNestedRollingChildBehavior customNestedRollingChildBehavior = this.j;
        if (customNestedRollingChildBehavior != null) {
            customNestedRollingChildBehavior.LJFF(recyclerView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.awn);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            Integer num = this.q;
            if (num != null) {
                layoutParams.width = num.intValue();
            }
            Integer num2 = this.r;
            if (num2 != null) {
                layoutParams.height = num2.intValue();
            }
            View view2 = this.k;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        final ?? r13 = new C0DPA() { // from class: X.0DOT
            @Override // X.C0DPA
            public final void close() {
                C0DOR c0dor = this.LIZ;
                if (!c0dor.isDetached() && !c0dor.isDestroyed() && c0dor.getActivity() != null) {
                    C342730DOy c342730DOy = c0dor.f1512m;
                    if (c342730DOy != null) {
                        Iterator it = ((ArrayList) c342730DOy.LIZLLL).iterator();
                        while (it.hasNext()) {
                            ((C0DOW) it.next()).onUnload();
                        }
                    }
                    C342730DOy c342730DOy2 = c0dor.f1512m;
                    if (c342730DOy2 != null) {
                        Iterator it2 = ((ArrayList) c342730DOy2.LIZLLL).iterator();
                        while (it2.hasNext()) {
                            ((C0DOW) it2.next()).onDestroy();
                        }
                    }
                    C0D8U c0d8u = c0dor.l;
                    if (c0d8u != null) {
                        c0d8u.close(false);
                    }
                }
            }
        };
        Intrinsics.checkNotNull(recyclerView);
        final ?? r9 = new C0DP5<C342700DOv>(recyclerView, anchorInflowCardAdapter) { // from class: X.0DOx
            public final RecyclerView LIZ;
            public final AnchorInflowCardAdapter LIZIZ;

            @Override // X.C0DP5
            public final C0DP1 LIZ(C342740DOz host) {
                Intrinsics.checkNotNullParameter(host, "host");
                return new C342700DOv(host, this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(recyclerView, "listView");
                Intrinsics.checkNotNullParameter(anchorInflowCardAdapter, "listAdpter");
                this.LIZ = recyclerView;
                this.LIZIZ = anchorInflowCardAdapter;
            }
        };
        final C0DE8 c0de83 = this.f;
        final String monitorName = this.n;
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        final ?? r10 = new C0DP4<C0DOY>(c0de83, monitorName) { // from class: X.0DOZ
            public final C0DE8 LIZ;
            public final String LIZIZ;

            @Override // X.C0DP4
            public final InterfaceC342610DOm LIZ(C342740DOz host) {
                Intrinsics.checkNotNullParameter(host, "host");
                return new C0DOY(host, this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                this.LIZ = c0de83;
                this.LIZIZ = monitorName;
            }
        };
        final C0DE8 c0de84 = this.f;
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C05E3[]{new C1392605Qj(), new C05E2(), new C05E3(c0de84) { // from class: X.0DKT
            public final C0DE8 LIZ;

            {
                this.LIZ = c0de84;
            }

            @Override // X.C05E3
            public final C0DOV LIZ(C342740DOz host) {
                Intrinsics.checkNotNullParameter(host, "host");
                return new C0DKR(host, this.LIZ);
            }
        }});
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ?? r8 = new BaseInflowCardListContainer<C0DOY, C342700DOv>(r9, r10, listListOf, viewGroup, r13) { // from class: X.0DOy
            public final ViewGroup LJIIIIZZ;
            public final C0DPA LJIIIZ;

            @Override // com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer
            public final ViewGroup LIZJ() {
                return this.LJIIIIZZ;
            }

            @Override // com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer
            public final void LJFF() {
                this.LJIIIZ.close();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r9, r10, listListOf);
                Intrinsics.checkNotNullParameter(r9, "uiDelegateFactory");
                Intrinsics.checkNotNullParameter(r10, "dataSourceFactory");
                Intrinsics.checkNotNullParameter(listListOf, "widgetFactories");
                Intrinsics.checkNotNullParameter(viewGroup, "widgetContainer");
                Intrinsics.checkNotNullParameter(r13, "callback");
                this.LJIIIIZZ = viewGroup;
                this.LJIIIZ = r13;
            }
        };
        this.f1512m = r8;
        r8.LIZLLL();
        C342730DOy c342730DOy = this.f1512m;
        if (c342730DOy != null) {
            c342730DOy.LJ();
        }
        C342730DOy c342730DOy2 = this.f1512m;
        if (c342730DOy2 != null) {
            c342730DOy2.LIZIZ().di(new C0DP7() { // from class: X.0DKa
                @Override // X.C0DP7
                public final void LIZ() {
                }

                @Override // X.C0DP7
                public final void LIZIZ(int i2) {
                    C0DJI c0dji = this.LIZ.o;
                    if (c0dji != null) {
                        c0dji.onScrollStateChanged(i2);
                    }
                }
            });
        }
        uV(null, true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(this.n);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_start");
        }
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0cec, viewGroup, false);
        this.d = viewInflate;
        return viewInflate;
    }
}
