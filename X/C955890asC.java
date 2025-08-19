package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater;
import com.bytedance.android.live.core.tetris.layout.ViewState;
import com.bytedance.android.live.core.tetris.layout.ViewWrapper;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955890asC implements IViewPool {
    public final Context a;
    public final HashMap<Integer, HashSet<ViewWrapper>> b;
    public final Map<Class<? extends View>, ViewGroup> c;
    public final LiveAsyncLayoutInflater d;
    public final C955920asF e;
    public final int f;

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final int getOffScreenCache() {
        return this.f;
    }

    public final void LIZJ() {
        this.b.clear();
        ((LinkedHashMap) this.c).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final int getCacheCount(int i) {
        HashSet<ViewWrapper> hashSet = this.b.get(Integer.valueOf(i));
        if (hashSet == null) {
            return 0;
        }
        return hashSet.size();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0asF] */
    public C955890asC(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new HashMap<>();
        this.c = new LinkedHashMap();
        this.d = new LiveAsyncLayoutInflater(context);
        this.e = new LiveAsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0asF
            @Override // com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(view, "view");
                C955890asC c955890asC = this.LIZ;
                ViewWrapper viewWrapper = new ViewWrapper(view, ViewState.CREATED);
                HashSet<ViewWrapper> hashSet = c955890asC.b.get(Integer.valueOf(i));
                if (hashSet != null) {
                    hashSet.add(viewWrapper);
                    return;
                }
                HashSet<ViewWrapper> hashSet2 = new HashSet<>();
                c955890asC.b.put(Integer.valueOf(i), hashSet2);
                hashSet2.add(viewWrapper);
            }
        };
        this.f = 1;
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final boolean LIZ(int i) {
        HashSet<ViewWrapper> hashSet = this.b.get(Integer.valueOf(i));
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

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final View LIZIZ(int i) {
        ViewWrapper next;
        HashSet<ViewWrapper> hashSet = this.b.get(Integer.valueOf(i));
        if (hashSet == null) {
            return null;
        }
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
        }
        if (viewWrapper == null) {
            return null;
        }
        return viewWrapper.getView();
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final void preInflateWithParentClass(int i, Class<? extends View> cls) throws IllegalAccessException, InterruptedException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (cls == null) {
            viewGroup = null;
        } else if (this.c.containsKey(cls)) {
            viewGroup = (ViewGroup) ((LinkedHashMap) this.c).get(cls);
        } else {
            View viewNewInstance = cls.getDeclaredConstructor(Context.class).newInstance(this.a);
            Map<Class<? extends View>, ViewGroup> map = this.c;
            Intrinsics.checkNotNull(viewNewInstance, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewNewInstance;
            map.put(cls, viewGroup);
        }
        this.d.inflate(i, viewGroup, this.e);
    }

    @Override // com.bytedance.android.live.core.tetris.layout.IViewPool
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        if (LIZ(i)) {
            View viewLIZIZ = LIZIZ(i);
            if (z && viewGroup != null) {
                viewGroup.addView(viewLIZIZ);
            }
            if (viewLIZIZ == null) {
                viewLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, viewGroup, z);
            }
            Intrinsics.checkNotNull(viewLIZIZ);
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, viewGroup, z);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
