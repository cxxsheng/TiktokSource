package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AKW;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLayoutInfoExtensionImpl extends ModelExtensionBase<IAnchorLayoutInfoBridge, IAnchorLayoutInfo> implements IAnchorLayoutInfo, C07WH {
    public final String bigAnchorId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorLayoutInfoExtensionImpl(IAnchorLayoutInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public final Map<String, IAnchorLayoutDetailBridge> getLayoutDetails() {
        return getFlexInstance().getLayoutDetails();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public final int getRange() {
        return getFlexInstance().getRange();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public final int getUiLayout() {
        return getFlexInstance().getUiLayout();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge
    public final boolean isOrientation() {
        return getFlexInstance().isOrientation();
    }

    public IAnchorLayoutInfoExtensionImpl() {
        this((IAnchorLayoutInfoBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorLayoutInfoBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo
    public String getBigAnchorId() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLayoutInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C0AKW.LIZIZ, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }
}
