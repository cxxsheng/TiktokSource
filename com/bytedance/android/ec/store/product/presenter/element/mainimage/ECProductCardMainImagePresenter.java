package com.bytedance.android.ec.store.product.presenter.element.mainimage;

import X.AbstractC605140Nhd;
import X.C0NN8;
import X.C0NN9;
import X.C0NNA;
import X.C0NNC;
import X.C0NNF;
import X.C1886380z4z;
import X.C337620D5h;
import X.C604940NhJ;
import X.C605540NiH;
import X.InterfaceC605730Nia;
import Y.AConsumerS101S0100000_14;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.core.widget.AspectRatioFrameLayout;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.element.mainimage.ECProductCardMainImagePresenter;
import com.bytedance.android.ec.store.repository.vo.ScrollStatus;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.bytedance.android.shopping.store.home.view.ShopNoTouchViewpager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECProductCardMainImagePresenter extends C605540NiH implements C0NN9 {
    public final C0NNC h;
    public ShopNoTouchViewpager i;
    public AspectRatioFrameLayout j;
    public SimpleDraweeView k;
    public C0NNF l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5321m;
    public boolean n;
    public int o;
    public StoreV2ProductItemVO p;

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNA.LIZ(this);
    }

    @Override // X.C0NN9
    public final void LJJIJ() throws Resources.NotFoundException {
        stopPlay();
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNA.LIZJ(this);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNA.LIZIZ(this);
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        return PlayAbleType.MAIN_IMAGE;
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.l;
    }

    @Override // X.C0NN9
    public final void LIZLLL() throws Resources.NotFoundException {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.C0NN9
    public final void pausePlay() throws Resources.NotFoundException {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.C0NN9
    public final void stopPlay() throws Resources.NotFoundException {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        Disposable disposable = this.f5321m;
        if (disposable == null || disposable.isDisposed()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        this.o = 0;
        super.onUnBind();
        Disposable disposable = this.f5321m;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h.a = null;
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() throws Resources.NotFoundException {
        ShopNoTouchViewpager shopNoTouchViewpager = this.i;
        Intrinsics.checkNotNull(shopNoTouchViewpager, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shopNoTouchViewpager, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Ni8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ShopNoTouchViewpager shopNoTouchViewpager2 = this.a.i;
                if (shopNoTouchViewpager2 != null) {
                    shopNoTouchViewpager2.setVisibility(8);
                }
            }
        });
        objectAnimatorOfFloat.start();
        ShopNoTouchViewpager shopNoTouchViewpager2 = this.i;
        if (shopNoTouchViewpager2 != null) {
            shopNoTouchViewpager2.setCurrentItem(0, false);
        }
        Disposable disposable = this.f5321m;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f5321m = null;
    }

    @Override // X.C0NN9
    public final void LJJJLL() throws Resources.NotFoundException {
        List<String> list;
        PagerAdapter adapter;
        StoreV2ProductItemVO storeV2ProductItemVO = this.p;
        if (storeV2ProductItemVO != null && (list = storeV2ProductItemVO.f) != null) {
            final ArrayList arrayList = new ArrayList();
            for (String str : list) {
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getQContext().context());
                ImageHelper.LJ(simpleDraweeView, str, this.a.LJIILJJIL(null), null, null, 120);
                arrayList.add(simpleDraweeView);
            }
            ShopNoTouchViewpager shopNoTouchViewpager = this.i;
            if (shopNoTouchViewpager != null) {
                shopNoTouchViewpager.setAdapter(new PagerAdapter(arrayList) { // from class: X.07Zs
                    public final ArrayList<SimpleDraweeView> a;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return this.a.size();
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList, "views");
                        this.a = arrayList;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final boolean isViewFromObject(View view, Object object) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(object, "object");
                        return Intrinsics.areEqual(view, object);
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final Object instantiateItem(ViewGroup container, int i) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        container.addView(this.a.get(i));
                        SimpleDraweeView simpleDraweeView2 = this.a.get(i);
                        Intrinsics.checkNotNullExpressionValue(simpleDraweeView2, "get(...)");
                        return simpleDraweeView2;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final void destroyItem(ViewGroup container, int i, Object object) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        Intrinsics.checkNotNullParameter(object, "object");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, this.a.get(i));
                    }
                });
            }
            ShopNoTouchViewpager shopNoTouchViewpager2 = this.i;
            if (shopNoTouchViewpager2 != null && (adapter = shopNoTouchViewpager2.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            T t2 = this.f;
            if (t2 != 0) {
                ScrollStatus scrollStatus = ScrollStatus.SCROLLED;
                Intrinsics.checkNotNullParameter(scrollStatus, "<set-?>");
                t2.I = scrollStatus;
            }
            ShopNoTouchViewpager shopNoTouchViewpager3 = this.i;
            if (shopNoTouchViewpager3 != null) {
                shopNoTouchViewpager3.setVisibility(0);
            }
            this.f5321m = ECObservable.interval(1000L, 1666L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(new ALambdaS845S0100000_14(this, 52), (Function0<Unit>) 14), 9), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(16), 9), new Action() { // from class: X.0Nim
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.l = c0nn8;
    }

    public /* synthetic */ ECProductCardMainImagePresenter(Fragment fragment) {
        this(fragment, new C0NNC());
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.bottom - rect.top >= view.getHeight() && rect.intersect(visibleArea)) {
            if (RangesKt___RangesKt.coerceAtMost(view.getHeight(), visibleArea.height()) == RangesKt___RangesKt.coerceAtMost(rect.bottom, visibleArea.bottom) - RangesKt___RangesKt.coerceAtLeast(rect.top, visibleArea.top)) {
                StoreV2ProductItemVO storeV2ProductItemVO = this.f;
                if (storeV2ProductItemVO != null && storeV2ProductItemVO.F && this.a.LJIILL(storeV2ProductItemVO)) {
                    return CollectionsKt__CollectionsJVMKt.listOf(this);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v57, types: [T, java.util.List<java.lang.String>] */
    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        boolean z;
        int width;
        int height;
        T t2;
        String str;
        String str2;
        StoreV2ProductItemVO storeV2ProductItemVO2 = this.f;
        if (storeV2ProductItemVO2 != null && storeV2ProductItemVO2.F && this.a.LJIILL(storeV2ProductItemVO2)) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        this.o = 0;
        if (storeV2ProductItemVO != 0) {
            this.f = storeV2ProductItemVO;
            this.p = storeV2ProductItemVO;
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7e);
            if (simpleDraweeView != null) {
                this.k = simpleDraweeView;
                AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7g);
                this.j = aspectRatioFrameLayout;
                SimpleDraweeView simpleDraweeView2 = null;
                if (aspectRatioFrameLayout != null) {
                    width = aspectRatioFrameLayout.getWidth();
                } else {
                    SimpleDraweeView simpleDraweeView3 = this.k;
                    if (simpleDraweeView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        simpleDraweeView3 = null;
                    }
                    width = simpleDraweeView3.getWidth();
                }
                AspectRatioFrameLayout aspectRatioFrameLayout2 = this.j;
                if (aspectRatioFrameLayout2 != null) {
                    height = aspectRatioFrameLayout2.getHeight();
                } else {
                    SimpleDraweeView simpleDraweeView4 = this.k;
                    if (simpleDraweeView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                        simpleDraweeView4 = null;
                    }
                    height = simpleDraweeView4.getHeight();
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = storeV2ProductItemVO.f;
                AspectRatioFrameLayout aspectRatioFrameLayout3 = this.j;
                if (aspectRatioFrameLayout3 != null) {
                    aspectRatioFrameLayout3.setRatio(1.0f);
                }
                if (this.a.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                    List<String> list = storeV2ProductItemVO.A;
                    if (!list.isEmpty()) {
                        str2 = (String) CollectionsKt___CollectionsKt.first((List) list);
                    } else {
                        str2 = null;
                    }
                    if (C337620D5h.LIZJ(str2)) {
                        objectRef.element = storeV2ProductItemVO.A;
                        height = (width / 3) * 4;
                        AspectRatioFrameLayout aspectRatioFrameLayout4 = this.j;
                        if (aspectRatioFrameLayout4 != null) {
                            aspectRatioFrameLayout4.setRatio(1.3333334f);
                        }
                    }
                }
                Pair<? extends C1886380z4z, ImageRequest[]> pair = storeV2ProductItemVO.g;
                if (pair != null) {
                    C1886380z4z first = pair.getFirst();
                    if (first != null) {
                        C1886380z4z c1886380z4zLJIILJJIL = this.a.LJIILJJIL(Integer.valueOf(storeV2ProductItemVO.w));
                        if (c1886380z4zLJIILJJIL == null || (str = c1886380z4zLJIILJJIL.LIZIZ) == null) {
                            str = "unknown";
                        }
                        first.LIZIZ = str;
                    }
                    SimpleDraweeView simpleDraweeView5 = this.k;
                    if (simpleDraweeView5 != null) {
                        simpleDraweeView2 = simpleDraweeView5;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                    }
                    ImageExtensionsKt.LJIJJLI(simpleDraweeView2, pair);
                } else {
                    Object obj = objectRef.element;
                    if (!(!((List) obj).isEmpty())) {
                        obj = null;
                    }
                    List list2 = (List) obj;
                    if (list2 != null) {
                        AspectRatioFrameLayout aspectRatioFrameLayout5 = this.j;
                        if (aspectRatioFrameLayout5 != null) {
                            ViewGroup.LayoutParams layoutParams = aspectRatioFrameLayout5.getLayoutParams();
                            layoutParams.height = height;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aspectRatioFrameLayout5, layoutParams);
                        }
                        SimpleDraweeView draweeView = this.k;
                        if (draweeView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("image");
                            draweeView = null;
                        }
                        Integer numValueOf = Integer.valueOf(width);
                        Integer numValueOf2 = Integer.valueOf(height);
                        Integer numValueOf3 = Integer.valueOf(storeV2ProductItemVO.w);
                        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
                        ImageHelper.LIZJ(draweeView, list2, this.a.LJIILJJIL(numValueOf3), numValueOf, numValueOf2, null, null);
                    }
                }
                Iterable iterable = (Iterable) objectRef.element;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (!StringsKt__StringsKt.isBlank((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                StoreV2ProductItemVO storeV2ProductItemVO3 = this.f;
                if (storeV2ProductItemVO3 != null && storeV2ProductItemVO3.F && this.a.LJIILL(storeV2ProductItemVO3) && arrayList.size() > 1 && (t2 = this.f) != 0) {
                    ScrollStatus scrollStatus = ScrollStatus.CAN_BUT_NOT_SCROLL;
                    Intrinsics.checkNotNullParameter(scrollStatus, "<set-?>");
                    t2.I = scrollStatus;
                }
                ShopNoTouchViewpager shopNoTouchViewpager = (ShopNoTouchViewpager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x9x);
                if (shopNoTouchViewpager != null) {
                    this.i = shopNoTouchViewpager;
                    shopNoTouchViewpager.setVisibility(0);
                }
                C604940NhJ c604940NhJ = this.e;
                if (c604940NhJ != null) {
                    c604940NhJ.LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC605730Nia.class), new InterfaceC605730Nia() { // from class: X.0Nht
                        @Override // X.InterfaceC605730Nia
                        public final String LIZIZ() {
                            ECProductCardMainImagePresenter eCProductCardMainImagePresenter = this.LIZ;
                            if (eCProductCardMainImagePresenter.n) {
                                String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(objectRef.element, eCProductCardMainImagePresenter.o);
                                if (str3 == null) {
                                    return (String) CollectionsKt___CollectionsKt.firstOrNull((List) objectRef.element);
                                }
                                return str3;
                            }
                            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) objectRef.element);
                        }
                    });
                }
            }
            this.b.LJ(storeV2ProductItemVO);
        }
        this.h.a = this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardMainImagePresenter(final Fragment fragment, C0NNC playableProxy) {
        new AbstractC605140Nhd<StoreV2ProductItemVO>(fragment) { // from class: X.0NiH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        };
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.h = playableProxy;
    }
}
