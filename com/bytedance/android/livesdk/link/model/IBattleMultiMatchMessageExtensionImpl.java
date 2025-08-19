package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2480109gy;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleMultiMatchMessageExtensionImpl extends ModelExtensionBase<IBattleMultiMatchMessageBridge, IBattleMultiMatchMessage> implements IBattleMultiMatchMessage, C07WH {
    public long defaultWaitLimit;
    public long expectTime;
    public long inviteLimitSec;
    public int matchStatus;
    public long matchType;
    public final List<IBattleMultiMatchMessage.IPreviewUser> previewUsers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleMultiMatchMessageExtensionImpl(IBattleMultiMatchMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleMultiMatchMessageExtensionImpl() {
        this((IBattleMultiMatchMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleMultiMatchMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public long getDefaultWaitLimit() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        return ((Long) dataNode.get(C2480109gy.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public long getExpectTime() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        return ((Long) dataNode.get(C2480109gy.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public long getInviteLimitSec() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        return ((Long) dataNode.get(C2480109gy.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public int getMatchStatus() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2480109gy.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        return ((Long) dataNode.get(C2480109gy.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public List<IBattleMultiMatchMessage.IPreviewUser> getPreviewUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        return (List) dataNode.get(C2480109gy.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public void setDefaultWaitLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        dataNode.set(C2480109gy.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public void setExpectTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        dataNode.set(C2480109gy.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public void setInviteLimitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        dataNode.set(C2480109gy.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public void setMatchStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        dataNode.set(C2480109gy.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage
    public void setMatchType(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleMultiMatchMessage.Companion.getClass();
        dataNode.set(C2480109gy.LJI, Long.valueOf(j));
    }
}
