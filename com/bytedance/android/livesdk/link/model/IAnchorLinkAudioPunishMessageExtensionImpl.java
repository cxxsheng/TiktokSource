package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2500609kH;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkAudioPunishMessageExtensionImpl extends ModelExtensionBase<IAnchorLinkAudioPunishMessageBridge, IAnchorLinkAudioPunishMessage> implements IAnchorLinkAudioPunishMessage, C07WH {
    public final IAudioPunishInfo audioPunishInfo;
    public CachedModelProperty<IAudioPunishInfo> audioPunishInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkAudioPunishMessage
    public IAudioPunishInfo getAudioPunishInfo() {
        return this.audioPunishInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkAudioPunishMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkAudioPunishMessage, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IAnchorLinkAudioPunishMessageExtensionImpl() {
        this((IAnchorLinkAudioPunishMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkAudioPunishMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkAudioPunishMessageExtensionImpl(IAnchorLinkAudioPunishMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IAnchorLinkAudioPunishMessage.Companion.getClass();
        this.audioPunishInfoDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C2500609kH.LIZIZ, null);
    }
}
