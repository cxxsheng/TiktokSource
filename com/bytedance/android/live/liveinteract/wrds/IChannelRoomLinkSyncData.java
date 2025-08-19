package com.bytedance.android.live.liveinteract.wrds;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IChannelRoomLinkSyncData extends FlexModel<IChannelRoomLinkSyncData> {

    /* renamed from: com.bytedance.android.live.liveinteract.wrds.IChannelRoomLinkSyncData$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void getChannelLinkUsers$annotations() {
        }

        public static /* synthetic */ void getRtcRoomIdStr$annotations() {
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<IChannelLinkUser> getChannelLinkUsers();

    String getRtcRoomIdStr();
}
