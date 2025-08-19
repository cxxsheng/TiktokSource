package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.KtvRoomEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06EI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06EI extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<C06FI> f1197m = new HashSet<>();

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{ClearScreenEvent.class, KtvRoomEvent.class});
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
        Iterator<C06FI> it = this.f1197m.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.f1197m.clear();
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof ClearScreenEvent) {
            Iterator<C06FI> it = this.f1197m.iterator();
            while (it.hasNext()) {
                it.next().onEvent((ClearScreenEvent) event);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        if (!Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getMsgWindowCard()) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getTopRightWindowCard())) {
            Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getRecordPublishProgress());
        }
    }
}
