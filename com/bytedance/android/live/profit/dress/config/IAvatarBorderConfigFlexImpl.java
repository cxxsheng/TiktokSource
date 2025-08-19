package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197417qb;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IAvatarBorderConfigFlexImpl extends FlexModelBase<IAvatarBorderConfig> implements IAvatarBorderConfig, C07WH {
    public final IImageModel avatarBorder;
    public NullableCachedModelProperty<IImageModel> avatarBorderDelegate;
    public final IImageModel thumbAvatarBorder;
    public NullableCachedModelProperty<IImageModel> thumbAvatarBorderDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IAvatarBorderConfig
    public IImageModel getAvatarBorder() {
        return this.avatarBorderDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IAvatarBorderConfig
    public IImageModel getThumbAvatarBorder() {
        return this.thumbAvatarBorderDelegate.getValue();
    }

    public IAvatarBorderConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAvatarBorderConfig.class));
        IAvatarBorderConfig.Companion.getClass();
        this.avatarBorderDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197417qb.LIZIZ, null);
        this.thumbAvatarBorderDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197417qb.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAvatarBorderConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAvatarBorderConfig.Companion.getClass();
        this.avatarBorderDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197417qb.LIZIZ, null);
        this.thumbAvatarBorderDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197417qb.LIZJ, null);
        getDataNode().initWith(reader, C21197417qb.LIZLLL);
    }
}
