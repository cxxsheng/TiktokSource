package com.bytedance.android.ec.window.base.product.presenter.element.mainimage;

import X.C337620D5h;
import X.C609210NoC;
import X.C609230NoE;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import X.InterfaceC612200Nt1;
import Y.AConsumerS101S0100000_14;
import android.graphics.Rect;
import android.view.KeyCharacterMap;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.core.widget.AspectRatioFrameLayout;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECWindowProductCardMainImagePresenter extends C609210NoC implements InterfaceC611420Nrl {
    public final C611380Nrh g;
    public AspectRatioFrameLayout h;
    public SimpleDraweeView i;
    public InterfaceC611610Ns4 j;
    public Disposable k;
    public WindowV2ProductItemVO l;

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        return false;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return false;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611440Nrn.LIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        C611440Nrn.LJII(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611440Nrn.LIZLLL(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611440Nrn.LIZIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611440Nrn.LIZJ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        return WindowPlayAbleType.MAIN_IMAGE;
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.j;
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        LJJIJIIJIL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        LJJIJIL();
        return false;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        Disposable disposable = this.k;
        if (disposable == null || disposable.isDisposed()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g.a = null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        List<String> list;
        WindowV2ProductItemVO windowV2ProductItemVO = this.l;
        if (windowV2ProductItemVO != null && (list = windowV2ProductItemVO.h) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getQContext().context());
                ImageHelper.LJ(simpleDraweeView, str, this.a.LJII(), null, null, 120);
                arrayList.add(simpleDraweeView);
            }
            this.k = ECObservable.interval(1000L, 1666L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(AFLambdaS311S0000000_14.get$arr$(NitaOptAB.OPEN_ALL), (Function0<Unit>) 16), 12), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(25), 12), new Action() { // from class: X.0NoS
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.j = c611450Nro;
    }

    public ECWindowProductCardMainImagePresenter(Fragment fragment) {
        C611380Nrh c611380Nrh = new C611380Nrh();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super(fragment);
        this.g = c611380Nrh;
    }

    @Override // X.C609210NoC, X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        T t2 = this.e;
        if (t2 != 0 && t2.G) {
            this.a.LJI();
        }
        super.LLJJL(windowV2ProductItemVO);
        this.g.a = this;
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.bottom - rect.top >= view.getHeight() && rect.intersect(visibleArea)) {
            if (RangesKt___RangesKt.coerceAtMost(view.getHeight(), visibleArea.height()) == RangesKt___RangesKt.coerceAtMost(rect.bottom, visibleArea.bottom) - RangesKt___RangesKt.coerceAtLeast(rect.top, visibleArea.top)) {
                T t2 = this.e;
                if (t2 != 0 && t2.G) {
                    this.a.LJI();
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.util.List<java.lang.String>] */
    @Override // X.C609210NoC
    public final void LLJLIL(WindowV2ProductItemVO item) {
        int width;
        int height;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        this.l = item;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7e);
        if (simpleDraweeView == null) {
            return;
        }
        this.i = simpleDraweeView;
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7g);
        this.h = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            width = aspectRatioFrameLayout.getWidth();
        } else {
            SimpleDraweeView simpleDraweeView2 = this.i;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                simpleDraweeView2 = null;
            }
            width = simpleDraweeView2.getWidth();
        }
        AspectRatioFrameLayout aspectRatioFrameLayout2 = this.h;
        if (aspectRatioFrameLayout2 != null) {
            height = aspectRatioFrameLayout2.getHeight();
        } else {
            SimpleDraweeView simpleDraweeView3 = this.i;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                simpleDraweeView3 = null;
            }
            height = simpleDraweeView3.getHeight();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = item.h;
        AspectRatioFrameLayout aspectRatioFrameLayout3 = this.h;
        if (aspectRatioFrameLayout3 != null) {
            aspectRatioFrameLayout3.setRatio(1.0f);
        }
        if (this.a.LJ() == WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            List<String> list = item.B;
            if (!list.isEmpty()) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            } else {
                str = null;
            }
            if (C337620D5h.LIZJ(str)) {
                objectRef.element = item.B;
                height = (width / 3) * 4;
                AspectRatioFrameLayout aspectRatioFrameLayout4 = this.h;
                if (aspectRatioFrameLayout4 != null) {
                    aspectRatioFrameLayout4.setRatio(1.3333334f);
                }
            }
        }
        Object obj = objectRef.element;
        if (!(!((List) obj).isEmpty())) {
            obj = null;
        }
        List list2 = (List) obj;
        if (list2 != null) {
            AspectRatioFrameLayout aspectRatioFrameLayout5 = this.h;
            if (aspectRatioFrameLayout5 != null) {
                ViewGroup.LayoutParams layoutParams = aspectRatioFrameLayout5.getLayoutParams();
                layoutParams.height = height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aspectRatioFrameLayout5, layoutParams);
            }
            SimpleDraweeView draweeView = this.i;
            if (draweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                draweeView = null;
            }
            Integer numValueOf = Integer.valueOf(width);
            Integer numValueOf2 = Integer.valueOf(height);
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            ImageHelper.LIZJ(draweeView, list2, this.a.LJII(), numValueOf, numValueOf2, null, null);
        }
        Iterable iterable = (Iterable) objectRef.element;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (!StringsKt__StringsKt.isBlank((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        T t2 = this.e;
        if (t2 != 0 && t2.G) {
            this.a.LJI();
        }
        C609230NoE c609230NoE = this.d;
        if (c609230NoE != null) {
            KClass<?> className = Reflection.getOrCreateKotlinClass(InterfaceC612200Nt1.class);
            InterfaceC612200Nt1 interfaceC612200Nt1 = new InterfaceC612200Nt1() { // from class: X.0NoN
            };
            Intrinsics.checkNotNullParameter(className, "className");
            if (!c609230NoE.LIZ.containsKey(Reflection.getOrCreateKotlinClass(className.getClass()))) {
                c609230NoE.LIZ.put(className, interfaceC612200Nt1);
                return;
            }
            throw new KeyCharacterMap.UnavailableException("商品卡重复设置function");
        }
    }
}
