package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.VideoDetailLazyThreadOpt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EYW, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EYW<T, V> {
    public static final ExecutorService LJIIJJI;
    public static Executor LJIIL;
    public int LIZ;
    public final int LIZIZ;
    public final C1EYY<T, V> LIZJ;
    public final ViewGroup LIZLLL;
    public View LJ;
    public View LJFF;
    public V LJI;
    public Future<View> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final C1EYV LJIIJ;

    public final View LIZ() {
        View view = this.LJFF;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            return null;
        }
        return view;
    }

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LJFF = 60L;
        LJIIJJI = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public final void LIZJ(long j) {
        TimonTransmit.android_view_View_removeCallbacks(this.LIZLLL, this.LJIIJ);
        if (this.LJFF == null && -1 != this.LIZ && this.LIZLLL.isAttachedToWindow()) {
            TimonTransmit.android_view_View_postDelayed(this.LIZLLL, this.LJIIJ, j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postBindContent: ");
            sb.append(this.LIZ);
            CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(ViewGroup container) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(container, "container");
        if (!Intrinsics.areEqual(this.LIZLLL.getParent(), container)) {
            ViewParent parent = this.LIZLLL.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZLLL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.laz2.laz5", "ins8", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            container.addView(this.LIZLLL);
        }
        if (this.LJFF == null) {
            View viewLJIJJLI = this.LJ;
            if (viewLJIJJLI == null) {
                viewLJIJJLI = this.LIZJ.LJIJJLI(this.LIZIZ, container);
            }
            if (this.LJFF == null) {
                this.LJFF = viewLJIJJLI;
                this.LIZLLL.setTag(R.id.iii, viewLJIJJLI);
                this.LIZLLL.addView(viewLJIJJLI);
            }
            this.LJII = null;
        }
        if (this.LJFF == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        }
    }

    public final void LIZLLL(final long j, final ViewGroup parent) {
        Executor executor;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.LJFF == null) {
            if (this.LJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lazy preload start if: ");
                sb.append(this.LIZ);
                sb.append(" type: ");
                sb.append(this.LIZIZ);
                CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb));
                LIZJ(j);
                return;
            }
            if (this.LJII != null) {
                return;
            }
            Callable<T> callable = new Callable(this) { // from class: X.1EYX
                public final /* synthetic */ C1EYW<Object, V> a;

                {
                    this.a = this;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lazy preload start elseif: ");
                    sb2.append(this.a.LIZ);
                    sb2.append(" type: ");
                    sb2.append(this.a.LIZIZ);
                    CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb2));
                    C1EYW<Object, V> c1eyw = this.a;
                    c1eyw.LJ = c1eyw.LIZJ.LJIJJLI(c1eyw.LIZIZ, parent);
                    C1EYW<Object, V> c1eyw2 = this.a;
                    if (c1eyw2.LJIIIZ) {
                        c1eyw2.LIZJ(j);
                    }
                    View view = this.a.LJ;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cacheContent");
                        return null;
                    }
                    return view;
                }
            };
            this.LJIIIZ = true;
            Lazy lazy = VideoDetailLazyThreadOpt.LIZ;
            if (((Number) lazy.getValue()).intValue() != 0) {
                if (LJIIL == null) {
                    int iIntValue = ((Number) lazy.getValue()).intValue();
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            executor = null;
                        } else {
                            executor = new Executor() { // from class: X.19WF
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    C1F6P.LJ.LIZIZ().post(runnable);
                                }
                            };
                        }
                    } else {
                        executor = new Executor() { // from class: X.0ffs
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                C1179530ggu.LIZ.post(runnable);
                            }
                        };
                    }
                    LJIIL = executor;
                }
                FutureTask futureTask = new FutureTask(callable);
                this.LJII = futureTask;
                Executor executor2 = LJIIL;
                if (executor2 == null) {
                    return;
                }
                Intrinsics.checkNotNull(futureTask, "null cannot be cast to non-null type java.util.concurrent.FutureTask<android.view.View>");
                executor2.execute(futureTask);
                return;
            }
            this.LJII = LJIIJJI.submit(callable);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EYV] */
    public C1EYW(ViewGroup parent, int i, int i2, C1EYY<T, V> lazyItemHelper) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lazyItemHelper, "lazyItemHelper");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = lazyItemHelper;
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.LIZLLL = frameLayout;
        this.LJIIJ = new Runnable(this) { // from class: X.1EYV
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1EYW<T, V> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1EYW<T, V> c1eyw = this.a;
                    if (c1eyw.LJFF == null && -1 != c1eyw.LIZ && c1eyw.LIZLLL.isAttachedToWindow()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1EYW<T, V> c1eyw2 = this.a;
                        View view = c1eyw2.LJ;
                        View view2 = null;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cacheContent");
                            view = null;
                        }
                        if (c1eyw2.LJFF == null) {
                            c1eyw2.LJFF = view;
                            c1eyw2.LIZLLL.setTag(R.id.iii, view);
                            c1eyw2.LIZLLL.addView(view);
                        }
                        C1EYW<T, V> c1eyw3 = this.a;
                        c1eyw3.LIZ = c1eyw3.LIZ;
                        c1eyw3.LIZJ.LJIJJ(c1eyw3);
                        C1EYW<T, V> c1eyw4 = this.a;
                        C1EYY<T, V> c1eyy = c1eyw4.LIZJ;
                        View view3 = c1eyw4.LJFF;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                        } else {
                            view2 = view3;
                        }
                        c1eyy.LJII(this.a.LIZ, view2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lazy preload finish: ");
                        sb.append(this.a.LIZ);
                        CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        C1EYW<T, V> c1eyw5 = this.a;
                        c1eyw5.LIZJ.LIZLLL(c1eyw5.LIZ, jCurrentTimeMillis2 - jCurrentTimeMillis, false);
                    }
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.laz2.LazyItem$bindRunnable$1", "ru", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        };
    }
}
