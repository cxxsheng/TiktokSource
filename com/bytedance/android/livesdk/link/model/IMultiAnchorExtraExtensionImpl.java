package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2532309pO;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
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
public class IMultiAnchorExtraExtensionImpl extends ModelExtensionBase<IMultiAnchorExtraBridge, IMultiAnchorExtra> implements IMultiAnchorExtra, C07WH {
    public final long matchType;
    public final Map<Long, String> roleLinkMicMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiAnchorExtraExtensionImpl(IMultiAnchorExtraBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge
    public final int getInviteRole() {
        return getFlexInstance().getInviteRole();
    }

    public IMultiAnchorExtraExtensionImpl() {
        this((IMultiAnchorExtraBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiAnchorExtraBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiAnchorExtra
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IMultiAnchorExtra.Companion.getClass();
        return ((Long) dataNode.get(C2532309pO.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiAnchorExtra
    public Map<Long, String> getRoleLinkMicMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IMultiAnchorExtra.Companion.getClass();
        Map<Long, String> map = (Map) dataNode.get(C2532309pO.LIZJ, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }
}
