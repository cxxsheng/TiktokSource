package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16033069k extends LiveRecyclableWidget implements InterfaceC16034069l, AnonymousClass0569 {
    public final List<C16032069j> a = new ArrayList();
    public final C16031069i b = new C067R<C061V>() { // from class: X.069i
        @Override // X.C067R
        public final Class<? extends C067Q<C061V>> LIZIZ() {
            return C067N.class;
        }

        @Override // X.C067R
        public final boolean LIZ(C061V param) {
            Intrinsics.checkNotNullParameter(param, "param");
            C16033069k c16033069k = this.LIZ;
            c16033069k.getClass();
            Iterator it = ((ArrayList) c16033069k.a).iterator();
            while (it.hasNext()) {
                C067R<C061V> c067r = ((C16032069j) it.next()).LIZIZ;
                if (c067r != null && c067r.LIZ(param)) {
                    return true;
                }
            }
            return false;
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass0569
    public final Set<C067R<?>> H2() {
        return SetsKt__SetsJVMKt.setOf(this.b);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        ((ArrayList) this.a).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC16034069l.class, null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ((ArrayList) this.a).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC16034069l.class, this);
    }

    @Override // X.InterfaceC16034069l
    public final void Ib(PaidSceneEnum sceneEnum, C1750306mY p) {
        Object next;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(p, "p");
        Iterator it = ((ArrayList) this.a).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C16032069j) next).LIZ, sceneEnum.name())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C16032069j c16032069j = (C16032069j) next;
        if (c16032069j == null) {
            ((ArrayList) this.a).add(new C16032069j(sceneEnum.name(), p));
            return;
        }
        c16032069j.LIZIZ = p;
    }
}
