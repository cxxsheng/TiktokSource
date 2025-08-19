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
import com.bytedance.android.ec.opt.asyncInflate.AsyncCacheInflaterImpl;
import com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShoppingAsyncCacheInflater implements ICachedAsyncInflater {
    public static final Companion Companion = new Companion();
    public static final Map<Activity, ShoppingAsyncCacheInflater> d = new LinkedHashMap();
    public final AsyncCacheInflaterImpl a;
    public final Activity b;
    public final Context c;

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public void destroy() {
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            asyncCacheInflaterImpl.destroy();
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public CachedInflateTransaction asyncInflate() {
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            return asyncCacheInflaterImpl.asyncInflate();
        }
        return new CachedInflateTransaction() { // from class: X.0Dcu
            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(int i) {
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(int i, int i2) {
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(int i, int i2, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(int i, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(String target, int i, ICachedAsyncInflater.ViewCreator viewCreator) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(String target, int i, String name, ICachedAsyncInflater.ViewCreator viewCreator) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(String target, ICachedAsyncInflater.ViewCreator viewCreator) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final CachedInflateTransaction addTarget(String target, String name, ICachedAsyncInflater.ViewCreator viewCreator) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
                return this;
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final String commit() {
                return "";
            }

            @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
            public final String commit(String business, int i) {
                Intrinsics.checkNotNullParameter(business, "business");
                return "";
            }
        };
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            asyncCacheInflaterImpl.onDestroy();
        }
        Activity activity = this.b;
        if (activity != null) {
            Companion.getClass();
            d.remove(activity);
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public final void destroy(List<String> commitIds) {
        Intrinsics.checkNotNullParameter(commitIds, "commitIds");
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            asyncCacheInflaterImpl.destroy(commitIds);
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public int getViewCount(Object layoutId) {
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            return asyncCacheInflaterImpl.getViewCount(layoutId);
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public final boolean hasView(Object layoutId) {
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            return asyncCacheInflaterImpl.hasView(layoutId);
        }
        return false;
    }

    public static final class Companion {
        public final void destroy(Context context) {
            Activity activity;
            if (context != null && (activity = PluginHelper.getActivity(context)) != null) {
                ShoppingAsyncCacheInflater.Companion.getClass();
                ShoppingAsyncCacheInflater.d.remove(activity);
            }
        }

        public final ShoppingAsyncCacheInflater get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final Activity activity = PluginHelper.getActivity(context);
            if (activity instanceof LifecycleOwner) {
                Map<Activity, ShoppingAsyncCacheInflater> map = ShoppingAsyncCacheInflater.d;
                ShoppingAsyncCacheInflater shoppingAsyncCacheInflater = (ShoppingAsyncCacheInflater) ((LinkedHashMap) map).get(activity);
                if (shoppingAsyncCacheInflater == null) {
                    final ShoppingAsyncCacheInflater shoppingAsyncCacheInflater2 = new ShoppingAsyncCacheInflater(new AsyncCacheInflaterImpl(activity), activity, context);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ShoppingAsyncCacheInflater$Companion_get");
                    transmitHandler.post(new Runnable() { // from class: X.0Dct
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((LifecycleOwner) activity).getLifecycle().addObserver(shoppingAsyncCacheInflater2);
                        }
                    });
                    map.put(activity, shoppingAsyncCacheInflater2);
                    return shoppingAsyncCacheInflater2;
                }
                return shoppingAsyncCacheInflater;
            }
            return new ShoppingAsyncCacheInflater(null, null, context);
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public final void destroy(String commitId) {
        Intrinsics.checkNotNullParameter(commitId, "commitId");
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null) {
            asyncCacheInflaterImpl.destroy(commitId);
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public View getView(String layoutId, ICachedAsyncInflater.ViewCreator viewCreator) throws Exception {
        View viewCreateView;
        View view;
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl != null && (view = asyncCacheInflaterImpl.getView(layoutId, viewCreator)) != null) {
            return view;
        }
        Activity activity = this.b;
        if (activity != null && viewCreator != null && (viewCreateView = viewCreator.createView(activity)) != null) {
            return viewCreateView;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Django] >> AsyncCacheInflater: no view and no viewCreator, name = ");
        sb.append(layoutId);
        sb.append(", activity = ");
        sb.append(this.b);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public ShoppingAsyncCacheInflater(AsyncCacheInflaterImpl asyncCacheInflaterImpl, Activity activity, Context context) {
        this.a = asyncCacheInflaterImpl;
        this.b = activity;
        this.c = context;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public View getView(int i, ViewGroup viewGroup, boolean z) {
        View view;
        AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
        if (asyncCacheInflaterImpl == null || (view = asyncCacheInflaterImpl.getView(i, viewGroup, z)) == null) {
            return PluginResourcesKt.inflate(this.c, i, viewGroup, z);
        }
        return view;
    }
}
