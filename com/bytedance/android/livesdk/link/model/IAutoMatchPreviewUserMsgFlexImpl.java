package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2562309uE;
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
public class IAutoMatchPreviewUserMsgFlexImpl extends FlexModelBase<IAutoMatchPreviewUserMsg> implements IAutoMatchPreviewUserMsg, C07WH {
    public IImageModel avatar;
    public NullableCachedModelProperty<IImageModel> avatarDelegate;
    public String nickName;

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUserMsg
    public IImageModel getAvatar() {
        return this.avatarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUserMsg
    public void setAvatar(IImageModel iImageModel) {
        this.avatarDelegate.setValue(iImageModel);
    }

    public IAutoMatchPreviewUserMsgFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAutoMatchPreviewUserMsg.class));
        IAutoMatchPreviewUserMsg.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2562309uE.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUserMsg
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchPreviewUserMsg.Companion.getClass();
        return (String) dataNode.get(C2562309uE.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUserMsg
    public void setNickName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IAutoMatchPreviewUserMsg.Companion.getClass();
        dataNode.set(C2562309uE.LIZIZ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAutoMatchPreviewUserMsgFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAutoMatchPreviewUserMsg.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2562309uE.LIZJ, null);
        getDataNode().initWith(reader, C2562309uE.LIZLLL);
    }
}
