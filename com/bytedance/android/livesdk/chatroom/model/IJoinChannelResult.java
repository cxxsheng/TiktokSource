package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IJoinChannelResult extends InterfaceC21248217yn<IJoinChannelResultBridge>, IJoinChannelResultBridge {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    int getApplyType();

    ICityEffect getCityEffect();

    ClientUIInfo getClientUiInfo();

    DelegateSetting getDelegateSetting();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    ILinkerGame getLinkGameInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    List<IAnchorLinkUserBridge> getLinkedUsers();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    String getLiveCoreSettings();

    IMatchEffect getMatchEffect();

    boolean getPaidLinkmic();

    long getPayCount();

    String getPrompt();

    String getPromptWithEarphone();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge, X.C0CA8
    /* synthetic */ String getToken();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    long getVersion();

    void setApplyType(int i);

    void setCityEffect(ICityEffect iCityEffect);

    void setClientUiInfo(ClientUIInfo clientUIInfo);

    void setDelegateSetting(DelegateSetting delegateSetting);

    void setLinkGameInfo(ILinkerGame iLinkerGame);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list);

    void setLiveCoreSettings(String str);

    void setMatchEffect(IMatchEffect iMatchEffect);

    void setPaidLinkmic(boolean z);

    void setPayCount(long j);

    void setPrompt(String str);

    void setPromptWithEarphone(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    /* synthetic */ void setToken(String str);

    void setVersion(long j);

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
        public static final C21247917yk LJIIJJI;
        public static final C21247917yk LJIIL;
        public static final C21247917yk LJIILIIL;
        public static final C21247917yk LJIILJJIL;
        public static final C21247817yj LJIILL;

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("prompt", 1, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("delegate_setting", 2, new C21247617yh("webcast.api.linkmic_audience.JoinChannelResponse.DelegateSetting"), AFLambdaS301S0000000_5.get$arr$(802));
            LIZJ = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("pay_count", 5, c0a2z, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("live_core_settings", 4, c260390A2g, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("version", 7, c0a2z, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("linked_users", 6, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(804));
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("match_effect", 9, new C21247617yh("webcast.im.MatchEffect"), AFLambdaS301S0000000_5.get$arr$(806));
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("city_effect", 10, new C21247617yh("webcast.im.CityEffect"), AFLambdaS301S0000000_5.get$arr$(800));
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("apply_type", 8, C260330A2a.LIZJ, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("is_paid_linkmic", 12, C260360A2d.LIZJ, null);
            LJIIJ = c21247917yk10;
            C21247917yk c21247917yk11 = new C21247917yk("prompt_with_earphone", 13, c260390A2g, null);
            LJIIJJI = c21247917yk11;
            C21247917yk c21247917yk12 = new C21247917yk("link_game_info", 15, new C21247617yh("webcast.data.LinkGameInfo"), AFLambdaS301S0000000_5.get$arr$(803));
            LJIIL = c21247917yk12;
            C21247917yk c21247917yk13 = new C21247917yk("linker_content_map", 16, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(805));
            LJIILIIL = c21247917yk13;
            C21247917yk c21247917yk14 = new C21247917yk("client_ui_info", 17, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(801));
            LJIILJJIL = c21247917yk14;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk13, c21247917yk14, c21247917yk7, c21247917yk6, c21247917yk8, c21247917yk11, c21247917yk2, c21247917yk12, c21247917yk10, c21247917yk, c21247917yk9};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IJoinChannelResultExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.JoinChannelResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IJoinChannelResultBridge.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 14);
            LJIILL = new C21247817yj(IJoinChannelResultExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
