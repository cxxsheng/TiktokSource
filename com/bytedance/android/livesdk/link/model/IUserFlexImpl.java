package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVV;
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
public class IUserFlexImpl extends FlexModelBase<IUser> implements IUser, C07WH {
    public final String desc;
    public final IBattleUserInfo user;
    public NullableCachedModelProperty<IBattleUserInfo> userDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IUser
    public IBattleUserInfo getUser() {
        return this.userDelegate.getValue();
    }

    public IUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUser.class));
        IUser.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVV.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IUser
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        IUser.Companion.getClass();
        return (String) dataNode.get(C0AVV.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IUser.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVV.LIZIZ, null);
        getDataNode().initWith(reader, C0AVV.LIZLLL);
    }
}
