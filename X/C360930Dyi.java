package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Dyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360930Dyi {
    public final CartViewModel LIZ;
    public final C359780Dwr LIZIZ;
    public final Fragment LIZJ;
    public final ConcurrentHashMap<KClass<? extends AbstractC360950Dyk>, AbstractC360950Dyk> LIZLLL;
    public final ConcurrentHashMap<KClass<? extends AbstractC360950Dyk>, Function0<AbstractC360950Dyk>> LJ;
    public final NewCartActivity LJFF;

    public final Context LIZJ() {
        NewCartActivity newCartActivity = this.LJFF;
        if (newCartActivity != null) {
            return newCartActivity;
        }
        Fragment fragment = this.LIZJ;
        if (fragment != null) {
            return fragment.getContext();
        }
        return null;
    }

    public final <T extends AbstractC360950Dyk> T LIZ(KClass<? extends AbstractC360950Dyk> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.LIZLLL.containsKey(clazz)) {
            AbstractC360950Dyk abstractC360950Dyk = this.LIZLLL.get(clazz);
            if (!(abstractC360950Dyk instanceof AbstractC360950Dyk)) {
                return null;
            }
            return (T) abstractC360950Dyk;
        }
        Function0<AbstractC360950Dyk> function0 = this.LJ.get(clazz);
        if (function0 == null || (t2 = (T) function0.invoke()) == null) {
            return null;
        }
        this.LIZLLL.put(clazz, t2);
        LIZIZ(t2);
        return t2;
    }

    public final void LIZIZ(AbstractC360950Dyk abstractC360950Dyk) {
        Fragment fragment;
        Lifecycle lifecycle;
        NewCartActivity newCartActivity = this.LJFF;
        if ((newCartActivity != null && (lifecycle = newCartActivity.getLifecycle()) != null) || ((fragment = this.LIZJ) != null && (lifecycle = fragment.getLifecycle()) != null)) {
            int i = C358190DuI.LIZ[lifecycle.getCurrentState().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                abstractC360950Dyk.LJI();
                                abstractC360950Dyk.LJIIJ();
                                abstractC360950Dyk.LJIIIZ();
                                abstractC360950Dyk.LJIIIIZZ();
                                abstractC360950Dyk.LJIIJJI();
                                abstractC360950Dyk.LJII();
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        abstractC360950Dyk.LJI();
                        abstractC360950Dyk.LJIIJ();
                        abstractC360950Dyk.LJIIIZ();
                        return;
                    }
                    abstractC360950Dyk.LJI();
                    abstractC360950Dyk.LJIIJ();
                    return;
                }
                abstractC360950Dyk.LJI();
            }
        }
    }

    public final <T extends AbstractC360950Dyk> void LIZLLL(KClass<? extends AbstractC360950Dyk> clazz, Boolean bool, Function0<? extends T> func) {
        Function0<AbstractC360950Dyk> function0;
        AbstractC360950Dyk abstractC360950DykInvoke;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(func, "func");
        this.LJ.put(clazz, func);
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (function0 = this.LJ.get(clazz)) != null && (abstractC360950DykInvoke = function0.invoke()) != null) {
            this.LIZLLL.put(clazz, abstractC360950DykInvoke);
            LIZIZ(abstractC360950DykInvoke);
        }
    }

    public C360930Dyi(CartViewModel viewModel, NewCartActivity newCartActivity, C359780Dwr params, Fragment fragment) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = viewModel;
        this.LIZIZ = params;
        this.LIZJ = fragment;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = newCartActivity;
        if ((newCartActivity != null && (lifecycle = newCartActivity.getLifecycle()) != null) || (fragment != null && (lifecycle = fragment.getLifecycle()) != null)) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Dyj
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_CREATE) {
                        onCreate();
                        return;
                    }
                    if (event == Lifecycle.Event.ON_START) {
                        onStart();
                        return;
                    }
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                        return;
                    }
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public final void onCreate() {
                    Collection<AbstractC360950Dyk> collectionValues = this.a.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (AbstractC360950Dyk abstractC360950Dyk : collectionValues) {
                        if (abstractC360950Dyk != null) {
                            abstractC360950Dyk.LJI();
                        }
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Collection<AbstractC360950Dyk> collectionValues = this.a.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (AbstractC360950Dyk abstractC360950Dyk : collectionValues) {
                        if (abstractC360950Dyk != null) {
                            abstractC360950Dyk.LJII();
                        }
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    Collection<AbstractC360950Dyk> collectionValues = this.a.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (AbstractC360950Dyk abstractC360950Dyk : collectionValues) {
                        if (abstractC360950Dyk != null) {
                            abstractC360950Dyk.LJIIIIZZ();
                        }
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    Collection<AbstractC360950Dyk> collectionValues = this.a.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (AbstractC360950Dyk abstractC360950Dyk : collectionValues) {
                        if (abstractC360950Dyk != null) {
                            abstractC360950Dyk.LJIIIZ();
                        }
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                    Collection<AbstractC360950Dyk> collectionValues = this.a.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (AbstractC360950Dyk abstractC360950Dyk : collectionValues) {
                        if (abstractC360950Dyk != null) {
                            abstractC360950Dyk.LJIIJ();
                        }
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    Collection<AbstractC360950Dyk> collectionValues = this.a.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (AbstractC360950Dyk abstractC360950Dyk : collectionValues) {
                        if (abstractC360950Dyk != null) {
                            abstractC360950Dyk.LJIIJJI();
                        }
                    }
                }
            });
        }
    }
}
