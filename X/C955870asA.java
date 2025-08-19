package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater;
import com.bytedance.android.live.core.tetris.layout.ViewState;
import com.bytedance.android.live.core.tetris.layout.ViewWrapper;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955870asA implements InterfaceC955770as0, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public long b;
    public long c;
    public final HashMap<Integer, HashSet<ViewWrapper>> d;
    public final Map<Class<? extends View>, ViewGroup> e;
    public final LiveAsyncLayoutInflater f;
    public Function1<? super FragmentActivity, Unit> g;
    public final TransmitHandler h;
    public final C955880asB i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPool release, context hashcode = ");
        sb.append(this.a.hashCode());
        ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb));
        this.d.clear();
        Function1<? super FragmentActivity, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(this.a);
        }
        String currentUserIdStr = null;
        this.g = null;
        ((LinkedHashMap) this.e).clear();
        this.a.getLifecycle().removeObserver(this);
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("create_count", String.valueOf(this.b));
        pairArr[1] = TuplesKt.to("get_count", String.valueOf(this.c));
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        pairArr[2] = TuplesKt.to("current_user_id", String.valueOf(currentUserIdStr));
        middlewareLiveLoggerInst.sendLog("livesdn_profile_pre_inflate_viewpool_info", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        this.b = 0L;
        this.c = 0L;
    }

    @Override // X.InterfaceC955770as0
    public final int getCacheCount(int i) {
        HashSet<ViewWrapper> hashSet = this.d.get(Integer.valueOf(i));
        if (hashSet == null) {
            return 0;
        }
        return hashSet.size();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0asB] */
    public C955870asA(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.d = new HashMap<>();
        this.e = new LinkedHashMap();
        this.f = new LiveAsyncLayoutInflater(context);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewPool_<init>_handler");
        this.h = transmitHandler;
        this.i = new LiveAsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0asB
            @Override // com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(view, "view");
                C955870asA c955870asA = this.LIZ;
                c955870asA.b++;
                ViewWrapper viewWrapper = new ViewWrapper(view, ViewState.CREATED);
                HashSet<ViewWrapper> hashSet = c955870asA.d.get(Integer.valueOf(i));
                if (hashSet != null) {
                    hashSet.add(viewWrapper);
                    return;
                }
                HashSet<ViewWrapper> hashSet2 = new HashSet<>();
                c955870asA.d.put(Integer.valueOf(i), hashSet2);
                hashSet2.add(viewWrapper);
            }
        };
    }

    @Override // X.InterfaceC955770as0
    public final boolean LIZ(int i) {
        HashSet<ViewWrapper> hashSet = this.d.get(Integer.valueOf(i));
        if (hashSet == null) {
            return false;
        }
        Iterator<ViewWrapper> it = hashSet.iterator();
        while (it.hasNext()) {
            ViewWrapper next = it.next();
            if (next.getViewState() == ViewState.CREATED) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC955770as0
    public final void LIZIZ(long j, RunnableC955780as1 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.h.postDelayed(runnable, j);
    }

    @Override // X.InterfaceC955770as0
    public final void preInflateWithParentClass(int i, Class<? extends View> cls) throws IllegalAccessException, InterruptedException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (i == 0) {
            ALogger.i("NewUserProfile_PreLayout", "preInflateWithParentClass, resId is 0");
            return;
        }
        if (cls == null) {
            viewGroup = null;
        } else if (this.e.containsKey(cls)) {
            viewGroup = (ViewGroup) ((LinkedHashMap) this.e).get(cls);
        } else {
            View viewNewInstance = cls.getDeclaredConstructor(Context.class).newInstance(this.a);
            Map<Class<? extends View>, ViewGroup> map = this.e;
            Intrinsics.checkNotNull(viewNewInstance, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewNewInstance;
            map.put(cls, viewGroup);
        }
        this.f.inflate(i, viewGroup, this.i);
    }

    @Override // X.InterfaceC955770as0
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        ViewWrapper next;
        if (LIZ(i)) {
            this.c++;
            HashSet<ViewWrapper> hashSet = this.d.get(Integer.valueOf(i));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
            if (hashSet != null) {
                Iterator<ViewWrapper> it = hashSet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.getViewState() == ViewState.CREATED) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ViewWrapper viewWrapper = next;
                if (viewWrapper != null) {
                    hashSet.remove(viewWrapper);
                    viewWrapper.setViewState(ViewState.USING);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = viewWrapper.getView();
                }
            }
            if (z && viewGroup != null) {
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, viewGroup, z);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, viewGroup, z);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
