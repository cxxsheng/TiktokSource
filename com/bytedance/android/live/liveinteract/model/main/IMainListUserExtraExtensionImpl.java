package com.bytedance.android.live.liveinteract.model.main;

import X.C07WH;
import X.C0A5M;
import X.C21248617yr;
import com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge;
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
public class IMainListUserExtraExtensionImpl extends ModelExtensionBase<IListUserExtraBridge, IMainListUserExtra> implements IMainListUserExtra, C07WH {
    public final List<Long> rankUserIds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainListUserExtraExtensionImpl(IListUserExtraBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final long getAppId() {
        return getFlexInstance().getAppId();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final long getClientVersion() {
        return getFlexInstance().getClientVersion();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final long getCurrentTime() {
        return getFlexInstance().getCurrentTime();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final String getDevicePlatform() {
        return getFlexInstance().getDevicePlatform();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final long getExpectLeaveTime() {
        return getFlexInstance().getExpectLeaveTime();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final long getFanTicket() {
        return getFlexInstance().getFanTicket();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final String getFanTicketFuzzyStr() {
        return getFlexInstance().getFanTicketFuzzyStr();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final String getFanTicketRealStr() {
        return getFlexInstance().getFanTicketRealStr();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final long getJoinChannelTime() {
        return getFlexInstance().getJoinChannelTime();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final int getListUserRole() {
        return getFlexInstance().getListUserRole();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public final boolean isHost() {
        return getFlexInstance().isHost();
    }

    public IMainListUserExtraExtensionImpl() {
        this((IListUserExtraBridge) ((FlexModel) C21248617yr.LIZLLL(IListUserExtraBridge.class)));
    }

    @Override // com.bytedance.android.live.liveinteract.model.main.IMainListUserExtra
    public List<Long> getRankUserIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMainListUserExtra.Companion.getClass();
        return (List) dataNode.get(C0A5M.LIZIZ, arrayList);
    }
}
