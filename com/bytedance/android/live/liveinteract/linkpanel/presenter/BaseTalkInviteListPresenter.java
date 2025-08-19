package com.bytedance.android.live.liveinteract.linkpanel.presenter;

import X.C0BV3;
import X.C0BV4;
import X.C293700BWj;
import X.InterfaceC1419010mvA;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes52.dex */
public abstract class BaseTalkInviteListPresenter extends C0BV4 {
    public final IRoom LIZJ;

    @Override // X.C0BV4
    public final void LIZLLL(boolean z) {
        byte b;
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
        long id = iRoom.getId();
        if (z) {
            b = (byte) 3;
        } else {
            b = 2;
        }
        ((InterfaceC1419010mvA) linkAnchorApi.getInviteList(id, b).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 25), 105), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 26), 105));
    }

    @Override // X.C0BV4
    public final void LJ(ILinkPlayerInfoBridge userInfo) throws JSONException {
        String idString;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IBaseUser user = userInfo.getUser();
        Intrinsics.checkNotNull(user);
        String idString2 = user.getIdString();
        IBaseUser user2 = userInfo.getUser();
        Intrinsics.checkNotNull(user2);
        InteractLinkFullLinkMonitor.LJIIJJI(idString2, user2.getSecUid());
        C293700BWj.LIZ("panel_audience");
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        long roomId = iRoom.getRoomId();
        IBaseUser user3 = userInfo.getUser();
        String idString3 = null;
        if (user3 != null) {
            idString = user3.getIdString();
        } else {
            idString = null;
        }
        IBaseUser user4 = userInfo.getUser();
        if (user4 != null) {
            idString3 = user4.getIdString();
        }
        IBaseUser user5 = userInfo.getUser();
        Intrinsics.checkNotNull(user5);
        String string = new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(user5.getIdString())).toString();
        IBaseUser user6 = userInfo.getUser();
        Intrinsics.checkNotNull(user6);
        ((InterfaceC918970Zue) linkAudienceApi.invite(roomId, idString, idString3, string, new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(user6.getIdString())).toString(), 1, -1, 0, 0, 0L, 0).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, userInfo, jCurrentTimeMillis, 4), 105), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(userInfo, jCurrentTimeMillis, this, 5), 105));
    }

    @Override // X.C0BV4
    public final void LJFF(ILinkPlayerInfoBridge userInfo) throws JSONException {
        String idString;
        String secUid;
        String idString2;
        String idString3;
        String idString4;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        IRoom iRoom = this.LIZJ;
        if (iRoom == null) {
            return;
        }
        C293700BWj.LIZ("panel_friend");
        IBaseUser user = userInfo.getUser();
        if (user == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        IBaseUser user2 = userInfo.getUser();
        String idString5 = null;
        if (user2 != null) {
            secUid = user2.getSecUid();
        } else {
            secUid = null;
        }
        InteractLinkFullLinkMonitor.LJIIJJI(idString, secUid);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        long id = iRoom.getId();
        IBaseUser user3 = userInfo.getUser();
        if (user3 != null) {
            idString2 = user3.getIdString();
        } else {
            idString2 = null;
        }
        IBaseUser user4 = userInfo.getUser();
        if (user4 != null) {
            idString3 = user4.getIdString();
        } else {
            idString3 = null;
        }
        IBaseUser user5 = userInfo.getUser();
        if (user5 != null) {
            idString4 = user5.getIdString();
        } else {
            idString4 = null;
        }
        String string = new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(idString4)).toString();
        IBaseUser user6 = userInfo.getUser();
        if (user6 != null) {
            idString5 = user6.getIdString();
        }
        ((InterfaceC918970Zue) linkAudienceApi.invite(id, idString2, idString3, string, new JSONArray((Collection) CollectionsKt__CollectionsJVMKt.listOf(idString5)).toString(), 0, 0, 0, 0, 0L, 0).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, userInfo, jCurrentTimeMillis, 6), 105), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(userInfo, jCurrentTimeMillis, this, 7), 105));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkInviteListPresenter(IRoom iRoom, C0BV3 view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = iRoom;
    }
}
