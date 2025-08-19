package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVP;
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
public class IBaseUserInfoFlexImpl extends FlexModelBase<IBaseUserInfo> implements IBaseUserInfo, C07WH {
    public final IImageModel avatarThumb;
    public NullableCachedModelProperty<IImageModel> avatarThumbDelegate;
    public final int gender;
    public final String nickName;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.IBaseUserInfo
    public IImageModel getAvatarThumb() {
        return this.avatarThumbDelegate.getValue();
    }

    public IBaseUserInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBaseUserInfo.class));
        IBaseUserInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVP.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBaseUserInfo
    public int getGender() {
        FlexDataNode dataNode = getDataNode();
        IBaseUserInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AVP.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBaseUserInfo
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        IBaseUserInfo.Companion.getClass();
        return (String) dataNode.get(C0AVP.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBaseUserInfo
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBaseUserInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C0AVP.LJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBaseUserInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBaseUserInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVP.LIZJ, null);
        getDataNode().initWith(reader, C0AVP.LJFF);
    }
}
