package com.bytedance.android.ec.opt.asyncInflate;

import android.app.Activity;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.opt.asyncInflate.AsyncCacheInflaterImpl;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class AsyncCacheInflaterImpl implements ICachedAsyncInflater {
    public final Activity a;
    public final ConcurrentHashMap<Object, CopyOnWriteArraySet<View>> b;
    public final ConcurrentHashMap<Object, CopyOnWriteArraySet<View>> c;
    public final ConcurrentHashMap<Object, CopyOnWriteArraySet<View>> d;
    public final ConcurrentHashMap<Object, CopyOnWriteArraySet<View>> e;
    public final Map<String, Integer> f;
    public final Map<Object, String> g;
    public final Map<String, Set<Object>> h;
    public final Map<String, ICachedAsyncInflater.ViewCreator> i;
    public final Map<String, Task> j;
    public final Lazy k;

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        destroy();
    }

    public final class InflateTransactionImpl implements CachedInflateTransaction, Task {
        public CallbackRunnable _d_p;
        public final Lazy a;
        public final Lazy b;
        public final List<Pair<Object, Integer>> c = new ArrayList();
        public final String d = toString();

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(String target, int i, ICachedAsyncInflater.ViewCreator viewCreator) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
            AsyncCacheInflaterImpl.this.g.put(target, target);
            ((ArrayList) this.c).add(TuplesKt.to(target, Integer.valueOf(i)));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(target);
            AsyncCacheInflaterImpl.this.i.put(target, viewCreator);
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(String target, int i, String name, ICachedAsyncInflater.ViewCreator viewCreator) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
            AsyncCacheInflaterImpl.this.g.put(target, name);
            ((ArrayList) this.c).add(TuplesKt.to(target, Integer.valueOf(i)));
            AsyncCacheInflaterImpl.this.i.put(target, viewCreator);
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(target);
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asynctask.Task
        public final IReady policy() {
            return Policy.Companion.get().timeliness().heavy();
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final String commit() {
            AsyncCacheInflaterImpl.this.j.put(this.d, this);
            ShoppingAsyncTask.INSTANCE.run(this);
            return this.d;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ICachedAsyncInflater.ViewCreator viewCreator;
            if (AsyncCacheInflaterImpl.this.a.isFinishing()) {
                return;
            }
            System.out.println((Object) "[Django] >> AsyncCacheInflater: async cached inflate");
            List<Pair<Object, Integer>> list = this.c;
            AsyncCacheInflaterImpl asyncCacheInflaterImpl = AsyncCacheInflaterImpl.this;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object first = pair.getFirst();
                int iIntValue = ((Number) pair.getSecond()).intValue();
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) AsyncCacheInflaterImpl.LIZIZ(asyncCacheInflaterImpl.b, first, new CopyOnWriteArraySet());
                if (first instanceof Integer) {
                    for (int i = 0; i < iIntValue; i++) {
                        try {
                            copyOnWriteArraySet.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.a.getValue(), ((Number) first).intValue(), (FrameLayout) this.b.getValue(), false));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.op.asy3.asy7", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[Django] >> AsyncCacheInflater: async cached inflate error: ");
                            sb.append(e);
                            System.out.println((Object) StringBuilderCache.release(sb));
                        }
                    }
                } else if ((first instanceof String) && (viewCreator = (ICachedAsyncInflater.ViewCreator) ((LinkedHashMap) asyncCacheInflaterImpl.i).get(first)) != null) {
                    for (int i2 = 0; i2 < iIntValue; i2++) {
                        try {
                            copyOnWriteArraySet.add(viewCreator.createView(asyncCacheInflaterImpl.a));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.e.op.asy3.asy7", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[Django] >> AsyncCacheInflater: async cached inflate error: ");
                            sb2.append(e2);
                            System.out.println((Object) StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
        }

        public InflateTransactionImpl() {
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(AsyncCacheInflaterImpl.this, 52));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(AsyncCacheInflaterImpl.this, 51));
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(int i) {
            AsyncCacheInflaterImpl.this.g.put(Integer.valueOf(i), "");
            ((ArrayList) this.c).add(TuplesKt.to(Integer.valueOf(i), 1));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(Integer.valueOf(i));
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(int i, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            AsyncCacheInflaterImpl.this.g.put(Integer.valueOf(i), name);
            ((ArrayList) this.c).add(TuplesKt.to(Integer.valueOf(i), 1));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(Integer.valueOf(i));
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final String commit(String business, int i) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(business, "business");
            Integer num = (Integer) ((LinkedHashMap) AsyncCacheInflaterImpl.this.f).get(business);
            if (num != null && (iIntValue = num.intValue()) != -1) {
                i = iIntValue;
            } else {
                AsyncCacheInflaterImpl.this.f.put(business, Integer.valueOf(i));
            }
            if (i > 0) {
                AsyncCacheInflaterImpl.this.j.put(this.d, this);
                ShoppingAsyncTask.INSTANCE.run(this);
                AsyncCacheInflaterImpl.this.f.put(business, Integer.valueOf(i - 1));
                return this.d;
            }
            return "";
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(int i, int i2) {
            AsyncCacheInflaterImpl.this.g.put(Integer.valueOf(i), "");
            ((ArrayList) this.c).add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(Integer.valueOf(i));
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(String target, ICachedAsyncInflater.ViewCreator viewCreator) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
            AsyncCacheInflaterImpl.this.g.put(target, target);
            ((ArrayList) this.c).add(TuplesKt.to(target, 1));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(target);
            AsyncCacheInflaterImpl.this.i.put(target, viewCreator);
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(int i, int i2, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            AsyncCacheInflaterImpl.this.g.put(Integer.valueOf(i), name);
            ((ArrayList) this.c).add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(Integer.valueOf(i));
            return this;
        }

        @Override // com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction
        public final CachedInflateTransaction addTarget(String target, String name, ICachedAsyncInflater.ViewCreator viewCreator) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
            AsyncCacheInflaterImpl.this.g.put(target, name);
            ((ArrayList) this.c).add(TuplesKt.to(target, 1));
            ((Set) AsyncCacheInflaterImpl.LIZIZ(AsyncCacheInflaterImpl.this.h, this.d, new LinkedHashSet())).add(target);
            AsyncCacheInflaterImpl.this.i.put(target, viewCreator);
            return this;
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public CachedInflateTransaction asyncInflate() {
        return new InflateTransactionImpl();
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public void destroy() {
        System.out.println((Object) "[Django] >> AsyncCacheInflater: destroy");
        for (Task task : ((LinkedHashMap) this.j).values()) {
            ShoppingAsyncTask shoppingAsyncTask = ShoppingAsyncTask.INSTANCE;
            shoppingAsyncTask.getClass();
            if (task != null) {
                shoppingAsyncTask.getClass();
                ShoppingAsyncTask.LIZ(task, 1);
            }
        }
        ((LinkedHashMap) this.j).clear();
        ((LinkedHashMap) this.i).clear();
        ((LinkedHashMap) this.f).clear();
        ((LinkedHashMap) this.g).clear();
        ((LinkedHashMap) this.h).clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public void destroy(List<String> commitIds) {
        Intrinsics.checkNotNullParameter(commitIds, "commitIds");
        Iterator<T> it = commitIds.iterator();
        while (it.hasNext()) {
            destroy((String) it.next());
        }
    }

    public AsyncCacheInflaterImpl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
        this.e = new ConcurrentHashMap<>();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy((AsyncCacheInflaterImpl$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.opt.asyncInflate.AsyncCacheInflaterImpl$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AsyncCacheInflaterImpl$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.k = lazy;
        if (activity instanceof LifecycleOwner) {
            ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.0Dcs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LifecycleOwner) this.a.a).getLifecycle().addObserver(this.a);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(View view) {
        List listEmptyList;
        if (view instanceof ICachedAsyncInflater.RecycledView) {
            ((ICachedAsyncInflater.RecycledView) view).recycle();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
            }
            listEmptyList = CollectionsKt___CollectionsKt.toList(arrayList);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            LIZ((View) it2.next());
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public void destroy(String commitId) {
        Intrinsics.checkNotNullParameter(commitId, "commitId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Django] >> AsyncCacheInflater: destroy id ");
        sb.append(commitId);
        System.out.println((Object) StringBuilderCache.release(sb));
        Task task = (Task) ((LinkedHashMap) this.j).get(commitId);
        if (task != null) {
            ShoppingAsyncTask shoppingAsyncTask = ShoppingAsyncTask.INSTANCE;
            shoppingAsyncTask.getClass();
            shoppingAsyncTask.getClass();
            ShoppingAsyncTask.LIZ(task, 1);
        }
        Set set = (Set) ((LinkedHashMap) this.h).get(commitId);
        if (set != null) {
            for (Object obj : set) {
                this.b.remove(obj);
                this.c.remove(obj);
                this.d.remove(obj);
                this.e.remove(obj);
            }
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public int getViewCount(Object layoutId) {
        int size;
        int size2;
        int size3;
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        CopyOnWriteArraySet<View> copyOnWriteArraySet = this.b.get(layoutId);
        int size4 = 0;
        if (copyOnWriteArraySet != null) {
            size = copyOnWriteArraySet.size();
        } else {
            size = 0;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet2 = this.c.get(layoutId);
        if (copyOnWriteArraySet2 != null) {
            size2 = copyOnWriteArraySet2.size();
        } else {
            size2 = 0;
        }
        int i = size + size2;
        CopyOnWriteArraySet<View> copyOnWriteArraySet3 = this.d.get(layoutId);
        if (copyOnWriteArraySet3 != null) {
            size3 = copyOnWriteArraySet3.size();
        } else {
            size3 = 0;
        }
        int i2 = i + size3;
        CopyOnWriteArraySet<View> copyOnWriteArraySet4 = this.e.get(layoutId);
        if (copyOnWriteArraySet4 != null) {
            size4 = copyOnWriteArraySet4.size();
        }
        return i2 + size4;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public boolean hasView(Object layoutId) {
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        CopyOnWriteArraySet<View> copyOnWriteArraySet = this.b.get(layoutId);
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            CopyOnWriteArraySet<View> copyOnWriteArraySet2 = this.c.get(layoutId);
            if (copyOnWriteArraySet2 == null || copyOnWriteArraySet2.isEmpty()) {
                CopyOnWriteArraySet<View> copyOnWriteArraySet3 = this.d.get(layoutId);
                if (copyOnWriteArraySet3 == null || copyOnWriteArraySet3.isEmpty()) {
                    CopyOnWriteArraySet<View> copyOnWriteArraySet4 = this.e.get(layoutId);
                    if (copyOnWriteArraySet4 == null || copyOnWriteArraySet4.isEmpty()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void LIZJ(View view, final Object obj) {
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Dcq
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(final View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Django] >> AsyncCacheInflater: ");
                sb.append(v);
                sb.append(" has detached from window, its parent is ");
                sb.append(v.getParent());
                System.out.println((Object) StringBuilderCache.release(sb));
                if (!(v.getParent() instanceof RecyclerView)) {
                    if (v instanceof ICachedAsyncInflater.RecycledView) {
                        if (((CopyOnWriteArraySet) AsyncCacheInflaterImpl.LIZIZ(this.a.d, obj, new CopyOnWriteArraySet())).add(v)) {
                            this.a.getClass();
                            AsyncCacheInflaterImpl.LIZ(v);
                        }
                    } else {
                        ((CopyOnWriteArraySet) AsyncCacheInflaterImpl.LIZIZ(this.a.e, obj, new CopyOnWriteArraySet())).add(v);
                    }
                } else {
                    Handler handler = (Handler) this.a.k.getValue();
                    final AsyncCacheInflaterImpl asyncCacheInflaterImpl = this.a;
                    final Object obj2 = obj;
                    handler.post(new Runnable() { // from class: X.0Dcr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewParent parent = v.getParent();
                            if ((parent instanceof RecyclerView) && !((RecyclerView) parent).isAttachedToWindow()) {
                                boolean zAdd = ((CopyOnWriteArraySet) AsyncCacheInflaterImpl.LIZIZ(asyncCacheInflaterImpl.c, obj2, new CopyOnWriteArraySet())).add(v);
                                View view2 = v;
                                if ((view2 instanceof ICachedAsyncInflater.RecycledView) && zAdd) {
                                    asyncCacheInflaterImpl.getClass();
                                    AsyncCacheInflaterImpl.LIZ(view2);
                                }
                            }
                        }
                    });
                }
                v.removeOnAttachStateChangeListener(this);
            }
        });
    }

    public static View LIZLLL(CopyOnWriteArraySet copyOnWriteArraySet, boolean z) {
        View view;
        ViewGroup viewGroup;
        if (copyOnWriteArraySet.size() == 0 || (view = (View) CollectionsKt___CollectionsKt.firstOrNull(copyOnWriteArraySet)) == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (z && parent != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        copyOnWriteArraySet.remove(view);
        return view;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public View getView(String layoutId, ICachedAsyncInflater.ViewCreator viewCreator) throws Exception {
        View viewLIZLLL;
        View viewLIZLLL2;
        View viewLIZLLL3;
        View viewLIZLLL4;
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        CopyOnWriteArraySet<View> copyOnWriteArraySet = this.b.get(layoutId);
        if (copyOnWriteArraySet != null && (viewLIZLLL4 = LIZLLL(copyOnWriteArraySet, false)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Django] >> AsyncCacheInflater: preloadViewCaches has view, name = ");
            sb.append((String) ((LinkedHashMap) this.g).get(layoutId));
            System.out.println((Object) StringBuilderCache.release(sb));
            LIZJ(viewLIZLLL4, layoutId);
            return viewLIZLLL4;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet2 = this.c.get(layoutId);
        if (copyOnWriteArraySet2 != null && (viewLIZLLL3 = LIZLLL(copyOnWriteArraySet2, true)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Django] >> AsyncCacheInflater: viewHolderItemViewCaches has view, name = ");
            sb2.append((String) ((LinkedHashMap) this.g).get(layoutId));
            System.out.println((Object) StringBuilderCache.release(sb2));
            LIZJ(viewLIZLLL3, layoutId);
            return viewLIZLLL3;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet3 = this.d.get(layoutId);
        if (copyOnWriteArraySet3 != null && (viewLIZLLL2 = LIZLLL(copyOnWriteArraySet3, true)) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[Django] >> AsyncCacheInflater: statefulViewCaches has view, name = ");
            sb3.append((String) ((LinkedHashMap) this.g).get(layoutId));
            System.out.println((Object) StringBuilderCache.release(sb3));
            LIZJ(viewLIZLLL2, layoutId);
            return viewLIZLLL2;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet4 = this.e.get(layoutId);
        if (copyOnWriteArraySet4 != null && (viewLIZLLL = LIZLLL(copyOnWriteArraySet4, true)) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[Django] >> AsyncCacheInflater: statelessViewCaches has view, name = ");
            sb4.append((String) ((LinkedHashMap) this.g).get(layoutId));
            System.out.println((Object) StringBuilderCache.release(sb4));
            LIZJ(viewLIZLLL, layoutId);
            return viewLIZLLL;
        }
        if (this.g.containsKey(layoutId)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[Django] >> AsyncCacheInflater: no view, name = ");
            sb5.append((String) ((LinkedHashMap) this.g).get(layoutId));
            System.out.println((Object) StringBuilderCache.release(sb5));
        }
        if (viewCreator != null) {
            View viewCreateView = viewCreator.createView(this.a);
            if (this.g.containsKey(layoutId)) {
                LIZJ(viewCreateView, layoutId);
            }
            return viewCreateView;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[Django] >> AsyncCacheInflater: no view and no viewCreator, name = ");
        sb6.append((String) ((LinkedHashMap) this.g).get(layoutId));
        throw new Exception(StringBuilderCache.release(sb6));
    }

    public static Object LIZIZ(Map map, Object obj, Object obj2) {
        Object obj3 = map.get(obj);
        if (obj3 == null) {
            map.put(obj, obj2);
            return obj2;
        }
        return obj3;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater
    public View getView(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        View viewLIZLLL;
        View viewLIZLLL2;
        View viewLIZLLL3;
        View viewLIZLLL4;
        CopyOnWriteArraySet<View> copyOnWriteArraySet = this.b.get(Integer.valueOf(i));
        if (copyOnWriteArraySet != null && (viewLIZLLL4 = LIZLLL(copyOnWriteArraySet, false)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Django] >> AsyncCacheInflater: preloadViewCaches has view, name = ");
            sb.append((String) ((LinkedHashMap) this.g).get(Integer.valueOf(i)));
            System.out.println((Object) StringBuilderCache.release(sb));
            LIZJ(viewLIZLLL4, Integer.valueOf(i));
            if (viewGroup != null && z) {
                viewGroup.addView(viewLIZLLL4);
                return viewGroup;
            }
            return viewLIZLLL4;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet2 = this.c.get(Integer.valueOf(i));
        if (copyOnWriteArraySet2 != null && (viewLIZLLL3 = LIZLLL(copyOnWriteArraySet2, true)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Django] >> AsyncCacheInflater: viewHolderItemViewCaches has view, name = ");
            sb2.append((String) ((LinkedHashMap) this.g).get(Integer.valueOf(i)));
            System.out.println((Object) StringBuilderCache.release(sb2));
            LIZJ(viewLIZLLL3, Integer.valueOf(i));
            return viewLIZLLL3;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet3 = this.d.get(Integer.valueOf(i));
        if (copyOnWriteArraySet3 != null && (viewLIZLLL2 = LIZLLL(copyOnWriteArraySet3, true)) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[Django] >> AsyncCacheInflater: statefulViewCaches has view, name = ");
            sb3.append((String) ((LinkedHashMap) this.g).get(Integer.valueOf(i)));
            System.out.println((Object) StringBuilderCache.release(sb3));
            LIZJ(viewLIZLLL2, Integer.valueOf(i));
            if (viewGroup != null && z) {
                viewGroup.addView(viewLIZLLL2);
                return viewGroup;
            }
            return viewLIZLLL2;
        }
        CopyOnWriteArraySet<View> copyOnWriteArraySet4 = this.e.get(Integer.valueOf(i));
        if (copyOnWriteArraySet4 != null && (viewLIZLLL = LIZLLL(copyOnWriteArraySet4, true)) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[Django] >> AsyncCacheInflater: statelessViewCaches has view, name = ");
            sb4.append((String) ((LinkedHashMap) this.g).get(Integer.valueOf(i)));
            System.out.println((Object) StringBuilderCache.release(sb4));
            LIZJ(viewLIZLLL, Integer.valueOf(i));
            if (viewGroup != null && z) {
                viewGroup.addView(viewLIZLLL);
                return viewGroup;
            }
            return viewLIZLLL;
        }
        if (this.g.containsKey(Integer.valueOf(i))) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[Django] >> AsyncCacheInflater: no view, name = ");
            sb5.append((String) ((LinkedHashMap) this.g).get(Integer.valueOf(i)));
            System.out.println((Object) StringBuilderCache.release(sb5));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a).cloneInContext(this.a), i, viewGroup, false);
        if (this.g.containsKey(Integer.valueOf(i))) {
            Integer numValueOf = Integer.valueOf(i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, numValueOf);
        }
        if (viewGroup != null && z) {
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewGroup;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
