package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV2;
import com.bytedance.android.livesdk.link.model.IRegisteredUserGroup;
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
public class IRegisteredUserGroup_IRegisteredUserFlexImpl extends FlexModelBase<IRegisteredUserGroup.IRegisteredUser> implements IRegisteredUserGroup.IRegisteredUser, C07WH {
    public final String descText;
    public final IBattleUserInfo user;
    public NullableCachedModelProperty<IBattleUserInfo> userDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IRegisteredUserGroup.IRegisteredUser
    public IBattleUserInfo getUser() {
        return this.userDelegate.getValue();
    }

    public IRegisteredUserGroup_IRegisteredUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRegisteredUserGroup.IRegisteredUser.class));
        IRegisteredUserGroup.IRegisteredUser.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AV2.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRegisteredUserGroup.IRegisteredUser
    public String getDescText() {
        FlexDataNode dataNode = getDataNode();
        IRegisteredUserGroup.IRegisteredUser.Companion.getClass();
        return (String) dataNode.get(C0AV2.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRegisteredUserGroup_IRegisteredUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRegisteredUserGroup.IRegisteredUser.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AV2.LIZIZ, null);
        getDataNode().initWith(reader, C0AV2.LIZLLL);
    }
}
