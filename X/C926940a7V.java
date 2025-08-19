package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.live.multitab.LiveRoomPagerAdapter;
import com.ss.android.ugc.aweme.live.multitab.MultiTabPageFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0a7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926940a7V implements ByteXGenericLifecycleObserver {
    public final LiveRoomPagerAdapter a;
    public final HashMap<String, WeakReference<MultiTabPageFragment>> b;
    public MultiTabPageFragment c;
    public int d;
    public boolean e;
    public boolean f;
    public float g;
    public boolean h;
    public int i;
    public int j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy(lifecycleOwner);
        }
    }

    public C926940a7V(LiveRoomPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = new HashMap<>();
        this.h = true;
        this.i = -1;
        this.j = -1;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume(LifecycleOwner owner) throws JSONException {
        MultiTabPageFragment multiTabPageFragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (owner instanceof MultiTabPageFragment) {
            multiTabPageFragment = (MultiTabPageFragment) owner;
        } else {
            multiTabPageFragment = null;
        }
        LIZIZ(multiTabPageFragment, "onResume");
        LIZJ(multiTabPageFragment);
    }

    public final void LIZJ(MultiTabPageFragment multiTabPageFragment) throws JSONException {
        if (Intrinsics.areEqual(multiTabPageFragment, this.c)) {
            if (multiTabPageFragment != null) {
                if (!multiTabPageFragment.h) {
                    LIZIZ(multiTabPageFragment, "setPageSelected 补偿");
                    multiTabPageFragment.onPageSelected();
                    return;
                }
            } else {
                return;
            }
        } else if (multiTabPageFragment == null) {
            return;
        }
        if (!Intrinsics.areEqual(multiTabPageFragment, this.c)) {
            LIZIZ(multiTabPageFragment, "setPageSelected");
            MultiTabPageFragment multiTabPageFragment2 = this.c;
            if (multiTabPageFragment2 != null) {
                int i = multiTabPageFragment.e;
                multiTabPageFragment2.xV().i = true;
                multiTabPageFragment2.h = false;
                if (!multiTabPageFragment2.isDetached() && multiTabPageFragment2.getFragmentManager() != null) {
                    final C926750a7C c926750a7C = multiTabPageFragment2.k;
                    if (c926750a7C != null) {
                        c926750a7C.a = false;
                        if (c926750a7C.f2722m && c926750a7C.j != null) {
                            if (c926750a7C.n) {
                                TimonTransmit.android_view_View_post(c926750a7C, new Runnable() { // from class: X.0a7W
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        c926750a7C.LIZLLL();
                                    }
                                });
                            } else {
                                c926750a7C.LIZLLL();
                            }
                        }
                    }
                    C926750a7C c926750a7C2 = multiTabPageFragment2.k;
                    if (c926750a7C2 != null) {
                        c926750a7C2.LIZIZ(0, i, "slide");
                    }
                }
            }
            multiTabPageFragment.onPageSelected();
            this.c = multiTabPageFragment;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(LifecycleOwner owner) {
        String strLJIIIIZZ;
        MultiTabPageFragment multiTabPageFragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if ((owner instanceof MultiTabPageFragment) && (multiTabPageFragment = (MultiTabPageFragment) owner) != null) {
            C2284211EMe c2284211EMe = multiTabPageFragment.g;
            if (c2284211EMe == null || (strLJIIIIZZ = c2284211EMe.LJIIIIZZ()) == null) {
                strLJIIIIZZ = "";
            }
        } else {
            strLJIIIIZZ = null;
        }
        TypeIntrinsics.asMutableMap(this.b).remove(strLJIIIIZZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy.removeFragment,total(");
        sb.append(this.b.size());
        sb.append(')');
        LIZIZ(owner, StringBuilderCache.release(sb));
        owner.getLifecycle().removeObserver(this);
        if (Intrinsics.areEqual(owner, this.c)) {
            this.c = null;
        }
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, String str) {
        MultiTabPageFragment multiTabPageFragment;
        C2284211EMe c2284211EMe;
        String strLJIIIIZZ = null;
        if ((lifecycleOwner instanceof MultiTabPageFragment) && (multiTabPageFragment = (MultiTabPageFragment) lifecycleOwner) != null && ((c2284211EMe = multiTabPageFragment.g) == null || (strLJIIIIZZ = c2284211EMe.LJIIIIZZ()) == null)) {
            strLJIIIIZZ = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg(");
        sb.append(str);
        sb.append("), model(");
        sb.append(strLJIIIIZZ);
        sb.append(')');
        C1EWD.LIZJ(4, "ttlive_multi_tab_PageStateManager", StringBuilderCache.release(sb));
    }

    public final void LIZ(int i, boolean z) throws JSONException {
        MultiTabPageFragment multiTabPageFragment;
        WeakReference<MultiTabPageFragment> weakReference = this.b.get(this.a.LLLLIL(i));
        if (weakReference != null && (multiTabPageFragment = weakReference.get()) != null) {
            multiTabPageFragment.zV(z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopDragging(), currentPosition(");
        sb.append(this.a.h);
        sb.append("), targetPosition(");
        sb.append(i);
        sb.append(')');
        LIZIZ(this.c, StringBuilderCache.release(sb));
    }
}
