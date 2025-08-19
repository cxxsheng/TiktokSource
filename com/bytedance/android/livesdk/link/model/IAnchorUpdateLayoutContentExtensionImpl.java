package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AJD;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorUpdateLayoutContentExtensionImpl extends ModelExtensionBase<com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent, IAnchorUpdateLayoutContent> implements IAnchorUpdateLayoutContent, C07WH {
    public final int anchorLayoutRange;
    public final int anchorUILayout;
    public final Map<String, IAnchorLayoutDetailBridge> layoutDetails;
    public final int updateLayoutType;
    public final String updateUserID;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorUpdateLayoutContentExtensionImpl(com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public IAnchorUpdateLayoutContentExtensionImpl() {
        this((com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent) ((FlexModel) C21248617yr.LIZLLL(com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent
    public int getAnchorLayoutRange() {
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLayoutContent.Companion.getClass();
        return ((Integer) dataNode.get(C0AJD.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent
    public int getAnchorUILayout() {
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLayoutContent.Companion.getClass();
        return ((Integer) dataNode.get(C0AJD.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent
    public Map<String, IAnchorLayoutDetailBridge> getLayoutDetails() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLayoutContent.Companion.getClass();
        return (Map) dataNode.get(C0AJD.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent
    public int getUpdateLayoutType() {
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLayoutContent.Companion.getClass();
        return ((Integer) dataNode.get(C0AJD.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent
    public String getUpdateUserID() {
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLayoutContent.Companion.getClass();
        Long l = (Long) dataNode.get(C0AJD.LJFF, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }
}
