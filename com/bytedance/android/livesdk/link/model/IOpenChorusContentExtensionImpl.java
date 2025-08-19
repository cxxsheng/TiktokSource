package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A0X;
import X.C21248617yr;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IOpenChorusContentExtensionImpl extends ModelExtensionBase<IOpenChorusContentBridge, IOpenChorusContent> implements IOpenChorusContent, C07WH {
    public final String subSingerToast;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IOpenChorusContentExtensionImpl(IOpenChorusContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge
    public final IChorusInfo getChorusInfo() {
        return getFlexInstance().getChorusInfo();
    }

    public IOpenChorusContentExtensionImpl() {
        this((IOpenChorusContentBridge) ((FlexModel) C21248617yr.LIZLLL(IOpenChorusContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IOpenChorusContent
    public String getSubSingerToast() {
        FlexDataNode dataNode = getDataNode();
        IOpenChorusContent.Companion.getClass();
        return (String) dataNode.get(C0A0X.LIZIZ, "");
    }
}
