package com.bytedance.alligator.tools.now.camera.shoot.filter;

import X.C1769960w3D;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771910w6M;
import X.C1772870w7u;
import X.C1773540w8z;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import Y.AActionS595S0100000_35;
import Y.AConsumerS122S0100000_35;
import Y.AFunctionS445S0100000_12;
import Y.ATListenerS641S0100000_35;
import android.content.Context;
import android.os.SystemClock;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraAndroidSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.FilterLoopPager;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes30.dex */
public final class NowCameraFilterComponent implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final NowShootViewModel b;
    public final CompositeDisposable c;
    public final CoroutineScope d;
    public boolean e;
    public TextView f;
    public FrameLayout g;
    public FilterLoopPager h;
    public Disposable i;
    public Disposable j;
    public FilterBean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C1773540w8z f5251m;
    public final float n;
    public final Lazy o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
    }

    public final IMomentFilterController LIZIZ() {
        NowCameraRecorder nowCameraRecorder;
        NowCameraController nowCameraController = this.b.x;
        if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null) {
            return nowCameraRecorder.LJIIIIZZ();
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        String name;
        int id;
        FilterBean filterBean;
        FilterBean filterBean2;
        if (this.f5251m != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save select filter ");
            C1773540w8z c1773540w8z = this.f5251m;
            if (c1773540w8z != null && (filterBean2 = c1773540w8z.LIZ) != null) {
                name = filterBean2.getName();
            } else {
                name = null;
            }
            sb.append(name);
            C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
            Keva keva = C1771910w6M.LIZ;
            C1773540w8z c1773540w8z2 = this.f5251m;
            if (c1773540w8z2 != null && (filterBean = c1773540w8z2.LIZ) != null) {
                id = filterBean.getId();
            } else {
                id = 0;
            }
            C1771910w6M.LIZ.storeInt("selected_filter", id);
        }
        this.f5251m = null;
    }

    public final void LIZ(FrameLayout parent) {
        ViewPager viewPager;
        NowCameraRecorder nowCameraRecorder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.g = parent;
        if (this.e) {
            return;
        }
        this.e = true;
        this.a.getLifecycle().addObserver(this);
        NowCameraController nowCameraController = this.b.x;
        if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null) {
            PublishSubject<C1769960w3D> publishSubject = nowCameraRecorder.LJIJI;
            final AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(17);
            Disposable disposableSubscribe = publishSubject.filter(new Predicate(aFLambdaS393S0000000_35) { // from class: X.0w8y
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS393S0000000_35, "function");
                    this.a = aFLambdaS393S0000000_35;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 75), 5), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(6), 5));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.c.add(disposableSubscribe);
        }
        FilterLoopPager filterLoopPager = new FilterLoopPager(parent);
        this.h = filterLoopPager;
        filterLoopPager.f = new NowCameraFilterComponent$attach$1$1(this);
        filterLoopPager.h = new ALambdaS972S0100000_35(this, 1);
        filterLoopPager.g = new ALambdaS972S0100000_35(this, 2);
        FilterLoopPager filterLoopPager2 = this.h;
        if (filterLoopPager2 != null && (viewPager = filterLoopPager2.a.LIZJ) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager, new ATListenerS641S0100000_35(this, 1));
            viewPager.setId(R.id.sfa);
            SceneContextHookUtil.setViewInvokePoint(viewPager, "com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent.attach()");
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        C1771850w6G.LJIIIZ("filter module, load");
        NowCameraController nowCameraController2 = this.b.x;
        if (nowCameraController2 != null) {
            IMomentEffectRepo iMomentEffectRepo = (IMomentEffectRepo) this.o.getValue();
            C1771900w6L.LIZ.onEventV3("rd_moment_load_filter");
            Disposable disposableSubscribe2 = iMomentEffectRepo.fetchFilter().subscribeOn(Schedulers.io()).take(1L).doOnNext(new AConsumerS122S0100000_35(new ALambdaS33S0000100_35(SystemClock.elapsedRealtime(), 0), 5)).map(new AFunctionS445S0100000_12((Function1) AFLambdaS387S0000000_29.get$arr$(3), 0)).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(nowCameraController2, 6), 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 76), 5), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(7), 5));
            this.c.add(disposableSubscribe2);
            this.j = disposableSubscribe2;
        }
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new NowCameraFilterComponent$attach$3(this, null), 3, null);
    }

    public final void LIZJ(FilterBean filterBean, boolean z) {
        String name;
        String str;
        this.b.f5249m.postValue(filterBean);
        if (filterBean != null) {
            if (z) {
                str = "slide";
            } else {
                str = "previous_option";
            }
            int id = filterBean.getId();
            String name2 = filterBean.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            C942780aX3 c942780aX3 = new C942780aX3();
            C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
            c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
            c942780aX3.LJ("enter_from", "video_shoot_page", c940680aTf);
            c942780aX3.LJ("enter_method", str, c940680aTf);
            c942780aX3.LIZ(id, "filter_id");
            c942780aX3.LJ("filter_name", name2, c940680aTf);
            C1771900w6L.LIZ("select_filter", c942780aX3.LIZ);
        }
        StringBuilder sb = new StringBuilder("filter module, onFilterChange");
        String[] strArr = new String[2];
        strArr[0] = ", filter_name:";
        if (filterBean == null || (name = filterBean.getName()) == null) {
            name = "";
        }
        strArr[1] = name;
        StringsKt.append(sb, strArr);
        StringsKt.append(sb, ", isManual:", Boolean.valueOf(z));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1771850w6G.LJIIIZ(string);
    }

    public final void LIZLLL(FilterBean filterBean, long j) {
        String name;
        Context context;
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            return;
        }
        if (this.f == null) {
            TextView textView = new TextView(frameLayout.getContext());
            textView.setTextSize(1, 24.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            frameLayout.addView(textView, layoutParams);
            layoutParams.gravity = 17;
            this.f = textView;
        }
        if (filterBean == null) {
            TextView textView2 = this.f;
            if (textView2 != null && (context = textView2.getContext()) != null) {
                name = context.getString(R.string.__res_0x7f112d22);
            } else {
                name = null;
            }
        } else {
            name = filterBean.getName();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter:onPageSwitch, ");
        sb.append(name);
        C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setText(name);
        }
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = null;
        if (name != null && name.length() != 0) {
            TextView textView4 = this.f;
            if (textView4 != null) {
                C1772870w7u.LJIIL(textView4);
            }
            this.i = Completable.complete().delay(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AActionS595S0100000_35(this, 1), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(8), 5));
            return;
        }
        TextView textView5 = this.f;
        if (textView5 == null) {
            return;
        }
        C1772870w7u.LIZJ(textView5);
    }

    public NowCameraFilterComponent(LifecycleOwner lifecycleOwner, NowShootViewModel shootViewModel, CompositeDisposable compositeDisposable, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.a = lifecycleOwner;
        this.b = shootViewModel;
        this.c = compositeDisposable;
        this.d = coroutineScope;
        NowCameraAndroidSettings.LIZ.getClass();
        this.n = NowCameraAndroidSettings.LIZ().LIZJ();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 64));
    }
}
