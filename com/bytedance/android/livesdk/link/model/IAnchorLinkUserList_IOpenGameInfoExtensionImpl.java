package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkUserList_IOpenGameInfoExtensionImpl extends ModelExtensionBase<IOpenGameInfoBridge, IAnchorLinkUserList.IOpenGameInfo> implements IAnchorLinkUserList.IOpenGameInfo, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkUserList_IOpenGameInfoExtensionImpl(IOpenGameInfoBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final String getAppId() {
        return getFlexInstance().getAppId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final String getGameExtra() {
        return getFlexInstance().getGameExtra();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final long getGameId() {
        return getFlexInstance().getGameId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final long getGameType() {
        return getFlexInstance().getGameType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final String getLinkExtra() {
        return getFlexInstance().getLinkExtra();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final long getLinkGameId() {
        return getFlexInstance().getLinkGameId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final Map<String, IAnchorGameRoleBridge> getRoleInfos() {
        return getFlexInstance().getRoleInfos();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final IBaseStreamUrl getStreamUrl() {
        return getFlexInstance().getStreamUrl();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final void setAppId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setAppId(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final void setGameId(long j) {
        getFlexInstance().setGameId(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public final void setLinkGameId(long j) {
        getFlexInstance().setLinkGameId(j);
    }

    public IAnchorLinkUserList_IOpenGameInfoExtensionImpl() {
        this((IOpenGameInfoBridge) ((FlexModel) C21248617yr.LIZLLL(IOpenGameInfoBridge.class)));
    }
}
