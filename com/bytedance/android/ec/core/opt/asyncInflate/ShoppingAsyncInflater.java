package com.bytedance.android.ec.core.opt.asyncInflate;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl;
import com.bytedance.android.ec.opt.asyncInflate.ILifecycleInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShoppingAsyncInflater implements ILifecycleInflater {
    public static final Companion Companion = new Companion();
    public static final Map<Activity, ShoppingAsyncInflater> d = new LinkedHashMap();
    public final AsyncInflaterImpl a;
    public final Activity b;
    public final Context c;

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public InflateTransaction asyncInflate() {
        AsyncInflaterImpl asyncInflaterImpl = this.a;
        if (asyncInflaterImpl != null) {
            return asyncInflaterImpl.asyncInflate();
        }
        return new InflateTransaction() { // from class: X.0DU2
            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i) {
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i, int i2) {
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i, int i2, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final void commit() {
            }
        };
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ILifecycleInflater
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Activity activity = this.b;
        if (activity != null) {
            Companion.getClass();
            d.remove(activity);
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public final InflateTransaction syncInflate() {
        AsyncInflaterImpl asyncInflaterImpl = this.a;
        if (asyncInflaterImpl != null) {
            return asyncInflaterImpl.syncInflate();
        }
        return new InflateTransaction() { // from class: X.0DU3
            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i) {
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i, int i2) {
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i, int i2, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final InflateTransaction addTarget(int i, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
            public final void commit() {
            }
        };
    }

    /* loaded from: classes52.dex */
    public static final class Companion {
        public final void destroy(Context context) {
            if (context == null) {
                return;
            }
            Activity activity = PluginHelper.getActivity(context);
            Intrinsics.checkNotNull(activity);
            ShoppingAsyncInflater.d.remove(activity);
        }

        public final ShoppingAsyncInflater get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final Activity activity = PluginHelper.getActivity(context);
            if (activity instanceof LifecycleOwner) {
                Map<Activity, ShoppingAsyncInflater> map = ShoppingAsyncInflater.d;
                ShoppingAsyncInflater shoppingAsyncInflater = (ShoppingAsyncInflater) ((LinkedHashMap) map).get(activity);
                if (shoppingAsyncInflater == null) {
                    final ShoppingAsyncInflater shoppingAsyncInflater2 = new ShoppingAsyncInflater(new AsyncInflaterImpl(activity), activity, context);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ShoppingAsyncInflater$Companion_get");
                    transmitHandler.post(new Runnable() { // from class: X.0BO8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((LifecycleOwner) activity).getLifecycle().addObserver(shoppingAsyncInflater2);
                        }
                    });
                    map.put(activity, shoppingAsyncInflater2);
                    return shoppingAsyncInflater2;
                }
                return shoppingAsyncInflater;
            }
            return new ShoppingAsyncInflater(null, null, context);
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public int getViewCount(int i) {
        AsyncInflaterImpl asyncInflaterImpl = this.a;
        if (asyncInflaterImpl != null) {
            return asyncInflaterImpl.getViewCount(i);
        }
        return 1;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public boolean hasView(int i) {
        AsyncInflaterImpl asyncInflaterImpl = this.a;
        if (asyncInflaterImpl != null) {
            return asyncInflaterImpl.hasView(i);
        }
        return false;
    }

    public ShoppingAsyncInflater(AsyncInflaterImpl asyncInflaterImpl, Activity activity, Context context) {
        this.a = asyncInflaterImpl;
        this.b = activity;
        this.c = context;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public View getView(int i, ViewGroup viewGroup, boolean z) {
        View view;
        AsyncInflaterImpl asyncInflaterImpl = this.a;
        if (asyncInflaterImpl == null || (view = asyncInflaterImpl.getView(i, viewGroup, z)) == null) {
            return PluginResourcesKt.inflate(this.c, i, viewGroup, z);
        }
        return view;
    }
}
