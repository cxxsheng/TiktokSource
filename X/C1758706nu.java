package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BusinessMsgView;
import com.bytedance.android.livesdk.chatroom.vs_impl.widget.BusinessScreenBarWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1758706nu implements InterfaceC1754906nI, InterfaceC1773006qD, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06Df] */
    @Override // X.InterfaceC1773006qD
    public final C1613206Df LIZJ() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06Df
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return BusinessScreenBarWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_0;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getBusinessScreenBar();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZLLL(layerContext2) && !C1628506Jc.LIZJ(layerContext2) && VSSettingKeys.LIVE_BUSINESS_INFORMATION_CONFIG.getValue().getEnableScreenBar()) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZJ(layerContext2)) {
                    ElementConstraint elementConstraint = new ElementConstraint(-1.0f, 0.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.TOP;
                    elementConstraint.LIZJ(side, layerContext2.getElementList().getShadowPlayer(), side, 0.0f);
                    ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
                    elementConstraint.LIZJ(side2, layerContext2.getElementList().getShadowPlayer(), side2, 0.0f);
                    return elementConstraint;
                }
                if (PadConfigUtils.LIZJ()) {
                    ElementConstraint elementConstraint2 = new ElementConstraint(0.0f, -1.0f);
                    ElementConstraint.Side side3 = ElementConstraint.Side.LEFT;
                    elementConstraint2.LIZJ(side3, layerContext2.getElementList().getShadowPlayer(), side3, 0.0f);
                    ElementConstraint.Side side4 = ElementConstraint.Side.RIGHT;
                    elementConstraint2.LIZJ(side4, layerContext2.getElementList().getShadowPlayer(), side4, 0.0f);
                    ElementConstraint.Side side5 = ElementConstraint.Side.TOP;
                    elementConstraint2.LIZJ(side5, layerContext2.getElementList().getShadowPlayer(), side5, 0.0f);
                    ElementConstraint.Side side6 = ElementConstraint.Side.BOTTOM;
                    elementConstraint2.LIZJ(side6, layerContext2.getElementList().getShadowPlayer(), side6, 0.0f);
                    return elementConstraint2;
                }
                ElementConstraint elementConstraint3 = new ElementConstraint(0.0f, -1.0f);
                ElementConstraint.Side side7 = ElementConstraint.Side.LEFT;
                elementConstraint3.LIZJ(side7, layerContext2.getElementList().getShadowPlayer(), side7, 0.0f);
                ElementConstraint.Side side8 = ElementConstraint.Side.RIGHT;
                elementConstraint3.LIZJ(side8, layerContext2.getElementList().getShadowPlayer(), side8, 0.0f);
                return elementConstraint3;
            }
        };
    }

    @Override // X.InterfaceC1773006qD
    public final boolean LIZ(BusinessConfigure businessConfigure) {
        return C1602640rhL.LIZLLL(businessConfigure);
    }

    @Override // X.InterfaceC1773006qD
    public final String LJIIIIZZ(Long l) {
        return C1602640rhL.LIZIZ(l);
    }

    @Override // X.InterfaceC1773006qD
    public final boolean LIZIZ(BusinessConfigure businessConfigure, String str) {
        return C1602640rhL.LIZ(businessConfigure, str);
    }

    @Override // X.InterfaceC1773006qD
    public final BusinessMsgView LJFF(Context context, int i, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new BusinessMsgView(context, attributeSet, i, 8);
    }

    @Override // X.InterfaceC1773006qD
    public final BizAdMsgPanelViewManager LJII(Context context, ViewGroup rootView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new BizAdMsgPanelViewManager(context, rootView, dataCenter);
    }

    @Override // X.InterfaceC1773006qD
    public final void LIZLLL(String eventName, String pagePosition, BusinessConfigure businessConfigure, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pagePosition, "pagePosition");
        C1602640rhL.LIZJ(eventName, pagePosition, businessConfigure, map);
    }
}
