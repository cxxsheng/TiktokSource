package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C260500A2r;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleMessageExtensionImpl extends ModelExtensionBase<ILinkMicBattleMessageBridge, ILinkMicBattleMessage> implements ILinkMicBattleMessage, C07WH {
    public final String battleAttachedInfo;
    public final IBattleMessageSetting battleSetting;
    public NullableCachedModelProperty<IBattleMessageSetting> battleSettingDelegate;
    public final Map<String, IBattleUserInfo> battleUserInfoMap;
    public final boolean canSwitchMulti;
    public final String eventTrackingInfo;
    public final ILinkIconConfig linkIconConfig;
    public NullableCachedModelProperty<ILinkIconConfig> linkIconConfigDelegate;
    public final String requestSource;
    public final IBattleSkinConfig skinConfig;
    public NullableCachedModelProperty<IBattleSkinConfig> skinConfigDelegate;
    public final int skinType;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public IBattleMessageSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public ILinkIconConfig getLinkIconConfig() {
        return this.linkIconConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public IBattleSkinConfig getSkinConfig() {
        return this.skinConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public ILinkMicBattleMessageExtensionImpl() {
        this((ILinkMicBattleMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBattleMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleMessage.Companion.getClass();
        return (String) dataNode.get(C260500A2r.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public boolean getCanSwitchMulti() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleMessage.Companion.getClass();
        return ((Boolean) dataNode.get(C260500A2r.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public String getEventTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleMessage.Companion.getClass();
        return (String) dataNode.get(C260500A2r.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public String getRequestSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleMessage.Companion.getClass();
        return (String) dataNode.get(C260500A2r.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public int getSkinType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleMessage.Companion.getClass();
        return ((Integer) dataNode.get(C260500A2r.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage
    public Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleMessage.Companion.getClass();
        Map map = (Map) dataNode.get(C260500A2r.LJIIIZ, linkedHashMap);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey().toString(), entry.getValue());
        }
        return linkedHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleMessageExtensionImpl(ILinkMicBattleMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBattleMessage.Companion.getClass();
        this.battleSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C260500A2r.LIZIZ, null);
        this.skinConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C260500A2r.LIZLLL, null);
        this.linkIconConfigDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C260500A2r.LJFF, null);
    }
}
