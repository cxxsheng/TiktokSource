package com.bytedance.android.ec.opt.asyncInflate;

import X.C344040DTz;
import android.app.Activity;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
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
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AsyncInflaterImpl implements ILifecycleInflater {
    public final Activity a;
    public final ConcurrentHashMap<Integer, LinkedList<View>> b;
    public final ConcurrentHashMap<Integer, Integer> c;
    public final Map<Integer, String> d;
    public final List<Task> e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public InflateTransaction asyncInflate() {
        return new C344040DTz(this, true, false);
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public InflateTransaction syncInflate() {
        return new C344040DTz(this, false, false);
    }

    public final class InflateTask implements Task {
        public CallbackRunnable _d_p;
        public final C344040DTz a;
        public final Lazy b;
        public final Lazy c;
        public final /* synthetic */ AsyncInflaterImpl d;

        @Override // com.bytedance.android.ec.opt.asynctask.Task
        public final IReady policy() {
            return Policy.Companion.get().timeliness().heavy();
        }

        @Override // java.lang.Runnable
        public final void run() {
            String strRelease;
            int iIntValue;
            if (this.d.a.isFinishing()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                try {
                    System.out.println((Object) "Django: Task: async inflate");
                    C344040DTz c344040DTz = this.a;
                    AsyncInflaterImpl asyncInflaterImpl = this.d;
                    for (Pair<Integer, Integer> pair : c344040DTz.LIZJ) {
                        Integer first = pair.getFirst();
                        int iIntValue2 = pair.getSecond().intValue();
                        int iIntValue3 = first.intValue();
                        Integer num = asyncInflaterImpl.c.get(Integer.valueOf(iIntValue3));
                        if (num != null && (iIntValue = num.intValue()) > 0) {
                            asyncInflaterImpl.c.put(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue - 1));
                            System.out.println((Object) "Django: Task: first: dirty id");
                        } else {
                            LinkedList<View> linkedList = asyncInflaterImpl.b.get(Integer.valueOf(iIntValue3));
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                                asyncInflaterImpl.b.put(Integer.valueOf(iIntValue3), linkedList);
                            }
                            for (int i = 0; i < iIntValue2; i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.b.getValue(), iIntValue3, (FrameLayout) this.c.getValue(), false);
                                synchronized (linkedList) {
                                    linkedList.offer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                }
                            }
                        }
                    }
                    for (Map.Entry<Integer, Integer> entry : this.d.c.entrySet()) {
                        LinkedList<View> linkedList2 = this.d.b.get(entry.getKey());
                        if (linkedList2 != null && entry.getValue().intValue() > 0) {
                            int iIntValue4 = entry.getValue().intValue();
                            for (int i2 = 0; i2 < iIntValue4; i2++) {
                                synchronized (linkedList2) {
                                    System.out.println((Object) "Django: Task: double check: dirty id");
                                    linkedList2.poll();
                                }
                            }
                            this.d.c.put(entry.getKey(), Integer.valueOf(entry.getValue().intValue() - 1));
                        }
                    }
                    strRelease = "Django: Task: Transaction@" + this.a.hashCode() + " finished, duration = " + (SystemClock.elapsedRealtime() - jElapsedRealtime);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.op.asy3.asy16", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Django: async inflate: ");
                    sb.append(e);
                    System.out.println((Object) StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Django: Task: Transaction@");
                    sb2.append(this.a.hashCode());
                    sb2.append(" finished, duration = ");
                    sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    strRelease = StringBuilderCache.release(sb2);
                }
                System.out.println((Object) strRelease);
            } catch (Throwable th) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Django: Task: Transaction@");
                sb3.append(this.a.hashCode());
                sb3.append(" finished, duration = ");
                sb3.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                System.out.println((Object) StringBuilderCache.release(sb3));
                throw th;
            }
        }

        public InflateTask(final AsyncInflaterImpl asyncInflaterImpl, C344040DTz target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.d = asyncInflaterImpl;
            this.a = target;
            this.b = LazyKt__LazyJVMKt.lazy(new Function0<LayoutInflater>() { // from class: com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl$InflateTask$inflater$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ LayoutInflater invoke() {
                    return LayoutInflater.from(asyncInflaterImpl.a).cloneInContext(asyncInflaterImpl.a);
                }
            });
            this.c = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl$InflateTask$container$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ FrameLayout invoke() {
                    return new FrameLayout(asyncInflaterImpl.a);
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ILifecycleInflater
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        System.out.println((Object) "Django: AsyncInflate: destroy task");
        this.b.clear();
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            Task task = (Task) it.next();
            ShoppingAsyncTask shoppingAsyncTask = ShoppingAsyncTask.INSTANCE;
            shoppingAsyncTask.getClass();
            if (task != null) {
                shoppingAsyncTask.getClass();
                ShoppingAsyncTask.LIZ(task, 1);
            }
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public int getViewCount(int i) {
        int size;
        LinkedList<View> linkedList = this.b.get(Integer.valueOf(i));
        if (linkedList != null) {
            synchronized (linkedList) {
                size = linkedList.size();
            }
            return size;
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public boolean hasView(int i) {
        boolean z;
        LinkedList<View> linkedList = this.b.get(Integer.valueOf(i));
        if (linkedList != null) {
            synchronized (linkedList) {
                z = !linkedList.isEmpty();
            }
            return z;
        }
        return false;
    }

    public AsyncInflaterImpl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
        this.d = new LinkedHashMap();
        this.e = new ArrayList();
        Lazy lazy = LazyKt__LazyJVMKt.lazy((AsyncInflaterImpl$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AsyncInflaterImpl$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.f = lazy;
        this.g = LazyKt__LazyJVMKt.lazy((AsyncInflaterImpl$mAsyncInflateHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl$mAsyncInflateHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AsyncInflaterHandler");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "AsyncInflaterImpl$mAsyncInflateHandler$2_invoke");
                return transmitHandler;
            }
        });
        if (activity instanceof LifecycleOwner) {
            ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.0DU0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LifecycleOwner) this.a.a).getLifecycle().addObserver(this.a);
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater
    public View getView(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        LinkedList<View> linkedList = this.b.get(Integer.valueOf(i));
        if (linkedList != null) {
            synchronized (linkedList) {
                View viewPoll = linkedList.poll();
                if (viewPoll != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Django: AsyncInflate: has view, name = ");
                    sb.append((String) ((LinkedHashMap) this.d).get(Integer.valueOf(i)));
                    System.out.println((Object) StringBuilderCache.release(sb));
                    if (viewGroup != null && z) {
                        viewGroup.addView(viewPoll);
                    } else {
                        viewGroup = viewPoll;
                    }
                    return viewGroup;
                }
            }
        }
        if (this.d.containsKey(Integer.valueOf(i))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Django: AsyncInflate: no view, name = ");
            sb2.append((String) ((LinkedHashMap) this.d).get(Integer.valueOf(i)));
            System.out.println((Object) StringBuilderCache.release(sb2));
            Integer num = this.c.get(Integer.valueOf(i));
            if (num == null) {
                this.c.put(Integer.valueOf(i), 1);
            } else {
                this.c.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a).cloneInContext(this.a), i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
