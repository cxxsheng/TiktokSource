package com.bytedance.android.livesdk.interactivity;

import X.C059N;
import X.C07QV;
import X.C0B2F;
import X.C1576350r0w;
import X.C1580620r7p;
import X.C1580630r7q;
import X.C1580650r7s;
import X.C1582990rBe;
import X.C1583600rCd;
import X.C1589660rMP;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1709906g2;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1575530qzc;
import X.InterfaceC1575840r07;
import X.InterfaceC1576960r1v;
import X.InterfaceC1576970r1w;
import X.InterfaceC1577120r2B;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1587000rI7;
import X.InterfaceC1594190rTi;
import X.InterfaceC1597590rZC;
import X.InterfaceC1599400rc7;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.helper.DataContextExtKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.RecommendShortcutEmoji;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.event.BackRoomViewState;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public abstract class InteractivityPlatformContext extends C1627510sLS implements InterfaceC1583400rCJ {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f6564O;
    public final C951570alE A;
    public final C951570alE B;
    public final C951570alE C;
    public final C951570alE D;
    public final C951570alE E;
    public final C951570alE F;
    public final C951570alE G;
    public final C951570alE H;
    public final C951570alE I;

    /* renamed from: J, reason: collision with root package name */
    public final C951570alE f6565J;
    public final C951570alE K;
    public final C951570alE L;
    public final C951570alE M;
    public final C951570alE N;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6566m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6567t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public final C951570alE z;

    @Override // X.InterfaceC1583400rCJ
    public final boolean isAlive() {
        return !isCleared();
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Boolean> AO() {
        return (InterfaceC1162204Zt) this.H.LIZ(this, f6564O[32]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<AIClone> Bc0() {
        return (InterfaceC1702406ep) this.d.LIZ(this, f6564O[2]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Boolean> CQ0() {
        return (InterfaceC1162204Zt) this.I.LIZ(this, f6564O[33]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1575530qzc> Dr() {
        return (InterfaceC1702406ep) this.F.LIZ(this, f6564O[30]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InputFunctionList> EF() {
        return (InterfaceC1702406ep) this.y.LIZ(this, f6564O[23]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<MatchChatInfo> EI0() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, f6564O[14]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1576350r0w> G11() {
        return (InterfaceC1702406ep) this.K.LIZ(this, f6564O[35]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1594190rTi> GH() {
        return (InterfaceC1702406ep) this.M.LIZ(this, f6564O[37]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Boolean> Gb1() {
        return (InterfaceC1162204Zt) this.f6565J.LIZ(this, f6564O[34]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Boolean> Gw() {
        return (InterfaceC1162204Zt) this.D.LIZ(this, f6564O[28]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1576960r1v> LD0() {
        return (InterfaceC1702406ep) this.u.LIZ(this, f6564O[19]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<RecommendShortcutEmoji> Ow() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, f6564O[17]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1580620r7p> Pk() {
        return (InterfaceC1702406ep) this.v.LIZ(this, f6564O[20]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1585630rFu> Qf() {
        return (InterfaceC1702406ep) this.b.LIZ(this, f6564O[0]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162704Zy<ViewGroup> Ti1() {
        return (InterfaceC1162704Zy) this.o.LIZ(this, f6564O[13]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1599400rc7> U00() {
        return (InterfaceC1702406ep) this.r.LIZ(this, f6564O[16]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1580650r7s> U40() {
        return (InterfaceC1702406ep) this.k.LIZ(this, f6564O[9]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162704Zy<BackRoomViewState> We1() {
        return (InterfaceC1162704Zy) this.B.LIZ(this, f6564O[26]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1577120r2B> ZW0() {
        return (InterfaceC1702406ep) this.c.LIZ(this, f6564O[1]);
    }

    public final InterfaceC1162704Zy<C1582990rBe> Zk1() {
        return (InterfaceC1162704Zy) this.G.LIZ(this, f6564O[31]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1583600rCd> Zu() {
        return (InterfaceC1702406ep) this.x.LIZ(this, f6564O[22]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1587000rI7> c61() {
        return (InterfaceC1702406ep) this.f.LIZ(this, f6564O[4]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1580630r7q> cl0() {
        return (InterfaceC1702406ep) this.w.LIZ(this, f6564O[21]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<Boolean> dZ() {
        return (InterfaceC1702406ep) this.g.LIZ(this, f6564O[5]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162704Zy<C059N> g5() {
        return (InterfaceC1162704Zy) this.L.LIZ(this, f6564O[36]);
    }

    public InterfaceC1702406ep<C1709906g2> getDiggContext() {
        return (InterfaceC1702406ep) this.e.LIZ(this, f6564O[3]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<LikeIconInfo> getLikeIconInfo() {
        return (InterfaceC1162204Zt) this.A.LIZ(this, f6564O[25]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC639450Ovs> getLiveStream() {
        return (InterfaceC1702406ep) this.n.LIZ(this, f6564O[12]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1602690rhQ> jk1() {
        return (InterfaceC1702406ep) this.j.LIZ(this, f6564O[8]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162704Zy<InterfaceC1597590rZC> oG() {
        return (InterfaceC1162704Zy) this.f6566m.LIZ(this, f6564O[11]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1576970r1w> ql() {
        return (InterfaceC1702406ep) this.f6567t.LIZ(this, f6564O[18]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1589660rMP> vO() {
        return (InterfaceC1702406ep) this.q.LIZ(this, f6564O[15]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Boolean> wN() {
        return (InterfaceC1162204Zt) this.N.LIZ(this, f6564O[38]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1616790s4A<C0B2F> xN() {
        return (InterfaceC1616790s4A) this.C.LIZ(this, f6564O[27]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1575840r07> yl0() {
        return (InterfaceC1702406ep) this.E.LIZ(this, f6564O[29]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final Boolean lc() {
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLc;
        InterfaceC1585630rFu value = Qf().getValue();
        if (value != null && (interfaceC1162204ZtLc = value.lc()) != null) {
            return interfaceC1162204ZtLc.getValue();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractivityPlatformContext.class, "publicScreenContext", "getPublicScreenContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractivityPlatformContext.class, "aiCloneManager", "getAiCloneManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractivityPlatformContext.class, "aiCloneItem", "getAiCloneItem()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InteractivityPlatformContext.class, "diggContext", "getDiggContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InteractivityPlatformContext.class, "audienceOperateManager", "getAudienceOperateManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InteractivityPlatformContext.class, "highlightEnable", "getHighlightEnable()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InteractivityPlatformContext.class, "personalizedChannelManager", "getPersonalizedChannelManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InteractivityPlatformContext.class, "enterAnimVisibleStateStore", "getEnterAnimVisibleStateStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InteractivityPlatformContext.class, "degradeManager", "getDegradeManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InteractivityPlatformContext.class, "riskAdviseSyncModel", "getRiskAdviseSyncModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InteractivityPlatformContext.class, "isShowingPromotionCard", "isShowingPromotionCard()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InteractivityPlatformContext.class, "psTopContainer", "getPsTopContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InteractivityPlatformContext.class, "liveStream", "getLiveStream()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InteractivityPlatformContext.class, "matchTrayRootView", "getMatchTrayRootView()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InteractivityPlatformContext.class, "matchChatInfo", "getMatchChatInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InteractivityPlatformContext.class, "historyDataManager", "getHistoryDataManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InteractivityPlatformContext.class, "barrageContext", "getBarrageContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InteractivityPlatformContext.class, "recommendShortcutEmoji", "getRecommendShortcutEmoji()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InteractivityPlatformContext.class, "activityEmojiManager", "getActivityEmojiManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(InteractivityPlatformContext.class, "fusionEmojiManager", "getFusionEmojiManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(InteractivityPlatformContext.class, "inputPanelComponentSyncDataModelModel", "getInputPanelComponentSyncDataModelModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(InteractivityPlatformContext.class, "intercomSyncDataModel", "getIntercomSyncDataModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(InteractivityPlatformContext.class, "frequentChatInfo", "getFrequentChatInfo()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(InteractivityPlatformContext.class, "inputFunctionInfo", "getInputFunctionInfo()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(InteractivityPlatformContext.class, "fusionEmojiBanList", "getFusionEmojiBanList()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(InteractivityPlatformContext.class, "likeIconInfo", "getLikeIconInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(InteractivityPlatformContext.class, "backRoomViewState", "getBackRoomViewState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(InteractivityPlatformContext.class, "backRoomChanged", "getBackRoomChanged()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(InteractivityPlatformContext.class, "isUserBannedTalk", "isUserBannedTalk()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(InteractivityPlatformContext.class, "toolbarAndCommentShowCtrlManager", "getToolbarAndCommentShowCtrlManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(InteractivityPlatformContext.class, "quickCommentManager", "getQuickCommentManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(InteractivityPlatformContext.class, "wordAssociateResult", "getWordAssociateResult()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(InteractivityPlatformContext.class, "isFirstMessageConsumed", "isFirstMessageConsumed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(InteractivityPlatformContext.class, "myLiveEntranceHasShow", "getMyLiveEntranceHasShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(InteractivityPlatformContext.class, "aiEntranceHasShow", "getAiEntranceHasShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(InteractivityPlatformContext.class, "interactivityStat", "getInteractivityStat()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(InteractivityPlatformContext.class, "multiCameraContext", "getMultiCameraContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(InteractivityPlatformContext.class, "highlightContext", "getHighlightContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(InteractivityPlatformContext.class, "answerQuestionShow", "getAnswerQuestionShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl39);
        f6564O = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39};
    }

    public InteractivityPlatformContext() {
        C951570alE c951570alELIZIZ;
        C951570alE c951570alELIZIZ2;
        C951570alE c951570alELIZIZ3;
        C951570alE c951570alELIZIZ4;
        C951570alE c951570alELIZIZ5;
        C951570alE c951570alELIZIZ6;
        C951570alE c951570alELIZIZ7;
        C951570alE c951570alELIZIZ8;
        C951570alE c951570alELIZIZ9;
        C951570alE c951570alELIZIZ10;
        C951570alE c951570alELIZIZ11;
        C951570alE c951570alELIZIZ12;
        C951570alE c951570alELIZIZ13;
        C951570alE c951570alELIZIZ14;
        C951570alE c951570alELIZIZ15;
        C951570alE c951570alELIZIZ16;
        C951570alE c951570alELIZIZ17;
        if (C07QV.LIZ()) {
            c951570alELIZIZ = DataContextExtKt.LIZ(this, "aiCloneManager", AFLambdaS390S0000000_32.get$arr$(210));
        } else {
            c951570alELIZIZ = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(212));
        }
        this.c = c951570alELIZIZ;
        if (C07QV.LIZ()) {
            c951570alELIZIZ2 = DataContextExtKt.LIZ(this, "aiCloneItem", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.d = c951570alELIZIZ2;
        if (C07QV.LIZ()) {
            c951570alELIZIZ3 = DataContextExtKt.LIZ(this, "diggContext", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ3 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.e = c951570alELIZIZ3;
        if (C07QV.LIZ()) {
            c951570alELIZIZ4 = DataContextExtKt.LIZ(this, "audienceOperateManager", AFLambdaS390S0000000_32.get$arr$(214));
        } else {
            c951570alELIZIZ4 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(216));
        }
        this.f = c951570alELIZIZ4;
        this.g = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.h = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(229));
        this.i = ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        if (C07QV.LIZ()) {
            c951570alELIZIZ5 = DataContextExtKt.LIZ(this, "degradeManager", AFLambdaS390S0000000_32.get$arr$(218));
        } else {
            c951570alELIZIZ5 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(220));
        }
        this.j = c951570alELIZIZ5;
        if (C07QV.LIZ()) {
            c951570alELIZIZ6 = DataContextExtKt.LIZ(this, "riskAdviseSyncModel", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.k = c951570alELIZIZ6;
        Boolean bool = Boolean.FALSE;
        this.l = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6566m = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.n = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.o = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(227));
        this.p = C1606420rnR.LIZ(this, new MatchChatInfo(), AFLambdaS390S0000000_32.get$arr$(332));
        if (C07QV.LIZ()) {
            c951570alELIZIZ7 = DataContextExtKt.LIZ(this, "historyDataManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ7 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.q = c951570alELIZIZ7;
        if (C07QV.LIZ()) {
            c951570alELIZIZ8 = DataContextExtKt.LIZ(this, "barrageContext", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.r = c951570alELIZIZ8;
        this.s = C1606420rnR.LIZ(this, new RecommendShortcutEmoji(), AFLambdaS390S0000000_32.get$arr$(332));
        if (C07QV.LIZ()) {
            c951570alELIZIZ9 = DataContextExtKt.LIZ(this, "activityEmojiManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.f6567t = c951570alELIZIZ9;
        if (C07QV.LIZ()) {
            c951570alELIZIZ10 = DataContextExtKt.LIZ(this, "fusionEmojiManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ10 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.u = c951570alELIZIZ10;
        if (C07QV.LIZ()) {
            c951570alELIZIZ11 = DataContextExtKt.LIZ(this, "inputPanelComponentSyncDataModelModel", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ11 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.v = c951570alELIZIZ11;
        if (C07QV.LIZ()) {
            c951570alELIZIZ12 = DataContextExtKt.LIZ(this, "intercomSyncDataModel", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ12 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.w = c951570alELIZIZ12;
        if (C07QV.LIZ()) {
            c951570alELIZIZ13 = DataContextExtKt.LIZ(this, "frequentChatInfo", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ13 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.x = c951570alELIZIZ13;
        if (C07QV.LIZ()) {
            c951570alELIZIZ14 = DataContextExtKt.LIZ(this, "inputFunctionInfo", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ14 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.y = c951570alELIZIZ14;
        if (C07QV.LIZ()) {
            c951570alELIZIZ15 = DataContextExtKt.LIZ(this, "fusionEmojiBanList", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ15 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.z = c951570alELIZIZ15;
        this.A = C1606420rnR.LIZ(this, new LikeIconInfo(), AFLambdaS390S0000000_32.get$arr$(332));
        this.B = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.C = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.D = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(231));
        if (C07QV.LIZ()) {
            c951570alELIZIZ16 = DataContextExtKt.LIZ(this, "quickCommentManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ16 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.F = c951570alELIZIZ16;
        this.G = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.I = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6565J = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        if (C07QV.LIZ()) {
            c951570alELIZIZ17 = DataContextExtKt.LIZ(this, "interactivityStat", AFLambdaS390S0000000_32.get$arr$(224));
        } else {
            c951570alELIZIZ17 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(226));
        }
        this.K = c951570alELIZIZ17;
        this.L = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.M = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(222));
        this.N = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
