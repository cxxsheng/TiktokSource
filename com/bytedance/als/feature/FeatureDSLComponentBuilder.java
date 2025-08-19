package com.bytedance.als.feature;

import X.AbstractC1386510m4k;
import X.C0GW1;
import X.C1EHX;
import X.C1EHY;
import X.C682400Qix;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LiveValue;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.Visibility;
import com.bytedance.als.ui.a;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FeatureDSLComponentBuilder {
    public final AbstractC1386510m4k alsLogicContainer;
    public final String featureName;
    public final boolean useFeature;

    public final AbstractC1386510m4k getAlsLogicContainer() {
        return this.alsLogicContainer;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final boolean getUseFeature() {
        return this.useFeature;
    }

    public final <T extends InterfaceC383470Ety> void afterInit(LogicComponent<T> component, long j) {
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(j);
    }

    public FeatureDSLComponentBuilder(AbstractC1386510m4k alsLogicContainer, String featureName, boolean z) {
        Intrinsics.checkNotNullParameter(alsLogicContainer, "alsLogicContainer");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        this.alsLogicContainer = alsLogicContainer;
        this.featureName = featureName;
        this.useFeature = z;
        if (z) {
            getAlsLogicContainer().LIZ(getFeatureName(), AttachOption.IMMEDIATE, null, InterfaceC419010GOi.class, C682400Qix.class, new ALambdaS489S0200000_16(new C0GW1(), this, 1));
        }
    }

    public final /* synthetic */ <API_COMPONENT extends InterfaceC383470Ety, LOGIC_COMPONENT extends LogicComponent<API_COMPONENT>> C0GW1 component(AttachOption attachOption, LiveValue<Boolean> liveValue, C1EHY c1ehy, Function2<? super C0GW1, ? super ObjectContainer, ? extends LOGIC_COMPONENT> init) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(init, "init");
        Intrinsics.reifiedOperationMarker(4, "API_COMPONENT");
        Intrinsics.reifiedOperationMarker(4, "LOGIC_COMPONENT");
        C0GW1 c0gw1 = new C0GW1();
        AbstractC1386510m4k alsLogicContainer = getAlsLogicContainer();
        String featureName = getFeatureName();
        Intrinsics.needClassReification();
        alsLogicContainer.LIZ(featureName, attachOption, liveValue, InterfaceC383470Ety.class, LogicComponent.class, new ALambdaS271S0300000_49((Function2) init, c0gw1, (C0GW1) this, (FeatureDSLComponentBuilder) 0));
        return c0gw1;
    }

    public final /* synthetic */ <API_COMPONENT extends InterfaceC383470Ety, SCENE extends UIScene<STATE, ACTION>, STATE, ACTION, LOGIC_COMPONENT extends a<API_COMPONENT, SCENE, STATE, ACTION>> C0GW1 panelUIComponent(Visibility defaultVisibility, AttachOption attachOption, LiveValue<Boolean> liveValue, C1EHY c1ehy, Function2<? super C0GW1, ? super ObjectContainer, ? extends LOGIC_COMPONENT> init) {
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(init, "init");
        Intrinsics.reifiedOperationMarker(4, "API_COMPONENT");
        Intrinsics.reifiedOperationMarker(4, "LOGIC_COMPONENT");
        Intrinsics.reifiedOperationMarker(4, "SCENE");
        C0GW1 c0gw1 = new C0GW1();
        AbstractC1386510m4k alsLogicContainer = getAlsLogicContainer();
        String featureName = getFeatureName();
        Intrinsics.needClassReification();
        alsLogicContainer.LIZIZ(featureName, attachOption, liveValue, InterfaceC383470Ety.class, C1EHX.class, UIScene.class, 0, defaultVisibility, new ALambdaS271S0300000_49((Function2) init, c0gw1, (C0GW1) this, (FeatureDSLComponentBuilder) 1));
        return c0gw1;
    }

    public final /* synthetic */ <API_COMPONENT extends InterfaceC383470Ety, LOGIC_COMPONENT extends UIGroupLogicComponent<API_COMPONENT>> C0GW1 uiGroupComponent(int i, Visibility defaultVisibility, AttachOption attachOption, LiveValue<Boolean> liveValue, C1EHY c1ehy, Function2<? super C0GW1, ? super ObjectContainer, ? extends LOGIC_COMPONENT> init) {
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(init, "init");
        Intrinsics.reifiedOperationMarker(4, "API_COMPONENT");
        Intrinsics.reifiedOperationMarker(4, "LOGIC_COMPONENT");
        C0GW1 c0gw1 = new C0GW1();
        AbstractC1386510m4k alsLogicContainer = getAlsLogicContainer();
        String featureName = getFeatureName();
        Intrinsics.needClassReification();
        alsLogicContainer.LIZJ(featureName, attachOption, liveValue, InterfaceC383470Ety.class, UIGroupLogicComponent.class, i, defaultVisibility, new ALambdaS271S0300000_49((Function2) init, c0gw1, (C0GW1) this, (FeatureDSLComponentBuilder) 3));
        return c0gw1;
    }

    public final /* synthetic */ <API_COMPONENT extends InterfaceC383470Ety, SCENE extends UIScene<STATE, ACTION>, STATE, ACTION, LOGIC_COMPONENT extends UISlotComponent<API_COMPONENT, SCENE, STATE, ACTION>> C0GW1 slotUIComponent(int i, Visibility defaultVisibility, AttachOption attachOption, LiveValue<Boolean> liveValue, C1EHY c1ehy, Function2<? super C0GW1, ? super ObjectContainer, ? extends LOGIC_COMPONENT> init) {
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(init, "init");
        Intrinsics.reifiedOperationMarker(4, "API_COMPONENT");
        Intrinsics.reifiedOperationMarker(4, "LOGIC_COMPONENT");
        Intrinsics.reifiedOperationMarker(4, "SCENE");
        C0GW1 c0gw1 = new C0GW1();
        AbstractC1386510m4k alsLogicContainer = getAlsLogicContainer();
        String featureName = getFeatureName();
        Intrinsics.needClassReification();
        alsLogicContainer.LIZIZ(featureName, attachOption, liveValue, InterfaceC383470Ety.class, UISlotComponent.class, UIScene.class, i, defaultVisibility, new ALambdaS271S0300000_49((Function2) init, c0gw1, (C0GW1) this, (FeatureDSLComponentBuilder) 2));
        return c0gw1;
    }
}
