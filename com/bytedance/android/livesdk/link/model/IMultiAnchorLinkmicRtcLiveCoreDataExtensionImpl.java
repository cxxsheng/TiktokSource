package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU3;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMultiAnchorLinkmicRtcLiveCoreDataExtensionImpl extends ModelExtensionBase<IMultiAnchorLinkmicRtcLiveCoreDataBridge, IMultiAnchorLinkmicRtcLiveCoreData> implements IMultiAnchorLinkmicRtcLiveCoreData, C07WH {
    public final List<IAnchorLinkUser> anchorUserList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMultiAnchorLinkmicRtcLiveCoreDataExtensionImpl(IMultiAnchorLinkmicRtcLiveCoreDataBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge
    public final IMultiLiveCoreInfoBridge getLiveCoreInfo() {
        return getFlexInstance().getLiveCoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge
    public final IMultiRtcInfoBridge getRtcInfo() {
        return getFlexInstance().getRtcInfo();
    }

    public IMultiAnchorLinkmicRtcLiveCoreDataExtensionImpl() {
        this((IMultiAnchorLinkmicRtcLiveCoreDataBridge) ((FlexModel) C21248617yr.LIZLLL(IMultiAnchorLinkmicRtcLiveCoreDataBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiAnchorLinkmicRtcLiveCoreData
    public List<IAnchorLinkUser> getAnchorUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMultiAnchorLinkmicRtcLiveCoreData.Companion.getClass();
        return (List) dataNode.get(C0AU3.LIZIZ, arrayList);
    }
}
