package X;

import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1628506Jc {
    public static final InterfaceC1702406ep<Unit> LIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(middlewareBaseLayerContext.getDataCenter(), null);
        if (c07jvLJIJI == null) {
            return null;
        }
        return c07jvLJIJI.LJJIJIIJI();
    }

    public static final boolean LIZIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        C1704906fE.LJIIIIZZ().LIZ();
        return MultiTabManagerImpl.LIZ.LJI(middlewareBaseLayerContext.getDataCenter());
    }

    public static final InterfaceC1162204Zt<Boolean> LIZLLL(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(middlewareBaseLayerContext.getDataCenter(), null);
        if (c07jvLJIJI == null) {
            return null;
        }
        return c07jvLJIJI.LJJJJLL();
    }

    public static final boolean LJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        return AnonymousClass0701.LIZLLL().LJIJ(middlewareBaseLayerContext.getDataCenter());
    }

    public static final boolean LIZJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(middlewareBaseLayerContext.getDataCenter(), null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJJIL = c07jvLJIJI.LJJIL()) != null && interfaceC1162204ZtLJJIL.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
