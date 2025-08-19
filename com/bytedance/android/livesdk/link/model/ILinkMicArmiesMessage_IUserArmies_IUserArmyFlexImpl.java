package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2528209oj;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage;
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
public class ILinkMicArmiesMessage_IUserArmies_IUserArmyFlexImpl extends FlexModelBase<ILinkMicArmiesMessage.IUserArmies.IUserArmy> implements ILinkMicArmiesMessage.IUserArmies.IUserArmy, C07WH {
    public IImageModel avatar;
    public NullableCachedModelProperty<IImageModel> avatarDelegate;
    public String nickname;
    public long score;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public IImageModel getAvatar() {
        return this.avatarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public void setAvatar(IImageModel iImageModel) {
        this.avatarDelegate.setValue(iImageModel);
    }

    public ILinkMicArmiesMessage_IUserArmies_IUserArmyFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkMicArmiesMessage.IUserArmies.IUserArmy.class));
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528209oj.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public String getNickname() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        return (String) dataNode.get(C2528209oj.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        return ((Long) dataNode.get(C2528209oj.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        Long l = (Long) dataNode.get(C2528209oj.LJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public void setNickname(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        dataNode.set(C2528209oj.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage.IUserArmies.IUserArmy
    public void setScore(long j) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        dataNode.set(C2528209oj.LIZIZ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkMicArmiesMessage_IUserArmies_IUserArmyFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkMicArmiesMessage.IUserArmies.IUserArmy.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528209oj.LIZLLL, null);
        getDataNode().initWith(reader, C2528209oj.LJFF);
    }
}
