package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C267950AVi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomLinkInfoBase;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRoomLinkInfoExtensionImpl extends ModelExtensionBase<IRoomLinkInfoBase, IRoomLinkInfo> implements IRoomLinkInfo, C07WH {
    public final List<ILinkMicBattleScore> battleScorePairList;
    public final ILinkMicBattleSetting battleSetting;
    public NullableCachedModelProperty<ILinkMicBattleSetting> battleSettingDelegate;
    public final long channelId;
    public final ILinkMicChannelInfo channelInfo;
    public NullableCachedModelProperty<ILinkMicChannelInfo> channelInfoDelegate;
    public final String guestId;

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkInfo
    public ILinkMicBattleSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkInfo
    public ILinkMicChannelInfo getChannelInfo() {
        return this.channelInfoDelegate.getValue();
    }

    public IRoomLinkInfoExtensionImpl() {
        this((IRoomLinkInfoBase) ((FlexModel) C21248617yr.LIZLLL(IRoomLinkInfoBase.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkInfo
    public List<ILinkMicBattleScore> getBattleScorePairList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRoomLinkInfo.Companion.getClass();
        return (List) dataNode.get(C267950AVi.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkInfo
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IRoomLinkInfo.Companion.getClass();
        return ((Long) dataNode.get(C267950AVi.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRoomLinkInfo
    public String getGuestId() {
        FlexDataNode dataNode = getDataNode();
        IRoomLinkInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C267950AVi.LJFF, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IRoomLinkInfoExtensionImpl(IRoomLinkInfoBase flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IRoomLinkInfo.Companion.getClass();
        this.channelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267950AVi.LIZJ, null);
        this.battleSettingDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C267950AVi.LIZLLL, null);
    }
}
