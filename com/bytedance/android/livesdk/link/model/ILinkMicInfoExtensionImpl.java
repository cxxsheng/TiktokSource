package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267600ATz;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicInfoExtensionImpl extends ModelExtensionBase<com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo, ILinkMicInfo> implements ILinkMicInfo, C07WH {
    public final long interactId;
    public final String interactIdStr;
    public final String rtcInfo;
    public final long vendor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicInfoExtensionImpl(com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public ILinkMicInfoExtensionImpl() {
        this((com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo) ((FlexModel) C21248617yr.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicInfo
    public long getInteractId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicInfo.Companion.getClass();
        return ((Long) dataNode.get(C267600ATz.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicInfo
    public String getInteractIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicInfo.Companion.getClass();
        return (String) dataNode.get(C267600ATz.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicInfo
    public String getRtcInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicInfo.Companion.getClass();
        return (String) dataNode.get(C267600ATz.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicInfo
    public long getVendor() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicInfo.Companion.getClass();
        return ((Long) dataNode.get(C267600ATz.LJ, 0L)).longValue();
    }
}
