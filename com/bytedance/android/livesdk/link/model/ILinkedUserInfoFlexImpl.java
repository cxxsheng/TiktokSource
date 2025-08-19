package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVL;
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
public class ILinkedUserInfoFlexImpl extends FlexModelBase<ILinkedUserInfo> implements ILinkedUserInfo, C07WH {
    public final IImageModel avatarThumb;
    public NullableCachedModelProperty<IImageModel> avatarThumbDelegate;
    public final String nickName;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.ILinkedUserInfo
    public IImageModel getAvatarThumb() {
        return this.avatarThumbDelegate.getValue();
    }

    public ILinkedUserInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkedUserInfo.class));
        ILinkedUserInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVL.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkedUserInfo
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        ILinkedUserInfo.Companion.getClass();
        return (String) dataNode.get(C0AVL.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkedUserInfo
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkedUserInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C0AVL.LIZLLL, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkedUserInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkedUserInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVL.LIZJ, null);
        getDataNode().initWith(reader, C0AVL.LJ);
    }
}
