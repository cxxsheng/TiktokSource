package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface NewPlayerInfoListData extends FlexModel<NewPlayerInfoListData> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ClientUIInfo getClientUiInfo();

    boolean getHasMore();

    ILinkerBaseInfo getLinkerBaseInfo();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    List<LinkmicPositionItem> getLockedPositions();

    List<IAnchorLinkUserBridge> getMPlayerInfo();

    List<LinkmicPositionItem> getPositions();

    List<IAnchorLinkUserBridge> getPreOnlineList();

    long getTotalCount();

    long getVersion();

    void setClientUiInfo(ClientUIInfo clientUIInfo);

    void setHasMore(boolean z);

    void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map);

    void setLockedPositions(List<? extends LinkmicPositionItem> list);

    void setMPlayerInfo(List<? extends IAnchorLinkUserBridge> list);

    void setPositions(List<? extends LinkmicPositionItem> list);

    void setPreOnlineList(List<? extends IAnchorLinkUserBridge> list);

    void setTotalCount(long j);

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247917yk LJIIJ;
        public static final C21247817yj LJIIJJI;

        static {
            C21247917yk c21247917yk = new C21247917yk("user", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(627));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("locked_positions", 4, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), AFLambdaS301S0000000_5.get$arr$(624));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("has_more", 2, C260360A2d.LIZJ, null);
            LIZLLL = c21247917yk3;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("total_count", 3, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("pre_link_users", 5, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(626));
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("positions", 7, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), AFLambdaS301S0000000_5.get$arr$(625));
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("linker_content_map", 8, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(623));
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("linker_base_info", 10, new C21247617yh("webcast.data.LinkerBaseInfo"), AFLambdaS301S0000000_5.get$arr$(622));
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("version", 6, c0a2z, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("client_ui_info", 11, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(621));
            LJIIJ = c21247917yk10;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk, c21247917yk7, c21247917yk9, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NewPlayerInfoListDataFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ListV2Response.ResponseData");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 10);
            LJIIJJI = new C21247817yj(NewPlayerInfoListDataFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
