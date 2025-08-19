package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkUserList_IBizExtraExtensionImpl extends ModelExtensionBase<IBizExtraBridge, IAnchorLinkUserList.IBizExtra> implements IAnchorLinkUserList.IBizExtra, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkUserList_IBizExtraExtensionImpl(IBizExtraBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge
    public final IOpenGameInfoBridge getOpenGameInfo() {
        return getFlexInstance().getOpenGameInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge
    public final void setOpenGameInfo(IOpenGameInfoBridge iOpenGameInfoBridge) {
        getFlexInstance().setOpenGameInfo(iOpenGameInfoBridge);
    }

    public IAnchorLinkUserList_IBizExtraExtensionImpl() {
        this((IBizExtraBridge) ((FlexModel) C21248617yr.LIZLLL(IBizExtraBridge.class)));
    }
}
