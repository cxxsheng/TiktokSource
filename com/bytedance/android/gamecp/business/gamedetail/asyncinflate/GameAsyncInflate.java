package com.bytedance.android.gamecp.business.gamedetail.asyncinflate;

import X.InterfaceC822990WAc;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GameAsyncInflate {
    public static final ConcurrentHashMap<Context, WeakReference<InterfaceC822990WAc>> LIZ = new ConcurrentHashMap<>();

    public static final class AsyncInflaterImpl implements InterfaceC822990WAc {
        public final Context a;
        public final ConcurrentHashMap<Integer, View> b;

        @Override // X.InterfaceC822990WAc
        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            this.b.clear();
        }

        @Override // X.InterfaceC822990WAc
        public final InflateTransactionImpl r11() {
            return new InflateTransactionImpl();
        }

        public final class InflateTransactionImpl {
            public final LayoutInflater LIZ;
            public final FrameLayout LIZIZ;
            public final List<Integer> LIZJ = new ArrayList();

            public final void LIZIZ() {
                ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS545S0200000_20(this, AsyncInflaterImpl.this, 2), 31, null);
            }

            public final InflateTransactionImpl LIZ(int i) {
                ((ArrayList) this.LIZJ).add(Integer.valueOf(i));
                return this;
            }

            public InflateTransactionImpl() {
                this.LIZ = LayoutInflater.from(AsyncInflaterImpl.this.a).cloneInContext(AsyncInflaterImpl.this.a);
                this.LIZIZ = new FrameLayout(AsyncInflaterImpl.this.a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AsyncInflaterImpl(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = context;
            this.b = new ConcurrentHashMap<>();
            if (context instanceof LifecycleOwner) {
                ((LifecycleOwner) context).getLifecycle().addObserver(this);
            }
        }

        @Override // X.InterfaceC822990WAc
        public final View getView(int i, ViewGroup viewGroup, boolean z) {
            View viewRemove = this.b.remove(Integer.valueOf(i));
            if (viewRemove != null) {
                if (viewGroup != null && z) {
                    viewGroup.addView(viewRemove);
                    return viewGroup;
                }
                return viewRemove;
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC822990WAc LIZ(Context context) {
        InterfaceC822990WAc asyncInflaterImpl;
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap<Context, WeakReference<InterfaceC822990WAc>> concurrentHashMap = LIZ;
        WeakReference<InterfaceC822990WAc> weakReference = concurrentHashMap.get(context);
        if (weakReference == null || (asyncInflaterImpl = weakReference.get()) == null) {
            asyncInflaterImpl = new AsyncInflaterImpl(context);
            concurrentHashMap.put(context, new WeakReference<>(asyncInflaterImpl));
            if (context instanceof LifecycleOwner) {
                Lifecycle lifecycle = ((LifecycleOwner) context).getLifecycle();
                final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(context, 7);
                lifecycle.addObserver(new ByteXGenericLifecycleObserver(aLambdaS851S0100000_20) { // from class: X.0WAd
                    public final Function0<Unit> a;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        this.a.invoke();
                    }

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS851S0100000_20, "onActivityDestroy");
                        this.a = aLambdaS851S0100000_20;
                    }
                });
            }
        }
        return asyncInflaterImpl;
    }
}
