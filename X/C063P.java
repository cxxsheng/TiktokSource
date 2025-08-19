package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C063P {
    public static final boolean LIZIZ(LayerContext layerContext) {
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        if ((layerContext instanceof MiddlewareBaseLayerContext) && (middlewareBaseLayerContext = (MiddlewareBaseLayerContext) layerContext) != null) {
            return middlewareBaseLayerContext.LJFF;
        }
        return false;
    }

    public static final InterfaceC1554905w8 LIZ(LayerContext layerContext) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        if (layerContext != null && (interfaceC1572905z2LIZ = layerContext.LIZ()) != null) {
            return (InterfaceC1554905w8) interfaceC1572905z2LIZ.getAbility(InterfaceC1554905w8.class);
        }
        return null;
    }

    public static final <T extends InterfaceC1445020nb7> void LIZLLL(LayerContext layerContext, Class<T> clazz) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (layerContext != null && (interfaceC1572905z2LIZ = layerContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(clazz);
        }
    }

    public static final <T extends InterfaceC1445020nb7> void LIZJ(LayerContext layerContext, Class<T> clazz, T ability) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        if (layerContext != null && (interfaceC1572905z2LIZ = layerContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(clazz, ability);
        }
    }
}
