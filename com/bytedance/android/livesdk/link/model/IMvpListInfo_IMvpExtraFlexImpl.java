package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2528409ol;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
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
public class IMvpListInfo_IMvpExtraFlexImpl extends FlexModelBase<IMvpListInfo.IMvpExtra> implements IMvpListInfo.IMvpExtra, C07WH {
    public IImageModel avatar;
    public NullableCachedModelProperty<IImageModel> avatarDelegate;
    public String nickname;
    public long score;
    public String userId;

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public IImageModel getAvatar() {
        return this.avatarDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public void setAvatar(IImageModel iImageModel) {
        this.avatarDelegate.setValue(iImageModel);
    }

    public IMvpListInfo_IMvpExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMvpListInfo.IMvpExtra.class));
        IMvpListInfo.IMvpExtra.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528409ol.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public String getNickname() {
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.IMvpExtra.Companion.getClass();
        return (String) dataNode.get(C2528409ol.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.IMvpExtra.Companion.getClass();
        return ((Long) dataNode.get(C2528409ol.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.IMvpExtra.Companion.getClass();
        Long l = (Long) dataNode.get(C2528409ol.LJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public void setNickname(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.IMvpExtra.Companion.getClass();
        dataNode.set(C2528409ol.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public void setScore(long j) {
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.IMvpExtra.Companion.getClass();
        dataNode.set(C2528409ol.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo.IMvpExtra
    public void setUserId(String str) {
        Long lValueOf;
        if (str == null) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(Long.parseLong(str));
        }
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.IMvpExtra.Companion.getClass();
        dataNode.set(C2528409ol.LJ, lValueOf);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMvpListInfo_IMvpExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IMvpListInfo.IMvpExtra.Companion.getClass();
        this.avatarDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528409ol.LIZLLL, null);
        getDataNode().initWith(reader, C2528409ol.LJFF);
    }
}
