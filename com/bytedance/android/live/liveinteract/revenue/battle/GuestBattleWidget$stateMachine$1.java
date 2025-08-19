package com.bytedance.android.live.liveinteract.revenue.battle;

import X.AbstractC308940Bx3;
import X.AbstractC308950Bx4;
import X.AbstractC309220BxV;
import X.AbstractC909630Zfa;
import X.C0C3E;
import X.C0C7H;
import X.C0CKT;
import X.C292570BSa;
import X.C306580BtF;
import X.C306710BtS;
import X.C308930Bx2;
import X.C308990Bx8;
import X.C309010BxA;
import X.C309020BxB;
import X.C309030BxC;
import X.C309040BxD;
import X.C309050BxE;
import X.C309060BxF;
import X.C309070BxG;
import X.C309080BxH;
import X.C309090BxI;
import X.C309360Bxj;
import X.C309390Bxm;
import X.C309400Bxn;
import X.C310440BzT;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IGuestBattleFinishContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public /* synthetic */ class GuestBattleWidget$stateMachine$1 extends FunctionReferenceImpl implements Function1<AbstractC909630Zfa<? extends AbstractC308950Bx4, ? extends AbstractC309220BxV, ? extends AbstractC308940Bx3>, Unit> {
    public GuestBattleWidget$stateMachine$1(Object obj) {
        super(1, obj, GuestBattleWidget.class, "listenState", "listenState(Lcom/bytedance/android/live/core/utils/StateMachine$Transition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC909630Zfa<? extends AbstractC308950Bx4, ? extends AbstractC309220BxV, ? extends AbstractC308940Bx3> abstractC909630Zfa) throws JSONException {
        invoke2(abstractC909630Zfa);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC909630Zfa<? extends AbstractC308950Bx4, ? extends AbstractC309220BxV, ? extends AbstractC308940Bx3> p0) throws JSONException {
        C909610ZfY c909610ZfY;
        AbstractC308940Bx3 abstractC308940Bx3;
        C310440BzT value;
        int size;
        int size2;
        int finishReason;
        String finishUserIdStr;
        String str;
        long jCurrentTimeMillis;
        int size3;
        int size4;
        long j;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        BehaviorSubject<Boolean> behaviorSubjectNg;
        C310440BzT value2;
        InterfaceC1162704Zy<IGuestBattleInfo> interfaceC1162704ZyZk1;
        Intrinsics.checkNotNullParameter(p0, "p0");
        GuestBattleWidget guestBattleWidget = (GuestBattleWidget) this.receiver;
        guestBattleWidget.getClass();
        if ((p0 instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) p0) != null && (abstractC308940Bx3 = (AbstractC308940Bx3) c909610ZfY.LIZLLL) != null) {
            C909610ZfY c909610ZfY2 = (C909610ZfY) p0;
            AbstractC308950Bx4 abstractC308950Bx4 = (AbstractC308950Bx4) c909610ZfY2.LIZJ;
            AbstractC308950Bx4 abstractC308950Bx42 = (AbstractC308950Bx4) c909610ZfY2.LIZ;
            IGuestBattleInfo guestBattleInfo = abstractC308950Bx4.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transition fromState=");
            sb.append(abstractC308950Bx42);
            sb.append(" toState=");
            sb.append(abstractC308950Bx4);
            sb.append(" action=");
            sb.append(c909610ZfY.LIZIZ);
            sb.append(" effect=");
            sb.append(abstractC308940Bx3);
            ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            C306580BtF c306580BtF = guestBattleWidget.o;
            if (c306580BtF != null && (interfaceC1162704ZyZk1 = c306580BtF.Zk1()) != null) {
                interfaceC1162704ZyZk1.setValue(guestBattleInfo);
            }
            if (abstractC308950Bx4.LIZ()) {
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(guestBattleWidget).LJIJ();
                if (interfaceC1702406epLJIJ != null && (value2 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value2.Zk1(5);
                }
            } else if (abstractC308950Bx4.LIZIZ()) {
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2 = C309360Bxj.LJI(guestBattleWidget).LJIJ();
                if (interfaceC1702406epLJIJ2 != null && (value = interfaceC1702406epLJIJ2.getValue()) != null) {
                    value.cl1(5);
                }
                LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
                ALogger.d("GuestBattleFullLinkMonitor", "reset");
                C308930Bx2.LIZIZ = false;
                C308930Bx2.LIZLLL.LIZ();
            }
            if (!guestBattleWidget.isAnchor()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C306710BtS.LIZJ(linkedHashMap, false);
                if (abstractC308950Bx42.LIZIZ() && abstractC308950Bx4.LIZ()) {
                    TalkRoomLogUtils.LJJJI(null, 5, linkedHashMap, false, 19);
                    C306710BtS.LIZIZ = true;
                    Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
                    if ((boolIsAnchor == null || !boolIsAnchor.booleanValue()) && C0C7H.LJIIJ().LJIIL()) {
                        C306710BtS.LJII();
                    }
                } else if (abstractC308950Bx42.LIZ() && abstractC308950Bx4.LIZIZ()) {
                    TalkRoomLogUtils.LJJJ(null, 5, linkedHashMap, 0L, 19);
                    C306710BtS.LIZIZ = false;
                    C306710BtS.LJI();
                }
            } else {
                if (abstractC308950Bx42.LIZIZ() && abstractC308950Bx4.LIZ()) {
                    TalkRoomLogUtils.LJJIJLIJ(5, null, 11);
                } else if (abstractC308950Bx42.LIZ() && abstractC308950Bx4.LIZIZ()) {
                    List<IGuestBattleInfo.IBattleResult> results = guestBattleInfo.getResults();
                    if (results != null) {
                        size = results.size();
                    } else {
                        size = 1;
                    }
                    Integer numValueOf = Integer.valueOf(size - 1);
                    List<IGuestBattleInfo.IBattleResult> results2 = guestBattleInfo.getResults();
                    if (results2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : results2) {
                            IGuestBattleInfo.IBattleResult iBattleResult = (IGuestBattleInfo.IBattleResult) obj;
                            if (TextUtils.isEmpty(iBattleResult.getScore()) && !Intrinsics.areEqual(iBattleResult.getScore(), "0")) {
                                arrayList.add(obj);
                            }
                        }
                        size2 = arrayList.size();
                    } else {
                        size2 = 0;
                    }
                    Integer numValueOf2 = Integer.valueOf(size2);
                    IGuestBattleFinishContent iGuestBattleFinishContent = guestBattleWidget.p;
                    if (iGuestBattleFinishContent != null) {
                        finishReason = iGuestBattleFinishContent.getFinishReason();
                    } else {
                        finishReason = 0;
                    }
                    Integer numValueOf3 = Integer.valueOf(finishReason);
                    IGuestBattleFinishContent iGuestBattleFinishContent2 = guestBattleWidget.p;
                    if (iGuestBattleFinishContent2 == null || (finishUserIdStr = iGuestBattleFinishContent2.getFinishUserIdStr()) == null) {
                        finishUserIdStr = "";
                    }
                    if (guestBattleWidget.isAnchor()) {
                        str = "anchor";
                    } else {
                        str = "admin";
                    }
                    TalkRoomLogUtils.LJJIL(5, numValueOf, numValueOf2, numValueOf3, finishUserIdStr, str, null, 259);
                    LiveTracingMonitor.EventModule eventModule2 = C308930Bx2.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    C308930Bx2.LIZJ(guestBattleInfo, jSONObject);
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, guestBattleInfo.getFinishReason());
                    jSONObject.put("finish_toast", guestBattleInfo.getFinishToast());
                    C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.FinishGuestBattleSuccess, jSONObject, C308930Bx2.LIZ, 0, null, false, null, 120);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("finishGuestBattle, reason: ");
                    sb2.append(guestBattleInfo.getFinishReason());
                    sb2.append(", toast: ");
                    sb2.append(guestBattleInfo.getFinishToast());
                    ALogger.d("GuestBattleFullLinkMonitor", StringBuilderCache.release(sb2));
                }
                if (((abstractC308950Bx42 instanceof C309390Bxm) && (abstractC308950Bx4.LIZIZ() || (abstractC308950Bx4 instanceof C309070BxG))) || ((abstractC308950Bx4 instanceof C309400Bxn) && abstractC308950Bx4.LIZIZ())) {
                    if (guestBattleWidget.l > 0) {
                        jCurrentTimeMillis = (System.currentTimeMillis() - guestBattleWidget.l) / 1000;
                    } else {
                        jCurrentTimeMillis = 0;
                    }
                    LiveTracingMonitor.EventModule eventModule3 = C308930Bx2.LIZ;
                    Intrinsics.checkNotNullParameter(guestBattleInfo, "guestBattleInfo");
                    if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= 86400) {
                        List<IGuestBattleInfo.IBattleResult> rawResults = guestBattleInfo.getRawResults();
                        if (rawResults != null) {
                            size3 = rawResults.size();
                        } else {
                            size3 = 0;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        C308930Bx2.LIZJ(guestBattleInfo, jSONObject2);
                        jSONObject2.put("duration", jCurrentTimeMillis);
                        List<IGuestBattleInfo.IBattleResult> rawResults2 = guestBattleInfo.getRawResults();
                        if (rawResults2 != null) {
                            size4 = rawResults2.size();
                        } else {
                            size4 = 0;
                        }
                        jSONObject2.put("battler_cnt", size4);
                        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.FinishGuestBattleSessionSuccess, jSONObject2, C308930Bx2.LIZ, 0, null, false, null, 120);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("finishGuestBattleSession, duration: ");
                        sb3.append(jCurrentTimeMillis);
                        sb3.append(", battleCnt: ");
                        sb3.append(size3);
                        ALogger.d("GuestBattleFullLinkMonitor", StringBuilderCache.release(sb3));
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("finishGuestBattleSession return, cause: duration = ");
                        sb4.append(jCurrentTimeMillis);
                        ALogger.i("GuestBattleFullLinkMonitor", StringBuilderCache.release(sb4));
                    }
                }
            }
            if (Intrinsics.areEqual(abstractC308940Bx3, C309040BxD.LIZIZ)) {
                C308930Bx2.LIZ(guestBattleInfo);
                guestBattleWidget.Ah(guestBattleInfo, true, false);
                GuestBattleWidget.Ch();
            } else if (Intrinsics.areEqual(abstractC308940Bx3, C309080BxH.LIZIZ)) {
                guestBattleWidget.Bh(guestBattleInfo);
            } else if (Intrinsics.areEqual(abstractC308940Bx3, C309060BxF.LIZIZ)) {
                C306580BtF c306580BtF2 = guestBattleWidget.o;
                if (c306580BtF2 != null && (interfaceC1162204ZtAl12 = c306580BtF2.al1()) != null) {
                    interfaceC1162204ZtAl12.setValue(2);
                }
                guestBattleWidget.Ig();
                guestBattleWidget.g = Observable.timer(guestBattleInfo.getShowDuration(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(guestBattleWidget, 314), 153));
            } else if (Intrinsics.areEqual(abstractC308940Bx3, C309020BxB.LIZIZ)) {
                C308930Bx2.LIZ(guestBattleInfo);
                guestBattleWidget.wh(abstractC308950Bx42.LIZ);
                guestBattleWidget.Ah(guestBattleInfo, true, false);
                GuestBattleWidget.Ch();
            } else if (Intrinsics.areEqual(abstractC308940Bx3, C309090BxI.LIZIZ)) {
                C306580BtF c306580BtF3 = guestBattleWidget.o;
                if (c306580BtF3 != null && (interfaceC1162204ZtAl1 = c306580BtF3.al1()) != null) {
                    interfaceC1162204ZtAl1.setValue(3);
                }
                guestBattleWidget.Ig();
                guestBattleWidget.wh(guestBattleInfo);
                ALogger.i("GuestBattleChest", "Battle onFinishGuestBattle!");
                guestBattleWidget.dataCenter.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
            } else if (abstractC308940Bx3 instanceof C309010BxA) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j2 = guestBattleWidget.j;
                if (jCurrentTimeMillis2 < j2) {
                    j = (j2 - jCurrentTimeMillis2) / 1000;
                } else {
                    j = -1;
                }
                guestBattleWidget.k = j;
                guestBattleWidget.Ig();
                ALogger.i("[GuestBattle]GuestBattleWidget", "pause guestBattle");
                if (((C309010BxA) abstractC308940Bx3).LIZIZ) {
                    guestBattleWidget.Bh(guestBattleInfo);
                }
            } else if (abstractC308940Bx3 instanceof C309030BxC) {
                guestBattleWidget.Fh(guestBattleInfo);
                ALogger.i("[GuestBattle]GuestBattleWidget", "resume guestBattle");
                if (((C309030BxC) abstractC308940Bx3).LIZIZ) {
                    guestBattleWidget.Bh(guestBattleInfo);
                }
            } else if (Intrinsics.areEqual(abstractC308940Bx3, C309050BxE.LIZIZ)) {
                guestBattleWidget.Ah(guestBattleInfo, false, true);
                GuestBattleWidget.Ch();
            } else if (!Intrinsics.areEqual(abstractC308940Bx3, C308990Bx8.LIZIZ)) {
                throw new NoWhenBranchMatchedException();
            }
            C0C3E c0c3eLIZ = C292570BSa.LIZ();
            if (c0c3eLIZ != null && (behaviorSubjectNg = c0c3eLIZ.Ng()) != null) {
                behaviorSubjectNg.onNext(Boolean.TRUE);
            }
        }
    }
}
