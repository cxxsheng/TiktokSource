package Y;

import X.AbstractC20930516oe;
import X.C0Q6H;
import X.C1442730nXQ;
import X.C20867316eS;
import X.C20892816iZ;
import X.C20912516lk;
import X.C20915516mE;
import X.C20917316mW;
import X.C20917616mZ;
import X.C20917716ma;
import X.C20917816mb;
import X.C20926516o0;
import X.C20958016t5;
import X.C21000716zy;
import X.C21223317um;
import X.InterfaceC20901816k1;
import X.InterfaceC20910516lQ;
import X.InterfaceC20916916mS;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeChange;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishExtra;
import com.bytedance.android.livesdk.link.model.ISurvivalInfo;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS4S0200200_43 implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS4S0200200_43 aObjectS4S0200200_43, Object obj) throws JSONException {
        C20926516o0 c20926516o0K2;
        PkStateMachineController pkStateMachineController = (PkStateMachineController) aObjectS4S0200200_43.l0;
        long j = aObjectS4S0200200_43.j2;
        PkBaseStateMachine.Source source = (PkBaseStateMachine.Source) aObjectS4S0200200_43.l1;
        long j2 = aObjectS4S0200200_43.j3;
        Throwable th = (Throwable) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = pkStateMachineController.LIZ;
        if (interfaceC20901816k1 != null && (c20926516o0K2 = interfaceC20901816k1.K2()) != null) {
            c20926516o0K2.LJ(j, source, th, C20867316eS.LIZ(j2), pkStateMachineController.LIZJ.invoke().intValue());
        }
        InterfaceC20916916mS interfaceC20916916mS = pkStateMachineController.LJIIIZ;
        if (interfaceC20916916mS != null) {
            interfaceC20916916mS.qF(source, null, th);
        }
        C1442730nXQ.LIZLLL(th);
        PkStateMachineController.LIZLLL(pkStateMachineController, source, null, 0L, 62);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Throwable] */
    public static final Object invoke$0(AObjectS4S0200200_43 aObjectS4S0200200_43, Object obj) throws JSONException {
        C20912516lk c20912516lk;
        C20915516mE c20915516mEC1;
        PkBaseStateMachine.Source sourceLIZIZ;
        int endReason;
        IBattleBarConfig barConfig;
        Map map;
        Map map2;
        C20926516o0 c20926516o0K2;
        PkStateMachineController pkStateMachineController = (PkStateMachineController) aObjectS4S0200200_43.l0;
        long j = aObjectS4S0200200_43.j2;
        PkBaseStateMachine.Source source = (PkBaseStateMachine.Source) aObjectS4S0200200_43.l1;
        long j2 = aObjectS4S0200200_43.j3;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = pkStateMachineController.LIZ;
        ?? r13 = 0;
        if (interfaceC20901816k1 != null && (c20926516o0K2 = interfaceC20901816k1.K2()) != null) {
            c20926516o0K2.LJ(j, source, null, C20867316eS.LIZ(j2), pkStateMachineController.LIZJ.invoke().intValue());
        }
        PkBaseStateMachine.Source source2 = PkBaseStateMachine.Source.RoomClose;
        if (source == source2) {
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJLJI.getValue(c21000716zy, C21000716zy.LIZIZ[79])).booleanValue()) {
                return Unit.INSTANCE;
            }
        }
        InterfaceC20916916mS interfaceC20916916mS = pkStateMachineController.LJIIIZ;
        if (interfaceC20916916mS != null) {
            interfaceC20916916mS.qF(source, (IBattleFinishResponse) extraResponse.LIZJ, null);
        }
        PkBaseStateMachine.Source source3 = PkBaseStateMachine.Source.PunishTimeUp;
        if (source != source3) {
            if (pkStateMachineController.LJI(pkStateMachineController.LIZLLL, null)) {
                IBattleFinishResponse iBattleFinishResponse = (IBattleFinishResponse) extraResponse.LIZJ;
                if (iBattleFinishResponse != null) {
                    IBattleFinishResultInfo finishInfo = iBattleFinishResponse.getFinishInfo();
                    if (finishInfo != null) {
                        IBattleMessageSetting battleSetting = finishInfo.getBattleSetting();
                        List<IBattleDataScore> battleScorePairList = finishInfo.getBattleScorePairList();
                        IBattleMessageSetting battleSetting2 = finishInfo.getBattleSetting();
                        if (battleSetting2 != null) {
                            barConfig = battleSetting2.getBarConfig();
                        } else {
                            barConfig = null;
                        }
                        C20917316mW c20917316mW = new C20917316mW(finishInfo.getSkinType(), finishInfo.getSkinConfig());
                        Map<String, IBattleStarActivityGradeChange> gradeChanges = finishInfo.getGradeChanges();
                        IBreakthroughInfo breakthroughInfo = finishInfo.getBreakthroughInfo();
                        Map<String, IBattleUserInfo> battleUserInfoMap = finishInfo.getBattleUserInfoMap();
                        ISurvivalInfo survivalInfo = finishInfo.getSurvivalInfo();
                        Map<String, String> mapLIZ = C0Q6H.LIZ(finishInfo.getEventTrackingInfo());
                        ILinkMicBattleFinishExtra finishExtra = finishInfo.getFinishExtra();
                        List list = CollectionsKt___CollectionsKt.toList(battleScorePairList);
                        if (gradeChanges != null) {
                            map = MapsKt__MapsKt.toMap(gradeChanges);
                        } else {
                            map = null;
                        }
                        if (battleUserInfoMap != null) {
                            map2 = MapsKt__MapsKt.toMap(battleUserInfoMap);
                        } else {
                            map2 = null;
                        }
                        c20912516lk = new C20912516lk(battleSetting, map2, list, null, 0L, barConfig, c20917316mW, map, breakthroughInfo, survivalInfo, null, null, mapLIZ, finishExtra, null, 19480);
                    } else {
                        r13 = 0;
                        c20912516lk = new C20912516lk(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32767);
                    }
                    InterfaceC20901816k1 interfaceC20901816k12 = pkStateMachineController.LIZ;
                    if (interfaceC20901816k12 != null) {
                        c20915516mEC1 = interfaceC20901816k12.c1();
                    } else {
                        c20915516mEC1 = r13;
                    }
                    if (c20915516mEC1 != null) {
                        IBattleFinishResultInfo finishInfo2 = iBattleFinishResponse.getFinishInfo();
                        if (finishInfo2 != null) {
                            endReason = finishInfo2.getEndReason();
                        } else {
                            endReason = 0;
                        }
                        sourceLIZIZ = C20915516mE.LIZIZ(endReason);
                    } else {
                        sourceLIZIZ = r13;
                    }
                    if (sourceLIZIZ != PkBaseStateMachine.Source.MultipleInvite && sourceLIZIZ != PkBaseStateMachine.Source.CutShort && sourceLIZIZ != source2 && sourceLIZIZ != PkBaseStateMachine.Source.NormalToMultiple) {
                        PkBaseStateMachine.Source source4 = PkBaseStateMachine.Source.RtcLinkerLeave;
                        if (sourceLIZIZ == source4) {
                            pkStateMachineController.LJIILL.LIZ(new C20917816mb(c20912516lk, source4));
                        } else {
                            AbstractC20930516oe abstractC20930516oe = pkStateMachineController.LJIILL.LIZIZ.LIZIZ.get();
                            Intrinsics.checkNotNullExpressionValue(abstractC20930516oe, "get(...)");
                            if (abstractC20930516oe instanceof C20958016t5) {
                                pkStateMachineController.LJIILL.LIZ(new C20917616mZ(c20912516lk, PkBaseStateMachine.Source.BattleFinishResponse));
                                InterfaceC20910516lQ interfaceC20910516lQ = c20912516lk.LIZ;
                                if (interfaceC20910516lQ != null && C20892816iZ.LIZLLL(interfaceC20910516lQ) && pkStateMachineController.LIZLLL) {
                                    C21223317um.LIZJ(4, "ttlive_PkStateMachine", "anchor call finishPk when handleBattleFinishResp", r13);
                                    if (C21000716zy.LIZ.LJII()) {
                                        pkStateMachineController.LJIIIIZZ();
                                    } else {
                                        pkStateMachineController.LIZIZ(source3);
                                    }
                                }
                            }
                        }
                    } else {
                        pkStateMachineController.LJIILL.LIZ(new C20917716ma(c20912516lk, source2));
                    }
                }
            } else {
                PkStateMachineController.LIZLLL(pkStateMachineController, source, null, 0L, 62);
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS4S0200200_43(PkStateMachineController pkStateMachineController, long j, PkBaseStateMachine.Source source, long j2, int i) {
        this.$t = i;
        this.l0 = pkStateMachineController;
        this.j2 = j;
        this.l1 = source;
        this.j3 = j2;
    }
}
