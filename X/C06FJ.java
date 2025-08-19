package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeClearStatusViewModel;
import com.bytedance.android.livesdk.widgetdescriptor.event.resolver.LandBottomRightBannerResolver;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06FJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FJ extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {

    /* renamed from: m, reason: collision with root package name */
    public LandBottomRightBannerResolver f1198m;
    public final HashSet<C06FI> n = new HashSet<>();

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILIIL() {
        return VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJFF()).getDataCenter(), false);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        if (LJIILIIL()) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{ClearScreenEvent.class, C1534105sm.class});
        }
        return CollectionsKt__CollectionsJVMKt.listOf(C1534105sm.class);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
        LandBottomRightBannerResolver landBottomRightBannerResolver = this.f1198m;
        if (landBottomRightBannerResolver != null) {
            AbstractC1625090sHY abstractC1625090sHY = landBottomRightBannerResolver.LJFF;
            if (abstractC1625090sHY != null && abstractC1625090sHY.LJI()) {
                abstractC1625090sHY.dismiss();
            }
            Disposable disposable = landBottomRightBannerResolver.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = landBottomRightBannerResolver.LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            landBottomRightBannerResolver.LJFF = null;
        }
        this.f1198m = null;
        Iterator<C06FI> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.n.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1534105sm) {
            if (!C07YC.LIZIZ()) {
                C06EX c06exLJIIJ = LJIIJ(((MiddlewareBaseLayerContext) LJFF()).getElementList().getLandscapeBottomBanner());
                if (c06exLJIIJ != null) {
                    if (((C1534105sm) event).LIZ) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    c06exLJIIJ.setVisibility(i);
                    return;
                }
                return;
            }
            LandBottomRightBannerResolver landBottomRightBannerResolver = this.f1198m;
            if (landBottomRightBannerResolver == null) {
                return;
            }
            if (((C1534105sm) event).LIZ) {
                AbstractC1625090sHY abstractC1625090sHY = landBottomRightBannerResolver.LJFF;
                if (abstractC1625090sHY == null) {
                    return;
                }
                abstractC1625090sHY.show();
                return;
            }
            AbstractC1625090sHY abstractC1625090sHY2 = landBottomRightBannerResolver.LJFF;
            if (abstractC1625090sHY2 == null) {
                return;
            }
            abstractC1625090sHY2.dismiss();
            return;
        }
        if (!(event instanceof ClearScreenEvent) || !LJIILIIL()) {
            return;
        }
        Iterator<C06FI> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().onEvent((ClearScreenEvent) event);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        C1I8D c1i8d;
        LandscapeClearStatusViewModel landscapeClearStatusViewModelLIZ;
        PropertyOwner propertyOwnerWe;
        C06EX c06exLJII;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        Intrinsics.checkNotNullParameter(element, "element");
        if (LJIILIIL() && !Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getVrModeAudience()) && (c06exLJII = element.LJII()) != null) {
            this.n.add(new C06FI(c06exLJII));
            RoomContext roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ();
            if (roomContextLIZIZ != null && (interfaceC1162204ZtKn1 = roomContextLIZIZ.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                c06exLJII.setVisibility(8);
            }
        }
        ElementType elementType = element.e;
        if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getLandscapeBottomBanner())) {
            if (C07YC.LIZIZ()) {
                DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJFF()).getDataCenter();
                C06EX c06exLJIIJ = LJIIJ(((MiddlewareBaseLayerContext) LJFF()).getElementList().getLandscapeBottomBanner());
                C06FN c06fn = (C06FN) element.LJFF(C06FN.class);
                if (c06fn != null) {
                    propertyOwnerWe = c06fn.we();
                } else {
                    propertyOwnerWe = null;
                }
                LandBottomRightBannerResolver landBottomRightBannerResolver = new LandBottomRightBannerResolver(dataCenter, c06exLJIIJ, propertyOwnerWe);
                landBottomRightBannerResolver.LIZ();
                this.f1198m = landBottomRightBannerResolver;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getRightExternalCardPlaceHolder()) || (c1i8d = (C1I8D) element.LJFF(C1I8D.class)) == null || (landscapeClearStatusViewModelLIZ = LandscapeClearStatusViewModel.Companion.LIZ(((MiddlewareBaseLayerContext) LJFF()).getDataCenter())) == null) {
            return;
        }
        landscapeClearStatusViewModelLIZ.d = c1i8d;
    }
}
