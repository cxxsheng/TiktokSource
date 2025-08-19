package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268220AWj;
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
public class IAutoMatchPreviewUserFlexImpl extends FlexModelBase<IAutoMatchPreviewUser> implements IAutoMatchPreviewUser, C07WH {
    public IImageModel avatar;
    public NullableCachedModelProperty<IImageModel> avatarDelegate;
    public String nickName;

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser
    public IImageModel getAvatar() {
        return this.avatarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser
    public void setAvatar(IImageModel iImageModel) {
        this.avatarDelegate.setValue(iImageModel);
    }

    public IAutoMatchPreviewUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAutoMatchPreviewUser.class));
        IAutoMatchPreviewUser.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268220AWj.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchPreviewUser.Companion.getClass();
        return (String) dataNode.get(C268220AWj.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser
    public void setNickName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IAutoMatchPreviewUser.Companion.getClass();
        dataNode.set(C268220AWj.LIZIZ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAutoMatchPreviewUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAutoMatchPreviewUser.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C268220AWj.LIZJ, null);
        getDataNode().initWith(reader, C268220AWj.LIZLLL);
    }
}
