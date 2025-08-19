package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorGameRoleInfoExtensionImpl extends ModelExtensionBase<IAnchorGameRoleBridge, IAnchorGameRoleInfo> implements IAnchorGameRoleInfo, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorGameRoleInfoExtensionImpl(IAnchorGameRoleBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public final String getContent() {
        return getFlexInstance().getContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public final Integer getRole() {
        return getFlexInstance().getRole();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public final void setContent(String str) {
        getFlexInstance().setContent(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public final void setRole(Integer num) {
        getFlexInstance().setRole(num);
    }

    public IAnchorGameRoleInfoExtensionImpl() {
        this((IAnchorGameRoleBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorGameRoleBridge.class)));
    }
}
