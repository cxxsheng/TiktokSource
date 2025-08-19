package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267790AUs;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPkBarActionLinkmicFlexImpl extends FlexModelBase<IPkBarActionLinkmic> implements IPkBarActionLinkmic, C07WH {
    public final String actionContent;
    public final IImageModel actionImg;
    public NullableCachedModelProperty<IImageModel> actionImgDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IPkBarActionLinkmic
    public IImageModel getActionImg() {
        return this.actionImgDelegate.getValue();
    }

    public IPkBarActionLinkmicFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkBarActionLinkmic.class));
        IPkBarActionLinkmic.Companion.getClass();
        this.actionImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267790AUs.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkBarActionLinkmic
    public String getActionContent() {
        FlexDataNode dataNode = getDataNode();
        IPkBarActionLinkmic.Companion.getClass();
        return (String) dataNode.get(C267790AUs.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkBarActionLinkmicFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPkBarActionLinkmic.Companion.getClass();
        this.actionImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267790AUs.LIZJ, null);
        getDataNode().initWith(reader, C267790AUs.LIZLLL);
    }
}
