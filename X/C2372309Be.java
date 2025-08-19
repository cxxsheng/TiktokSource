package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.SelectManagerExperiment;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QViewPager2Adapter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2372309Be implements ByteXGenericLifecycleObserver {
    public final QViewPager2Adapter a;
    public final HashMap<QModel, WeakReference<AbstractC2372409Bf>> b;
    public AbstractC2372409Bf c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy(lifecycleOwner);
        }
    }

    public C2372309Be(QViewPager2Adapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = new HashMap<>();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume(LifecycleOwner owner) {
        AbstractC2372409Bf abstractC2372409Bf;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (owner instanceof AbstractC2372409Bf) {
            abstractC2372409Bf = (AbstractC2372409Bf) owner;
        } else {
            abstractC2372409Bf = null;
        }
        LIZ(abstractC2372409Bf, "onResume");
        LIZIZ(abstractC2372409Bf);
    }

    public final void LIZIZ(AbstractC2372409Bf abstractC2372409Bf) {
        if (((Boolean) SelectManagerExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(abstractC2372409Bf, this.c)) {
            if (abstractC2372409Bf != null) {
                if (!abstractC2372409Bf.d) {
                    LIZ(abstractC2372409Bf, "setPageSelected 补偿");
                    if (abstractC2372409Bf != null && !abstractC2372409Bf.isDetached() && abstractC2372409Bf.getFragmentManager() != null) {
                        abstractC2372409Bf.d = true;
                        abstractC2372409Bf.onPageSelected();
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        } else if (abstractC2372409Bf == null) {
            return;
        }
        if (!Intrinsics.areEqual(abstractC2372409Bf, this.c)) {
            LIZ(abstractC2372409Bf, "setPageSelected");
            AbstractC2372409Bf abstractC2372409Bf2 = this.c;
            if (abstractC2372409Bf2 != null) {
                abstractC2372409Bf2.d = false;
                if (!abstractC2372409Bf2.isDetached() && abstractC2372409Bf2.getFragmentManager() != null) {
                    abstractC2372409Bf2.uV();
                }
            }
            if (!abstractC2372409Bf.isDetached() && abstractC2372409Bf.getFragmentManager() != null) {
                abstractC2372409Bf.d = true;
                abstractC2372409Bf.onPageSelected();
            }
            this.c = abstractC2372409Bf;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        HashMap<QModel, WeakReference<AbstractC2372409Bf>> map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QModel, WeakReference<AbstractC2372409Bf>> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().get(), owner)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.b.remove(it.next());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy.removeFragment,total(");
        sb.append(this.b.size());
        sb.append(')');
        LIZ(owner, StringBuilderCache.release(sb));
        owner.getLifecycle().removeObserver(this);
        if (Intrinsics.areEqual(owner, this.c)) {
            this.c = null;
        }
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, String str) {
        AbstractC2372409Bf abstractC2372409Bf;
        QModel qModel;
        if ((lifecycleOwner instanceof AbstractC2372409Bf) && (abstractC2372409Bf = (AbstractC2372409Bf) lifecycleOwner) != null && (qModel = abstractC2372409Bf.c) != null) {
            qModel.toString();
        }
    }
}
