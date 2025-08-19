package X;

import com.bytedance.android.livesdkapi.room.handler.viewinterface.ExternalViewGroupAction;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ngp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448560ngp implements IExternalViewGroup {
    public List<? extends InterfaceC1447650nfM> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public Set<? extends Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, Unit>> LIZIZ = SetsKt__SetsKt.emptySet();

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public final int childCount() {
        return this.LIZ.size();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public final void addListener(Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = SetsKt___SetsKt.plus(this.LIZIZ, listener);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public final InterfaceC1447650nfM childAt(int i) {
        return this.LIZ.get(i);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public final void removeListener(Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = SetsKt___SetsKt.minus(this.LIZIZ, listener);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public final void add(InterfaceC1447650nfM view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LIZ.contains(view)) {
            this.LIZ = CollectionsKt___CollectionsKt.plus((Collection<? extends InterfaceC1447650nfM>) this.LIZ, view);
            Iterator<T> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                ((Function3) it.next()).invoke(this, view, ExternalViewGroupAction.Add);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup
    public final void remove(InterfaceC1447650nfM view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int iChildCount = childCount();
        this.LIZ = CollectionsKt___CollectionsKt.minus(this.LIZ, view);
        if (iChildCount != childCount()) {
            Iterator<T> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                ((Function3) it.next()).invoke(this, view, ExternalViewGroupAction.Remove);
            }
        }
    }
}
