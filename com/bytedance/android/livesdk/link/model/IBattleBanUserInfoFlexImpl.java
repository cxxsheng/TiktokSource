package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWN;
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
public class IBattleBanUserInfoFlexImpl extends FlexModelBase<IBattleBanUserInfo> implements IBattleBanUserInfo, C07WH {
    public final long autoRemoveTime;
    public final IImageModel avatarThumb;
    public NullableCachedModelProperty<IImageModel> avatarThumbDelegate;
    public final int gender;
    public final String nickName;
    public final long rivalLivingRoomId;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.IBattleBanUserInfo
    public IImageModel getAvatarThumb() {
        return this.avatarThumbDelegate.getValue();
    }

    public IBattleBanUserInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleBanUserInfo.class));
        IBattleBanUserInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWN.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBanUserInfo
    public long getAutoRemoveTime() {
        FlexDataNode dataNode = getDataNode();
        IBattleBanUserInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWN.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBanUserInfo
    public int getGender() {
        FlexDataNode dataNode = getDataNode();
        IBattleBanUserInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AWN.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBanUserInfo
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        IBattleBanUserInfo.Companion.getClass();
        return (String) dataNode.get(C0AWN.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBanUserInfo
    public long getRivalLivingRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleBanUserInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWN.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBanUserInfo
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleBanUserInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C0AWN.LJI, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleBanUserInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleBanUserInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWN.LIZJ, null);
        getDataNode().initWith(reader, C0AWN.LJII);
    }
}
