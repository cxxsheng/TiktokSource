package X;

import X.C0FO4;
import X.C0FO5;
import X.C277740Anp;
import android.os.Looper;
import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;

/* renamed from: X.0FNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393440FNz {
    public static final /* synthetic */ C393440FNz LIZ = new C393440FNz();
    public static final C0FO2 LIZIZ = new InterfaceC393430FNy() { // from class: X.0FO2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v7, types: [T, X.0EdZ] */
        @Override // X.InterfaceC393430FNy
        public final Recomposer LIZ(final View view) {
            CoroutineContext value;
            CoroutineContext coroutineContextPlus;
            Lifecycle lifecycle;
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            if (emptyCoroutineContext.get(ContinuationInterceptor.Key) != null && emptyCoroutineContext.get(C0FO6.LIZLLL) != null) {
                coroutineContextPlus = emptyCoroutineContext;
            } else {
                Lazy<CoroutineContext> lazy = AndroidUiDispatcher.k;
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    value = AndroidUiDispatcher.k.getValue();
                } else {
                    value = AndroidUiDispatcher.l.get();
                    if (value == null) {
                        "no AndroidUiDispatcher for this thread".toString();
                        throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                    }
                }
                coroutineContextPlus = value.plus(emptyCoroutineContext);
            }
            C0FO6 c0fo6 = (C0FO6) coroutineContextPlus.get(C0FO6.LIZLLL);
            final C0FO5 c0fo5 = 0;
            if (c0fo6 != null) {
                C0FO5 c0fo52 = new C0FO5(c0fo6);
                C0FO4 c0fo4 = c0fo52.b;
                synchronized (c0fo4.LIZ) {
                    c0fo4.LIZLLL = false;
                    c0fo5 = c0fo52;
                }
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CoroutineContext.Element element = coroutineContextPlus.get(InterfaceC373180EdN.LJ);
            CoroutineContext.Element element2 = element;
            if (element == null) {
                ?? c373300EdZ = new C373300EdZ();
                objectRef.element = c373300EdZ;
                element2 = c373300EdZ;
            }
            if (c0fo5 != 0) {
                emptyCoroutineContext = c0fo5;
            }
            CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(emptyCoroutineContext).plus(element2);
            final Recomposer recomposer = new Recomposer(coroutineContextPlus2);
            recomposer.LJJIIJ();
            final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineContextPlus2);
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0FO8
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view2) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view2) {
                        view.removeOnAttachStateChangeListener(this);
                        recomposer.LJIJJ();
                    }
                });
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        int i = C277740Anp.LIZ[event.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        recomposer.LJIJJ();
                                        return;
                                    }
                                    return;
                                }
                                recomposer.LJJIIJ();
                                return;
                            }
                            C0FO5 c0fo53 = c0fo5;
                            if (c0fo53 != null) {
                                C0FO4 c0fo42 = c0fo53.b;
                                synchronized (c0fo42.LIZ) {
                                    if (!c0fo42.LIZ()) {
                                        List<Continuation<Unit>> list = c0fo42.LIZIZ;
                                        c0fo42.LIZIZ = c0fo42.LIZJ;
                                        c0fo42.LIZJ = list;
                                        c0fo42.LIZLLL = true;
                                        int size = list.size();
                                        for (int i2 = 0; i2 < size; i2++) {
                                            Continuation<Unit> continuation = list.get(i2);
                                            Unit unit = Unit.INSTANCE;
                                            Result.m1866constructorimpl(unit);
                                            continuation.resumeWith(unit);
                                        }
                                        list.clear();
                                    }
                                }
                            }
                            recomposer.LJJIJLIJ();
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(objectRef, recomposer, lifecycleOwner2, this, view, null), 1, null);
                    }
                });
                return recomposer;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ViewTreeLifecycleOwner not found from ");
            sb.append(view);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    };
}
