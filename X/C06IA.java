package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.template.loader.TemplateLoader;
import com.bytedance.android.livesdk.widgetdescriptor.template.LiveTemplateContext;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponent;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentFunctionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ContainerLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IA, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06IA extends ContainerDescriptor<C1567305y8> {
    public abstract boolean LJJ(C1567305y8 c1567305y8);

    public abstract ElementConstraint LJJI(C1567305y8 c1567305y8);

    public abstract ContainerType LJJIFFI();

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final TemplateLoader<? extends LayerContext> getTemplateLoader() {
        final ContainerType containerTypeLJJIFFI = LJJIFFI();
        return new TemplateLoader<C1567305y8>(containerTypeLJJIFFI) { // from class: X.06Ku
            @Override // com.bytedance.android.live.core.tetris.template.loader.TemplateLoader, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerTypeLJJIFFI);
                Intrinsics.checkNotNullParameter(containerTypeLJJIFFI, "containerType");
            }

            @Override // com.bytedance.android.live.core.tetris.template.loader.TemplateLoader
            public final String LIZ(LayerContext layerContext) {
                ClientComponent clientComponent;
                Map<String, ClientComponentInfo> landscapeComponentMap;
                ClientComponentInfo clientComponentInfo;
                ClientComponentFunctionInfo functionDetail;
                ClientComponent clientComponent2;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!(layerContext2.getTemplateContext() instanceof LiveTemplateContext)) {
                    return null;
                }
                ITemplateContext templateContext = layerContext2.getTemplateContext();
                Intrinsics.checkNotNull(templateContext, "null cannot be cast to non-null type com.bytedance.android.livesdk.widgetdescriptor.template.LiveTemplateContext");
                Room room = ((LiveTemplateContext) templateContext).LIZ;
                if (C1618306Fe.LJIIJ(layerContext2)) {
                    if (room == null || (clientComponent2 = room.clientComponentData) == null) {
                        return null;
                    }
                    landscapeComponentMap = clientComponent2.getPortraitComponentMap();
                } else {
                    if (room == null || (clientComponent = room.clientComponentData) == null) {
                        return null;
                    }
                    landscapeComponentMap = clientComponent.getLandscapeComponentMap();
                }
                if (landscapeComponentMap == null || landscapeComponentMap.isEmpty() || (clientComponentInfo = landscapeComponentMap.get(getContainerType().getTag())) == null || (functionDetail = clientComponentInfo.getFunctionDetail()) == null) {
                    return null;
                }
                return functionDetail.getFunctionId();
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
            @Override // com.bytedance.android.live.core.tetris.template.loader.TemplateLoader
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.android.live.core.tetris.template.config.IElementConfig getElementConfig(com.bytedance.android.live.core.tetris.layer.LayerContext r8) {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1632906Ku.getElementConfig(com.bytedance.android.live.core.tetris.layer.LayerContext):com.bytedance.android.live.core.tetris.template.config.IElementConfig");
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJIFFI();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        ITemplateContext templateContext = layerContext2.getTemplateContext();
        if (templateContext == null || !templateContext.canUseTemplate() || !LJJ(layerContext2) || C1618306Fe.LIZJ(layerContext2)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        C078C c078c;
        ClientComponent clientComponent;
        Map<String, ClientComponentInfo> landscapeComponentMap;
        ClientComponentInfo clientComponentInfo;
        ContainerLayout containerLayout;
        List<ElementConstraint.Rule> ruleList;
        ClientComponent clientComponent2;
        Map<String, ClientComponentInfo> portraitComponentMap;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        DataCenter dataCenter = layerContext2.getDataCenter();
        if (dataCenter != null && (c078c = (C078C) dataCenter.get("data_live_exter_config_judger", (String) null)) != null && c078c.Yb()) {
            ElementConstraint elementConstraintLJJI = LJJI(layerContext2);
            if (layerContext2.getTemplateContext() != null && (layerContext2.getTemplateContext() instanceof LiveTemplateContext)) {
                ITemplateContext templateContext = layerContext2.getTemplateContext();
                Intrinsics.checkNotNull(templateContext, "null cannot be cast to non-null type com.bytedance.android.livesdk.widgetdescriptor.template.LiveTemplateContext");
                Room room = ((LiveTemplateContext) templateContext).LIZ;
                if (C1618306Fe.LJIIJ(layerContext2)) {
                    if (room != null && (clientComponent2 = room.clientComponentData) != null && (portraitComponentMap = clientComponent2.getPortraitComponentMap()) != null) {
                        clientComponentInfo = portraitComponentMap.get(LJJIFFI().getTag());
                    } else {
                        return elementConstraintLJJI;
                    }
                } else if (room != null && (clientComponent = room.clientComponentData) != null && (landscapeComponentMap = clientComponent.getLandscapeComponentMap()) != null) {
                    clientComponentInfo = landscapeComponentMap.get(LJJIFFI().getTag());
                } else {
                    return elementConstraintLJJI;
                }
                if (clientComponentInfo != null && (containerLayout = clientComponentInfo.getContainerLayout()) != null) {
                    LJJIII(containerLayout.getWidth(), new ALambdaS887S0100000_3(elementConstraintLJJI, 1011));
                    LJJIII(containerLayout.getHeight(), new ALambdaS887S0100000_3(elementConstraintLJJI, 1012));
                    LJJII(containerLayout.getPaddingBottom(), new ALambdaS887S0100000_3(elementConstraintLJJI, 1013));
                    LJJII(containerLayout.getPaddingLeft(), new ALambdaS887S0100000_3(elementConstraintLJJI, 1014));
                    LJJII(containerLayout.getPaddingRight(), new ALambdaS887S0100000_3(elementConstraintLJJI, 1015));
                    LJJII(containerLayout.getPaddingTop(), new ALambdaS887S0100000_3(elementConstraintLJJI, 1016));
                    Integer marginLeft = containerLayout.getMarginLeft();
                    Integer marginTop = containerLayout.getMarginTop();
                    Integer marginRight = containerLayout.getMarginRight();
                    Integer marginBottom = containerLayout.getMarginBottom();
                    if (((marginLeft != null && marginLeft.intValue() > 0) || ((marginTop != null && marginTop.intValue() > 0) || ((marginRight != null && marginRight.intValue() > 0) || (marginBottom != null && marginBottom.intValue() > 0)))) && elementConstraintLJJI != null && (ruleList = elementConstraintLJJI.getRuleList()) != null) {
                        for (ElementConstraint.Rule rule : ruleList) {
                            float fIntValue = 0.0f;
                            if (rule.LIZ == 1 && marginLeft != null && marginLeft.intValue() > 0) {
                                if (marginLeft != null) {
                                    fIntValue = marginLeft.intValue();
                                }
                                rule.LIZLLL = fIntValue;
                            } else if (rule.LIZ == 3 && marginTop != null && marginTop.intValue() > 0) {
                                if (marginTop != null) {
                                    fIntValue = marginTop.intValue();
                                }
                                rule.LIZLLL = fIntValue;
                            } else if (rule.LIZ == 2 && marginRight != null && marginRight.intValue() > 0) {
                                if (marginRight != null) {
                                    fIntValue = marginRight.intValue();
                                }
                                rule.LIZLLL = fIntValue;
                            } else if (rule.LIZ == 4 && marginBottom != null && marginBottom.intValue() > 0) {
                                if (marginBottom != null) {
                                    fIntValue = marginBottom.intValue();
                                }
                                rule.LIZLLL = fIntValue;
                            }
                        }
                        return elementConstraintLJJI;
                    }
                    return elementConstraintLJJI;
                }
                return elementConstraintLJJI;
            }
            return elementConstraintLJJI;
        }
        return LJJI(layerContext2);
    }

    public static void LJJII(Integer num, Function1 function1) {
        int iIntValue;
        if (num != null && (iIntValue = num.intValue()) != 0) {
            function1.invoke(Float.valueOf(iIntValue));
        }
    }

    public static void LJJIII(Integer num, Function1 function1) {
        float f;
        if (num != null) {
            num.intValue();
            if (num.intValue() > 0) {
                function1.invoke(Float.valueOf(num.intValue()));
                return;
            }
            if (num.intValue() >= 0) {
                return;
            }
            if (num.intValue() == -1) {
                f = -1.0f;
            } else if (num.intValue() != -2 && num.intValue() == -3) {
                f = 0.0f;
            } else {
                f = -2.0f;
            }
            function1.invoke(Float.valueOf(f));
        }
    }
}
