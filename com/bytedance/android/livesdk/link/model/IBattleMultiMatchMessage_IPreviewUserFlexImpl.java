package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2480209gz;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage;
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
public class IBattleMultiMatchMessage_IPreviewUserFlexImpl extends FlexModelBase<IBattleMultiMatchMessage.IPreviewUser> implements IBattleMultiMatchMessage.IPreviewUser, C07WH {
    public final IImageModel avatar;
    public NullableCachedModelProperty<IImageModel> avatarDelegate;
    public final String nickName;

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage.IPreviewUser
    public IImageModel getAvatar() {
        return this.avatarDelegate.getValue();
    }

    public IBattleMultiMatchMessage_IPreviewUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleMultiMatchMessage.IPreviewUser.class));
        IBattleMultiMatchMessage.IPreviewUser.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2480209gz.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage.IPreviewUser
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.IPreviewUser.Companion.getClass();
        return (String) dataNode.get(C2480209gz.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleMultiMatchMessage_IPreviewUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleMultiMatchMessage.IPreviewUser.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2480209gz.LIZJ, null);
        getDataNode().initWith(reader, C2480209gz.LIZLLL);
    }
}
