package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C259860A0f;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ICloseChorusContentExtensionImpl extends ModelExtensionBase<ICloseChorusContentBridge, ICloseChorusContent> implements ICloseChorusContent, C07WH {
    public final String toast;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICloseChorusContentExtensionImpl(ICloseChorusContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.ICloseChorusContent, com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    public final IChorusInfo getChorusInfo() {
        return getFlexInstance().getChorusInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.ICloseChorusContent, com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    public final int getCloseReason() {
        return getFlexInstance().getCloseReason();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    public final String getCloserId() {
        return getFlexInstance().getCloserId();
    }

    public ICloseChorusContentExtensionImpl() {
        this((ICloseChorusContentBridge) ((FlexModel) C21248617yr.LIZLLL(ICloseChorusContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ICloseChorusContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ICloseChorusContent.Companion.getClass();
        return (String) dataNode.get(C259860A0f.LIZIZ, "");
    }
}
