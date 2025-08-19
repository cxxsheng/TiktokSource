package com.bytedance.android.livesdk.chatroom.utils;

import X.C04YF;
import X.C1619206Fn;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class VSMediaUIConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(189));

    @JvmStatic
    public static final boolean LIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        ITemplateContext templateContext;
        if (middlewareBaseLayerContext == null) {
            return false;
        }
        if (C1619206Fn.LJIIIZ(middlewareBaseLayerContext)) {
            return true;
        }
        if (!C1619206Fn.LIZLLL(middlewareBaseLayerContext) || (templateContext = middlewareBaseLayerContext.getTemplateContext()) == null || !templateContext.canUseTemplate() || !((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(MiddlewareRoomContext middlewareRoomContext) {
        InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1;
        ITemplateContext value;
        if (middlewareRoomContext == null) {
            return false;
        }
        if (middlewareRoomContext.LLFZ()) {
            return true;
        }
        if (!middlewareRoomContext.isMediaRoom() || middlewareRoomContext.isAnchor().getValue().booleanValue() || (interfaceC1162704ZyXm1 = middlewareRoomContext.Xm1()) == null || (value = interfaceC1162704ZyXm1.getValue()) == null || !value.canUseTemplate() || !((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1;
        ITemplateContext value;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ == null) {
            return false;
        }
        if (middlewareRoomContextLIZ.LLFZ()) {
            return true;
        }
        if (!middlewareRoomContextLIZ.isMediaRoom() || middlewareRoomContextLIZ.isAnchor().getValue().booleanValue() || (interfaceC1162704ZyXm1 = middlewareRoomContextLIZ.Xm1()) == null || (value = interfaceC1162704ZyXm1.getValue()) == null || !value.canUseTemplate() || !((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
