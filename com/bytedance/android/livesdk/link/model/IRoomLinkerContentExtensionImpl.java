package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public class IRoomLinkerContentExtensionImpl extends ModelExtensionBase<IRoomLinkerContentBridge, IRoomLinkerContent> implements IRoomLinkerContent, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IRoomLinkerContentExtensionImpl(IRoomLinkerContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public final String getAnchorIdString() {
        return getFlexInstance().getAnchorIdString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkerContent, com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, X.C0C39
    public final List<IAnchorLinkUserBridge> getLinkedUsers() {
        return getFlexInstance().getLinkedUsers();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public final long getLiveRoomMode() {
        return getFlexInstance().getLiveRoomMode();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public final long getMVersion() {
        return getFlexInstance().getMVersion();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkerContent, com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, X.C0C39
    public final int getRoomLinkSilenceStatus() {
        return getFlexInstance().getRoomLinkSilenceStatus();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkerContent, com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public final long getVersion() {
        return getFlexInstance().getVersion();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkerContent, com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    public final long isGuestAnchorBackground() {
        return getFlexInstance().isGuestAnchorBackground();
    }

    public IRoomLinkerContentExtensionImpl() {
        this((IRoomLinkerContentBridge) ((FlexModel) C21248617yr.LIZLLL(IRoomLinkerContentBridge.class)));
    }
}
