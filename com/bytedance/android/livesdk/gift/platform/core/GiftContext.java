package com.bytedance.android.livesdk.gift.platform.core;

import X.C0QGH;
import X.C0UH5;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1638800sdf;
import X.C1639730sfA;
import X.C1640330sg8;
import X.C1641000shD;
import X.C1642320sjL;
import X.C1642540sjh;
import X.C1643530slI;
import X.C1644760snH;
import X.C180U;
import X.C21046217Hl;
import X.C391701Xk;
import X.C951570alE;
import X.C960940b0L;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1644990sne;
import X.InterfaceC1702306eo;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DIYCardSelectType;
import com.bytedance.android.livesdk.log.model.WishComboDataLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class GiftContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] p2;
    public final C951570alE A;
    public final C951570alE B;
    public final C951570alE C;
    public final C951570alE C1;
    public final C951570alE D;
    public final C951570alE E;
    public final C951570alE F;
    public final C951570alE G;
    public final C951570alE H;
    public final C951570alE H0;
    public final C951570alE H1;
    public final C951570alE I;

    /* renamed from: J, reason: collision with root package name */
    public final C951570alE f6537J;
    public final C951570alE K;
    public final C951570alE L;
    public final C951570alE L0;
    public int L1;
    public final C951570alE M;
    public final C951570alE N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f6538O;
    public final C951570alE P;
    public final C951570alE P0;
    public final C951570alE P1;
    public final C951570alE Q;
    public final C951570alE R;
    public final C951570alE S;
    public final C951570alE T;
    public final long T1;
    public final C951570alE U;
    public final C951570alE V;
    public final C951570alE V0;
    public final C951570alE V1;
    public final C951570alE W;

    /* renamed from: X, reason: collision with root package name */
    public final C951570alE f6539X;

    /* renamed from: Y, reason: collision with root package name */
    public final C951570alE f6540Y;
    public final C951570alE Z;
    public final C951570alE b1;
    public final C951570alE b2;
    public final C951570alE g1;
    public final C951570alE g2;
    public final C951570alE p1;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6542t;
    public final C951570alE u;
    public final C951570alE u1;
    public final C951570alE v;
    public final C951570alE v1;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE x1;
    public final C951570alE y;
    public final C951570alE y1;
    public final C951570alE z;
    public final C951570alE b = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE c = ConstantKt.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(166));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(BalanceExecutionNormalLow.ID));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(158));
    public final C951570alE f = ConstantKt.LIZ(this, new C0UH5().create(), AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE j = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE k = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE l = ConstantKt.LIZ(this, new LinkedHashSet(), AFLambdaS390S0000000_32.get$arr$(164));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6541m = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE n = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE o = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE p = ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));

    public final InterfaceC1162204Zt<Integer> Al1() {
        return (InterfaceC1162204Zt) this.L0.LIZ(this, p2[61]);
    }

    public final InterfaceC1162204Zt<Boolean> Bl1() {
        return (InterfaceC1162204Zt) this.A.LIZ(this, p2[29]);
    }

    public final InterfaceC1162204Zt<Boolean> Cl1() {
        return (InterfaceC1162204Zt) this.B.LIZ(this, p2[30]);
    }

    public final InterfaceC1162204Zt<Integer> Dl1() {
        return (InterfaceC1162204Zt) this.p1.LIZ(this, p2[66]);
    }

    public final InterfaceC1162704Zy<C21046217Hl> El1() {
        return (InterfaceC1162704Zy) this.C1.LIZ(this, p2[71]);
    }

    public final InterfaceC1162704Zy<IRoom> Fl1() {
        return (InterfaceC1162704Zy) this.v.LIZ(this, p2[23]);
    }

    public final InterfaceC1162204Zt<C1642540sjh> Gl1() {
        return (InterfaceC1162204Zt) this.G.LIZ(this, p2[35]);
    }

    public final InterfaceC1616790s4A<Boolean> Hl1() {
        return (InterfaceC1616790s4A) this.i.LIZ(this, p2[7]);
    }

    public final InterfaceC1162704Zy<Boolean> Il1() {
        return (InterfaceC1162704Zy) this.o.LIZ(this, p2[13]);
    }

    public final InterfaceC1162204Zt<Boolean> Jl1() {
        return (InterfaceC1162204Zt) this.P0.LIZ(this, p2[62]);
    }

    public final InterfaceC1162204Zt<Boolean> Kl1() {
        return (InterfaceC1162204Zt) this.u.LIZ(this, p2[22]);
    }

    public final InterfaceC1162204Zt<Long> Zk1() {
        return (InterfaceC1162204Zt) this.K.LIZ(this, p2[40]);
    }

    public final InterfaceC1162204Zt<C391701Xk> al1() {
        return (InterfaceC1162204Zt) this.I.LIZ(this, p2[38]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.T.LIZ(this, p2[53]);
    }

    public final InterfaceC1162704Zy<C1640330sg8> cl1() {
        return (InterfaceC1162704Zy) this.P1.LIZ(this, p2[73]);
    }

    public final InterfaceC1162704Zy<Integer> dl1() {
        return (InterfaceC1162704Zy) this.n.LIZ(this, p2[12]);
    }

    public final InterfaceC1162704Zy<C1639730sfA> el1() {
        return (InterfaceC1162704Zy) this.V.LIZ(this, p2[55]);
    }

    public final InterfaceC1162204Zt<Long> fl1() {
        return (InterfaceC1162204Zt) this.R.LIZ(this, p2[50]);
    }

    public final InterfaceC1162204Zt<Boolean> gl1() {
        return (InterfaceC1162204Zt) this.F.LIZ(this, p2[34]);
    }

    public final InterfaceC1162204Zt<Boolean> hl1() {
        return (InterfaceC1162204Zt) this.E.LIZ(this, p2[33]);
    }

    public final InterfaceC1162204Zt<Long> il1() {
        return (InterfaceC1162204Zt) this.f6538O.LIZ(this, p2[47]);
    }

    public final InterfaceC1616790s4A<GiftStateMachineConfig.Event> jl1() {
        return (InterfaceC1616790s4A) this.b.LIZ(this, p2[0]);
    }

    public final InterfaceC1616790s4A<Boolean> kl1() {
        return (InterfaceC1616790s4A) this.f6540Y.LIZ(this, p2[58]);
    }

    public final InterfaceC1702306eo<Map<Long, C1643530slI>> ll1() {
        return (InterfaceC1702306eo) this.x.LIZ(this, p2[25]);
    }

    public final InterfaceC1162204Zt<String> ml1() {
        return (InterfaceC1162204Zt) this.f6541m.LIZ(this, p2[11]);
    }

    public final InterfaceC1162704Zy<Bundle> nl1() {
        return (InterfaceC1162704Zy) this.k.LIZ(this, p2[9]);
    }

    public final InterfaceC1162204Zt<Long> ol1() {
        return (InterfaceC1162204Zt) this.Q.LIZ(this, p2[49]);
    }

    public final InterfaceC1162204Zt<C0QGH> pl1() {
        return (InterfaceC1162204Zt) this.g2.LIZ(this, p2[76]);
    }

    public final InterfaceC1702306eo<Set<InterfaceC1644990sne>> ql1() {
        return (InterfaceC1702306eo) this.l.LIZ(this, p2[10]);
    }

    public final InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> rl1() {
        return (InterfaceC1702306eo) this.c.LIZ(this, p2[1]);
    }

    public final InterfaceC1162204Zt<Boolean> sl1() {
        return (InterfaceC1162204Zt) this.V1.LIZ(this, p2[74]);
    }

    public final InterfaceC1616790s4A<Unit> tl1() {
        return (InterfaceC1616790s4A) this.h.LIZ(this, p2[6]);
    }

    public final InterfaceC1162204Zt<C960940b0L> ul1() {
        return (InterfaceC1162204Zt) this.z.LIZ(this, p2[28]);
    }

    public final InterfaceC1162204Zt<C1644760snH> vl1() {
        return (InterfaceC1162204Zt) this.C.LIZ(this, p2[31]);
    }

    public final InterfaceC1162204Zt<C1642320sjL> wl1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, p2[20]);
    }

    public final InterfaceC1702306eo<C180U> xl1() {
        return (InterfaceC1702306eo) this.H.LIZ(this, p2[36]);
    }

    public final InterfaceC1702306eo<Map<String, CopyOnWriteArrayList<String>>> yl1() {
        return (InterfaceC1702306eo) this.y1.LIZ(this, p2[70]);
    }

    public final InterfaceC1702306eo<C1638800sdf> zl1() {
        return (InterfaceC1702306eo) this.q.LIZ(this, p2[16]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftContext.class, "giftActionManager", "getGiftActionManager()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftContext.class, "giftViewModelMap", "getGiftViewModelMap()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftContext.class, "giftPluginActionManager", "getGiftPluginActionManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftContext.class, "giftLazyActionManager", "getGiftLazyActionManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftContext.class, "giftConfigStore", "getGiftConfigStore()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftContext.class, "updateGiftBanner", "getUpdateGiftBanner()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftContext.class, "hideDialog", "getHideDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GiftContext.class, "toggleVideoGiftView", "getToggleVideoGiftView()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GiftContext.class, "needStopEffect", "getNeedStopEffect()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GiftContext.class, "giftLogExtra", "getGiftLogExtra()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GiftContext.class, "giftSendResultListeners", "getGiftSendResultListeners()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GiftContext.class, "giftListResultLogId", "getGiftListResultLogId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GiftContext.class, "currentSelectedGiftPosition", "getCurrentSelectedGiftPosition()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GiftContext.class, "isContinuous", "isContinuous()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GiftContext.class, "giftExhibitionMap", "getGiftExhibitionMap()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(GiftContext.class, "giftBuffIdToOriginIdMap", "getGiftBuffIdToOriginIdMap()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(GiftContext.class, "messageDispatcher", "getMessageDispatcher()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(GiftContext.class, "openGroupLiveDialog", "getOpenGroupLiveDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(GiftContext.class, "updateGiftTrayPosition", "getUpdateGiftTrayPosition()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(GiftContext.class, "lastClickRechargeSelectGift", "getLastClickRechargeSelectGift()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(GiftContext.class, "lastSendGiftId", "getLastSendGiftId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(GiftContext.class, "wishComboDataLog", "getWishComboDataLog()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(GiftContext.class, "isVS", "isVS()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(GiftContext.class, "room", "getRoom()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(GiftContext.class, "episodeId", "getEpisodeId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(GiftContext.class, "giftIdMapToInfo", "getGiftIdMapToInfo()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(GiftContext.class, "giftStructChangeEvent", "getGiftStructChangeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(GiftContext.class, "effectConfig", "getEffectConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(GiftContext.class, "hotRoomInfo", "getHotRoomInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(GiftContext.class, "needShowGiftEffectSwitch", "getNeedShowGiftEffectSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(GiftContext.class, "needShowGiftTraySwitch", "getNeedShowGiftTraySwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(GiftContext.class, "lastEventTimeStamp", "getLastEventTimeStamp()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(GiftContext.class, "assetFetchSaver", "getAssetFetchSaver()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(GiftContext.class, "effectVibrateSwitch", "getEffectVibrateSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(GiftContext.class, "effectAudioSwitch", "getEffectAudioSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(GiftContext.class, "rowLocation", "getRowLocation()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(GiftContext.class, "liveGiftComboWidget", "getLiveGiftComboWidget()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(GiftContext.class, "newGiftProp", "getNewGiftProp()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(GiftContext.class, "bubbleBuffLevel", "getBubbleBuffLevel()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(GiftContext.class, "openBigGiftDialogEvent", "getOpenBigGiftDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(GiftContext.class, "bigGiftKeyCount", "getBigGiftKeyCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(GiftContext.class, "viewHolderCreateTimes", "getViewHolderCreateTimes()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(GiftContext.class, "viewHolderBindTimes", "getViewHolderBindTimes()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl43);
        PropertyReference1Impl propertyReference1Impl44 = new PropertyReference1Impl(GiftContext.class, "sendGiftTime", "getSendGiftTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl44);
        PropertyReference1Impl propertyReference1Impl45 = new PropertyReference1Impl(GiftContext.class, "sendGiftMoney", "getSendGiftMoney()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl45);
        PropertyReference1Impl propertyReference1Impl46 = new PropertyReference1Impl(GiftContext.class, "degradeSetting", "getDegradeSetting()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl46);
        PropertyReference1Impl propertyReference1Impl47 = new PropertyReference1Impl(GiftContext.class, "isVSPadUseVerticalStyle", "isVSPadUseVerticalStyle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl47);
        PropertyReference1Impl propertyReference1Impl48 = new PropertyReference1Impl(GiftContext.class, "firstGiftImageRenderSucAt", "getFirstGiftImageRenderSucAt()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl48);
        PropertyReference1Impl propertyReference1Impl49 = new PropertyReference1Impl(GiftContext.class, "firstViewHolderAttached", "getFirstViewHolderAttached()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl49);
        PropertyReference1Impl propertyReference1Impl50 = new PropertyReference1Impl(GiftContext.class, "giftPanelFirstRenderTs", "getGiftPanelFirstRenderTs()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl50);
        PropertyReference1Impl propertyReference1Impl51 = new PropertyReference1Impl(GiftContext.class, "defaultGiftLocatedAt", "getDefaultGiftLocatedAt()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl51);
        PropertyReference1Impl propertyReference1Impl52 = new PropertyReference1Impl(GiftContext.class, "customizeBuffSelectType", "getCustomizeBuffSelectType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl52);
        PropertyReference1Impl propertyReference1Impl53 = new PropertyReference1Impl(GiftContext.class, "audienceListChange", "getAudienceListChange()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl53);
        PropertyReference1Impl propertyReference1Impl54 = new PropertyReference1Impl(GiftContext.class, "cancelComboForDegradeInMatch", "getCancelComboForDegradeInMatch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl54);
        PropertyReference1Impl propertyReference1Impl55 = new PropertyReference1Impl(GiftContext.class, "needSendCloseMessageSwitch", "getNeedSendCloseMessageSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl55);
        PropertyReference1Impl propertyReference1Impl56 = new PropertyReference1Impl(GiftContext.class, "currentSendTogetherInfo", "getCurrentSendTogetherInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl56);
        PropertyReference1Impl propertyReference1Impl57 = new PropertyReference1Impl(GiftContext.class, "sendTogetherSlotChangeEvent", "getSendTogetherSlotChangeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl57);
        PropertyReference1Impl propertyReference1Impl58 = new PropertyReference1Impl(GiftContext.class, "playLynxAlphaVideoEvent", "getPlayLynxAlphaVideoEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl58);
        PropertyReference1Impl propertyReference1Impl59 = new PropertyReference1Impl(GiftContext.class, "giftBannerShowEvent", "getGiftBannerShowEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl59);
        PropertyReference1Impl propertyReference1Impl60 = new PropertyReference1Impl(GiftContext.class, "giftDialogCloseEvent", "getGiftDialogCloseEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl60);
        PropertyReference1Impl propertyReference1Impl61 = new PropertyReference1Impl(GiftContext.class, "isGiftDialogOpen", "isGiftDialogOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl61);
        PropertyReference1Impl propertyReference1Impl62 = new PropertyReference1Impl(GiftContext.class, "msgCount", "getMsgCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl62);
        PropertyReference1Impl propertyReference1Impl63 = new PropertyReference1Impl(GiftContext.class, "isIntercept", "isIntercept()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl63);
        PropertyReference1Impl propertyReference1Impl64 = new PropertyReference1Impl(GiftContext.class, "giftTrayTempPosition", "getGiftTrayTempPosition()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl64);
        PropertyReference1Impl propertyReference1Impl65 = new PropertyReference1Impl(GiftContext.class, "toolbarGiftAnimController", "getToolbarGiftAnimController()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl65);
        PropertyReference1Impl propertyReference1Impl66 = new PropertyReference1Impl(GiftContext.class, "fastTaskGiftModel", "getFastTaskGiftModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl66);
        PropertyReference1Impl propertyReference1Impl67 = new PropertyReference1Impl(GiftContext.class, "pageType", "getPageType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl67);
        PropertyReference1Impl propertyReference1Impl68 = new PropertyReference1Impl(GiftContext.class, "giftTrayTempComboUpdateEvent", "getGiftTrayTempComboUpdateEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl68);
        PropertyReference1Impl propertyReference1Impl69 = new PropertyReference1Impl(GiftContext.class, "pkTrayTempContainer", "getPkTrayTempContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl69);
        PropertyReference1Impl propertyReference1Impl70 = new PropertyReference1Impl(GiftContext.class, "atmosphereContainer", "getAtmosphereContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl70);
        PropertyReference1Impl propertyReference1Impl71 = new PropertyReference1Impl(GiftContext.class, "loadedEffectResourceMap", "getLoadedEffectResourceMap()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl71);
        PropertyReference1Impl propertyReference1Impl72 = new PropertyReference1Impl(GiftContext.class, "pkBattlePropEffectWidget", "getPkBattlePropEffectWidget()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl72);
        PropertyReference1Impl propertyReference1Impl73 = new PropertyReference1Impl(GiftContext.class, "giftIcon", "getGiftIcon()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl73);
        PropertyReference1Impl propertyReference1Impl74 = new PropertyReference1Impl(GiftContext.class, "currentGiftEffect", "getCurrentGiftEffect()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl74);
        PropertyReference1Impl propertyReference1Impl75 = new PropertyReference1Impl(GiftContext.class, "hasLinkEffectSo", "getHasLinkEffectSo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl75);
        PropertyReference1Impl propertyReference1Impl76 = new PropertyReference1Impl(GiftContext.class, "giftTabMarginWidth", "getGiftTabMarginWidth()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl76);
        PropertyReference1Impl propertyReference1Impl77 = new PropertyReference1Impl(GiftContext.class, "giftRenderFilterWrapper", "getGiftRenderFilterWrapper()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl77);
        p2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43, propertyReference1Impl44, propertyReference1Impl45, propertyReference1Impl46, propertyReference1Impl47, propertyReference1Impl48, propertyReference1Impl49, propertyReference1Impl50, propertyReference1Impl51, propertyReference1Impl52, propertyReference1Impl53, propertyReference1Impl54, propertyReference1Impl55, propertyReference1Impl56, propertyReference1Impl57, propertyReference1Impl58, propertyReference1Impl59, propertyReference1Impl60, propertyReference1Impl61, propertyReference1Impl62, propertyReference1Impl63, propertyReference1Impl64, propertyReference1Impl65, propertyReference1Impl66, propertyReference1Impl67, propertyReference1Impl68, propertyReference1Impl69, propertyReference1Impl70, propertyReference1Impl71, propertyReference1Impl72, propertyReference1Impl73, propertyReference1Impl74, propertyReference1Impl75, propertyReference1Impl76, propertyReference1Impl77};
    }

    public GiftContext() {
        ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.q = ConstantKt.LIZ(this, new C1638800sdf(), AFLambdaS390S0000000_32.get$arr$(328));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.r = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.s = C1606420rnR.LIZ(this, new C1642320sjL(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f6542t = C1606420rnR.LIZ(this, new WishComboDataLog(), AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool = Boolean.FALSE;
        this.u = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.w = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.x = ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.y = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.z = C1606420rnR.LIZ(this, new C960940b0L(-1.0f, -1.0d, -1.0d), AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool2 = Boolean.TRUE;
        this.A = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.B = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.C = C1606420rnR.LIZ(this, new C1644760snH(0L, 0L, 0L, 0L, 0L), AFLambdaS390S0000000_32.get$arr$(332));
        this.D = ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.E = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.F = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.G = C1606420rnR.LIZ(this, new C1642540sjh(1, 2), AFLambdaS390S0000000_32.get$arr$(332));
        this.H = ConstantKt.LIZ(this, new C180U(), AFLambdaS390S0000000_32.get$arr$(328));
        ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.I = C1606420rnR.LIZ(this, new C391701Xk(0L, 0), AFLambdaS390S0000000_32.get$arr$(332));
        this.f6537J = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.K = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.L = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.M = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.N = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6538O = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.P = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Q = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.R = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.S = C1606420rnR.LIZ(this, DIYCardSelectType.IDLE, AFLambdaS390S0000000_32.get$arr$(332));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.T = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.U = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.V = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.W = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f6539X = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f6540Y = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.Z = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.H0 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.L0 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.P0 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.V0 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.b1 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(168));
        this.g1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p1 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.u1 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.v1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.x1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.y1 = ConstantKt.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.C1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.T1 = System.currentTimeMillis();
        this.V1 = C1606420rnR.LIZ(this, Boolean.valueOf(!C1641000shD.LIZIZ()), AFLambdaS390S0000000_32.get$arr$(332));
        this.b2 = C1606420rnR.LIZ(this, 133, AFLambdaS390S0000000_32.get$arr$(332));
        this.g2 = C1606420rnR.LIZ(this, new C0QGH() { // from class: X.0ZcC
            public static final /* synthetic */ int LJ = 0;
            public final C907540ZcD LIZ = new C907540ZcD();
            public final C907520ZcB LIZIZ = new C907520ZcB();
            public final Set<String> LIZJ = new LinkedHashSet();
            public final Set<String> LIZLLL = new LinkedHashSet();

            @Override // X.C0QGH
            public final boolean LJIIIIZZ() {
                return this.LIZJ.contains("");
            }

            @Override // X.C0QGH
            public final boolean LIZIZ() {
                for (String str : this.LIZJ) {
                    if (!Intrinsics.areEqual(str, "")) {
                        if (str != null) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }

            @Override // X.C0QGH
            public final void LJ(C20993716yq livecore) {
                Intrinsics.checkNotNullParameter(livecore, "livecore");
                C907540ZcD c907540ZcD = this.LIZ;
                InterfaceC20989816yD livecore2 = C20878516gG.LIZ(livecore);
                Intrinsics.checkNotNull(livecore2);
                c907540ZcD.getClass();
                Intrinsics.checkNotNullParameter(livecore2, "livecore");
                c907540ZcD.LIZ = livecore2;
            }

            @Override // X.C0QGH
            public final boolean LJIIJ(boolean z) {
                InterfaceC20989816yD interfaceC20989816yD;
                InterfaceC907550ZcE interfaceC907550ZcELJIJ;
                if (!z) {
                    return false;
                }
                C907540ZcD c907540ZcD = this.LIZ;
                if (!c907540ZcD.LIZIZ() || (interfaceC20989816yD = c907540ZcD.LIZ) == null || (interfaceC907550ZcELJIJ = interfaceC20989816yD.LJIJ()) == null) {
                    return false;
                }
                return interfaceC907550ZcELJIJ.isSingleInputMode();
            }

            @Override // X.C0QGH
            public final void LJFF(boolean z) {
                C906330ZaG currentClient;
                InterfaceC907550ZcE interfaceC907550ZcELJIJ;
                InterfaceC907550ZcE interfaceC907550ZcELJIJ2;
                if (z) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    if (c907540ZcD.LIZIZ() && c907540ZcD.LIZIZ) {
                        InterfaceC20989816yD interfaceC20989816yD = c907540ZcD.LIZ;
                        if (interfaceC20989816yD != null && (interfaceC907550ZcELJIJ2 = interfaceC20989816yD.LJIJ()) != null) {
                            interfaceC907550ZcELJIJ2.setSingleInputMode(false);
                        }
                        InterfaceC20989816yD interfaceC20989816yD2 = c907540ZcD.LIZ;
                        if (interfaceC20989816yD2 != null && (interfaceC907550ZcELJIJ = interfaceC20989816yD2.LJIJ()) != null) {
                            interfaceC907550ZcELJIJ.release();
                        }
                        c907540ZcD.LIZIZ = false;
                        c907540ZcD.LIZ = null;
                    }
                } else {
                    C907520ZcB c907520ZcB = this.LIZIZ;
                    if (c907520ZcB.LIZ && C907520ZcB.LIZIZ()) {
                        InterfaceC926160a6F interfaceC926160a6F = (InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class);
                        if (interfaceC926160a6F != null && (currentClient = interfaceC926160a6F.getCurrentClient()) != null) {
                            currentClient.LJI();
                        }
                        c907520ZcB.LIZ = false;
                    }
                }
                this.LIZJ.clear();
                this.LIZLLL.clear();
            }

            @Override // X.C0QGH
            public final void LJIIJJI(String value, boolean z) {
                C906330ZaG currentClient;
                InterfaceC20989816yD interfaceC20989816yD;
                InterfaceC907550ZcE interfaceC907550ZcELJIJ;
                InterfaceC631670OjK videoEffectManager;
                Intrinsics.checkNotNullParameter(value, "value");
                if (z) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    c907540ZcD.getClass();
                    if (c907540ZcD.LIZIZ() && (interfaceC20989816yD = c907540ZcD.LIZ) != null && (interfaceC907550ZcELJIJ = interfaceC20989816yD.LJIJ()) != null && (videoEffectManager = interfaceC907550ZcELJIJ.getVideoEffectManager()) != null) {
                        videoEffectManager.setRenderCacheString("LiveGrids", value);
                        return;
                    }
                    return;
                }
                this.LIZIZ.getClass();
                if (!C907520ZcB.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setRenderCacheStringValue error not init. isInit:");
                    sb.append(C907520ZcB.LIZIZ());
                    sb.append(", isEnable:");
                    sb.append(C907520ZcB.LIZ());
                    sb.append(", value:");
                    sb.append(value);
                    ALogger.i("zsben", StringBuilderCache.release(sb));
                    return;
                }
                InterfaceC926160a6F interfaceC926160a6F = (InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class);
                if (interfaceC926160a6F == null || (currentClient = interfaceC926160a6F.getCurrentClient()) == null) {
                    return;
                }
                currentClient.LJIIIZ(value);
            }

            @Override // X.C0QGH
            public final void LIZLLL(String[] nodes, final InterfaceC907490Zc8 callback, boolean z) {
                C906330ZaG currentClient;
                Intrinsics.checkNotNullParameter(nodes, "nodes");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (z) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    c907540ZcD.getClass();
                    if (!c907540ZcD.LIZIZ()) {
                        callback.onResult(-1);
                        return;
                    }
                    C0QHB c0qhbLIZ = C907540ZcD.LIZ();
                    if (c0qhbLIZ != null) {
                        c0qhbLIZ.LJIIJ(nodes);
                    }
                    callback.onResult(0);
                    return;
                }
                this.LIZIZ.getClass();
                if (C907520ZcB.LIZIZ() && C907520ZcB.LIZ()) {
                    String[] strArrLIZJ = C907520ZcB.LIZJ(nodes);
                    InterfaceC926160a6F interfaceC926160a6F = (InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class);
                    if (interfaceC926160a6F == null || (currentClient = interfaceC926160a6F.getCurrentClient()) == null) {
                        return;
                    }
                    currentClient.LJII(strArrLIZJ, new InterfaceC906470ZaU() { // from class: X.0ZcA
                        @Override // X.InterfaceC906470ZaU
                        public final void onResult(int i) {
                            callback.onResult(0);
                        }
                    });
                    return;
                }
                callback.onResult(-1);
            }

            @Override // X.C0QGH
            public final void LJI(int i, int i2, boolean z) {
                InterfaceC907550ZcE interfaceC907550ZcELJIJ;
                InterfaceC907550ZcE interfaceC907550ZcELJIJ2;
                if (z) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    if (c907540ZcD.LIZIZ()) {
                        InterfaceC20989816yD interfaceC20989816yD = c907540ZcD.LIZ;
                        if (interfaceC20989816yD != null) {
                            interfaceC907550ZcELJIJ = interfaceC20989816yD.LJIJ();
                        } else {
                            interfaceC907550ZcELJIJ = null;
                        }
                        if (interfaceC907550ZcELJIJ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setMixOutput livecore:");
                            sb.append(c907540ZcD.LIZ);
                            C1484260ocP.LIZLLL("zsben", StringBuilderCache.release(sb), false);
                            InterfaceC20989816yD interfaceC20989816yD2 = c907540ZcD.LIZ;
                            if (interfaceC20989816yD2 != null && (interfaceC907550ZcELJIJ2 = interfaceC20989816yD2.LJIJ()) != null) {
                                interfaceC907550ZcELJIJ2.setMixOutput(i, i2);
                                return;
                            }
                            return;
                        }
                        C1484260ocP.LIZIZ("zsben", "livecore?.renderFilter is null", false);
                        return;
                    }
                    return;
                }
                this.LIZIZ.getClass();
            }

            @Override // X.C0QGH
            public final void LJIIIZ(String scene, boolean z, boolean z2, boolean z3) {
                InterfaceC907550ZcE interfaceC907550ZcELJIJ;
                InterfaceC907550ZcE interfaceC907550ZcELJIJ2;
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (z) {
                    this.LIZLLL.add(scene);
                } else if (z3) {
                    this.LIZLLL.clear();
                } else {
                    this.LIZLLL.remove(scene);
                    if (!this.LIZLLL.isEmpty()) {
                        return;
                    }
                }
                if (z2) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    if (c907540ZcD.LIZIZ()) {
                        InterfaceC20989816yD interfaceC20989816yD = c907540ZcD.LIZ;
                        if (interfaceC20989816yD != null) {
                            interfaceC907550ZcELJIJ = interfaceC20989816yD.LJIJ();
                        } else {
                            interfaceC907550ZcELJIJ = null;
                        }
                        if (interfaceC907550ZcELJIJ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("singleinput livecore:");
                            sb.append(c907540ZcD.LIZ);
                            C1484260ocP.LIZLLL("zsben", StringBuilderCache.release(sb), false);
                            InterfaceC20989816yD interfaceC20989816yD2 = c907540ZcD.LIZ;
                            if (interfaceC20989816yD2 != null && (interfaceC907550ZcELJIJ2 = interfaceC20989816yD2.LJIJ()) != null) {
                                interfaceC907550ZcELJIJ2.setSingleInputMode(z);
                                return;
                            }
                            return;
                        }
                        C1484260ocP.LIZIZ("zsben", "livecore?.renderFilter is null", false);
                    }
                }
            }

            @Override // X.C0QGH
            public final void LIZJ(String[] nodes, String[] tags, final InterfaceC907490Zc8 callback, boolean z) {
                C906330ZaG currentClient;
                Intrinsics.checkNotNullParameter(nodes, "nodes");
                Intrinsics.checkNotNullParameter(tags, "tags");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (z) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    c907540ZcD.getClass();
                    if (!c907540ZcD.LIZIZ()) {
                        callback.onResult(-1);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (String str : nodes) {
                        arrayList.add(StringsKt__StringsJVMKt.replace$default(str, "file://", "", false, 4, (Object) null));
                    }
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    C0QHB c0qhbLIZ = C907540ZcD.LIZ();
                    if (c0qhbLIZ != null) {
                        c0qhbLIZ.LJFF(strArr, tags);
                    }
                    callback.onResult(0);
                    return;
                }
                this.LIZIZ.getClass();
                if (C907520ZcB.LIZIZ() && C907520ZcB.LIZ()) {
                    String[] strArrLIZJ = C907520ZcB.LIZJ(nodes);
                    InterfaceC926160a6F interfaceC926160a6F = (InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class);
                    if (interfaceC926160a6F != null && (currentClient = interfaceC926160a6F.getCurrentClient()) != null) {
                        currentClient.LIZ(strArrLIZJ, tags, new InterfaceC906470ZaU() { // from class: X.0Zc9
                            @Override // X.InterfaceC906470ZaU
                            public final void onResult(int i) {
                                callback.onResult(0);
                            }
                        });
                        return;
                    }
                    return;
                }
                callback.onResult(-1);
            }

            @Override // X.C0QGH
            public final void LIZ(int i, int i2, int i3, String arg3, boolean z) {
                InterfaceC926160a6F interfaceC926160a6F;
                C906330ZaG currentClient;
                C0QHB c0qhbLIZ;
                Intrinsics.checkNotNullParameter(arg3, "arg3");
                if (z) {
                    C907540ZcD c907540ZcD = this.LIZ;
                    c907540ZcD.getClass();
                    if (c907540ZcD.LIZIZ() && (c0qhbLIZ = C907540ZcD.LIZ()) != null) {
                        c0qhbLIZ.LJII(i, i2, i3, arg3);
                        return;
                    }
                    return;
                }
                this.LIZIZ.getClass();
                if (!C907520ZcB.LIZIZ() || !C907520ZcB.LIZ() || (interfaceC926160a6F = (InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)) == null || (currentClient = interfaceC926160a6F.getCurrentClient()) == null) {
                    return;
                }
                currentClient.sendMessage(i, i2, i3, arg3);
            }

            @Override // X.C0QGH
            public final void LJII(final boolean z, InterfaceC671950QHe interfaceC671950QHe, final InterfaceC907490Zc8 callback, boolean z2, String scene, boolean z3) {
                C907580ZcH c907580ZcHSl;
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (z) {
                    this.LIZJ.add(scene);
                } else {
                    if (z3) {
                        this.LIZJ.clear();
                    } else {
                        this.LIZJ.remove(scene);
                        if (!this.LIZJ.isEmpty()) {
                            return;
                        }
                    }
                    this.LIZLLL.clear();
                }
                InterfaceC907550ZcE interfaceC907550ZcELJIJ = null;
                if (z2) {
                    final C907540ZcD c907540ZcD = this.LIZ;
                    c907540ZcD.getClass();
                    if (interfaceC671950QHe != null) {
                        c907540ZcD.LIZJ = interfaceC671950QHe;
                    }
                    InterfaceC20989816yD interfaceC20989816yD = c907540ZcD.LIZ;
                    if (interfaceC20989816yD != null) {
                        interfaceC907550ZcELJIJ = interfaceC20989816yD.LJIJ();
                    }
                    if (!z && !c907540ZcD.LIZIZ()) {
                        callback.onResult(-1);
                        return;
                    }
                    if (!c907540ZcD.LIZIZ()) {
                        C0QHB c0qhbLIZ = C907540ZcD.LIZ();
                        if (c0qhbLIZ != null) {
                            c0qhbLIZ.LJIIIIZZ(new InterfaceC671960QHf() { // from class: X.0ZcG
                                @Override // X.InterfaceC671960QHf
                                public final void LIZ(int i, int i2, int i3, String str) {
                                    InterfaceC671950QHe interfaceC671950QHe2;
                                    if (i == 57 && (interfaceC671950QHe2 = c907540ZcD.LIZJ) != null) {
                                        interfaceC671950QHe2.onMessageReceived(i, i2, i3, str);
                                    }
                                }
                            });
                        }
                        C0QHB c0qhbLIZ2 = C907540ZcD.LIZ();
                        if (c0qhbLIZ2 != null) {
                            c0qhbLIZ2.LJJJZ();
                        }
                        c907540ZcD.LIZIZ = true;
                        if (interfaceC907550ZcELJIJ != null) {
                            interfaceC907550ZcELJIJ.setEnable(z);
                        }
                        callback.onResult(0);
                        return;
                    }
                    if (interfaceC907550ZcELJIJ != null) {
                        interfaceC907550ZcELJIJ.setEnable(z);
                    }
                    callback.onResult(0);
                    return;
                }
                final C907520ZcB c907520ZcB = this.LIZIZ;
                c907520ZcB.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setEnable, enable = ");
                sb.append(z);
                sb.append(", listener = ");
                sb.append(interfaceC671950QHe);
                sb.append(", callback = ");
                sb.append(callback);
                C21223317um.LIZ("GiftPlayerRenderFilter", StringBuilderCache.release(sb));
                if (interfaceC671950QHe != null) {
                    c907520ZcB.LIZIZ = interfaceC671950QHe;
                }
                boolean zLIZIZ = C907520ZcB.LIZIZ();
                if (!z && !zLIZIZ) {
                    C21223317um.LIZJ(4, "GiftPlayerRenderFilter", "setEnable fail because isInit == false and enable == false", null);
                    callback.onResult(-1);
                    return;
                }
                if (!zLIZIZ) {
                    C21223317um.LIZ("GiftPlayerRenderFilter", "isInit == false, begin setup");
                    InterfaceC1480300oW1 interfaceC1480300oW1 = (InterfaceC1480300oW1) C658270Pl8.LIZ(InterfaceC1480300oW1.class);
                    if (interfaceC1480300oW1 != null && (c907580ZcHSl = interfaceC1480300oW1.Sl()) != null) {
                        C906400ZaN c906400ZaN = new C906400ZaN();
                        c906400ZaN.LIZLLL = new C0P75() { // from class: X.0QHd
                            @Override // X.C0P75
                            public void LIZIZ(int i, long j, long j2, String str) {
                                InterfaceC671950QHe interfaceC671950QHe2;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onMessageReceived, [");
                                sb2.append(i);
                                sb2.append(", ");
                                sb2.append(j);
                                sb2.append(", ");
                                sb2.append(j2);
                                sb2.append(", ");
                                sb2.append(str);
                                sb2.append(']');
                                C21223317um.LIZ("GiftPlayerRenderFilter", StringBuilderCache.release(sb2));
                                if (i == 57 && (interfaceC671950QHe2 = c907520ZcB.LIZIZ) != null) {
                                    interfaceC671950QHe2.onMessageReceived(i, j, j2, str);
                                }
                            }
                        };
                        c906400ZaN.LJFF = c907580ZcHSl;
                        c906400ZaN.LJ = new C0QHZ() { // from class: X.0Zc7
                            @Override // X.C0QHZ
                            public final void LIZ(C906480ZaV error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("setEnable callback result: (");
                                sb2.append(error.LIZ);
                                sb2.append(", ");
                                sb2.append(error.LIZIZ);
                                sb2.append("), currentClient = ");
                                sb2.append(currentClient);
                                C21223317um.LIZ("GiftPlayerRenderFilter", StringBuilderCache.release(sb2));
                                c907520ZcB.LIZ = true;
                                if (currentClient != null) {
                                    currentClient.LJIIIIZZ(z);
                                }
                                callback.onResult(0);
                            }
                        };
                        C906390ZaM c906390ZaM = new C906390ZaM(c906400ZaN);
                        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
                        if (currentClient != null) {
                            C21223317um.LIZ("GiftPlayerRenderFilter", "setupWithConfig");
                            currentClient.LJIIJ(c906390ZaM);
                            return;
                        } else {
                            C21223317um.LIZJ(4, "GiftPlayerRenderFilter", "setEnable fail, currentClient is null", null);
                            callback.onResult(-1);
                            return;
                        }
                    }
                    C21223317um.LIZJ(4, "GiftPlayerRenderFilter", "setEnable fail because resourceFinder is null", null);
                    callback.onResult(-1);
                    return;
                }
                C21223317um.LIZ("GiftPlayerRenderFilter", "isInit == true, proceed");
                C906330ZaG currentClient2 = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
                if (currentClient2 == null) {
                    C21223317um.LIZJ(4, "GiftPlayerRenderFilter", "setEnable fail, currentClient is null", null);
                } else {
                    currentClient2.LJIIIIZZ(z);
                }
                callback.onResult(0);
            }
        }, AFLambdaS390S0000000_32.get$arr$(162));
    }
}
