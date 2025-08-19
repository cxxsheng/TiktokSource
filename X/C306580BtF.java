package X;

import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.utility.Lists;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0BtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306580BtF extends C1627510sLS implements InterfaceC309000Bx9 {
    public static final C306570BtE k;
    public static final /* synthetic */ KProperty<Object>[] l;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;

    public final InterfaceC1162704Zy<IGuestBattleInfo> Zk1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, l[3]);
    }

    public final InterfaceC1162204Zt<Integer> al1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, l[1]);
    }

    @Override // X.InterfaceC309000Bx9
    public final boolean k3() {
        k.getClass();
        return C306570BtE.LJ();
    }

    @Override // X.InterfaceC309000Bx9
    public final IGuestBattleInfo k90() {
        return Zk1().getValue();
    }

    @Override // X.InterfaceC309000Bx9
    public final int IO0() {
        IGuestBattleInfo iGuestBattleInfoK90;
        if (!k3() || (iGuestBattleInfoK90 = k90()) == null) {
            return 0;
        }
        return iGuestBattleInfoK90.getScoreType();
    }

    @Override // X.InterfaceC309000Bx9
    public final boolean uL0() {
        Object[] objArr;
        ReadOnlyProperty readOnlyProperty = C0Q6W.h0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[291])).booleanValue() || (objArr = (Object[]) C0Q6W.d0.getValue(null, kPropertyArr[287])) == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((Integer[]) objArr, Integer.valueOf(C309430Bxq.LJ()));
    }

    @Override // X.InterfaceC309000Bx9
    public final boolean vH() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2461009dt c2461009dt;
        k.getClass();
        int i = C306590BtG.LIZ;
        C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtFLIZIZ.f.LIZ(c306580BtFLIZIZ, l[4])) != null && (c2461009dt = (C2461009dt) interfaceC1162304Zu.getValue()) != null) {
            int i2 = c2461009dt.c;
            if (i2 == 20 || i2 == 30 || i2 == 40) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C306580BtF.class, "widget", "getWidget()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C306580BtF.class, "battleState", "getBattleState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C306580BtF.class, "battleStartTime", "getBattleStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C306580BtF.class, "battleInfo", "getBattleInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C306580BtF.class, "chestGameStatus", "getChestGameStatus()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C306580BtF.class, "serverConfig", "getServerConfig()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C306580BtF.class, "configLoserNum", "getConfigLoserNum()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C306580BtF.class, "onlineLoserNum", "getOnlineLoserNum()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C306580BtF.class, "dressId", "getDressId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        k = new C306570BtE();
    }

    public C306580BtF() {
        Integer numLIZ;
        PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.GUEST_BATTLE_LOSER_NUM;
        Integer numLIZ2 = pluginProperty.LIZ();
        if (numLIZ2 != null && numLIZ2.intValue() == 0) {
            numLIZ = 1;
        } else {
            numLIZ = pluginProperty.LIZ();
        }
        Intrinsics.checkNotNull(numLIZ);
        this.h = C1606420rnR.LIZ(this, numLIZ, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, 1, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    }

    public static int bl1() {
        Integer numValueOf;
        List<IGuestBattleScoreInfo> scoreInfoList;
        Integer numValueOf2;
        Integer numValueOf3;
        InterfaceC1162304Zu interfaceC1162304Zu;
        IGuestBattleConfig iGuestBattleConfig;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        IGuestBattleConfig iGuestBattleConfig2;
        Integer numLIZ = LiveInfraPluginProperties.GUEST_BATTLE_SCORE_TYPE.LIZ();
        k.getClass();
        C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c306580BtFLIZIZ.g.LIZ(c306580BtFLIZIZ, l[5])) != null && (iGuestBattleConfig2 = (IGuestBattleConfig) interfaceC1162304Zu2.getValue()) != null) {
            numValueOf = Integer.valueOf(iGuestBattleConfig2.getRecommendScoreType());
        } else {
            numValueOf = null;
        }
        C306580BtF c306580BtFLIZIZ2 = C306570BtE.LIZIZ();
        if (c306580BtFLIZIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtFLIZIZ2.g.LIZ(c306580BtFLIZIZ2, l[5])) != null && (iGuestBattleConfig = (IGuestBattleConfig) interfaceC1162304Zu.getValue()) != null) {
            scoreInfoList = iGuestBattleConfig.getScoreInfoList();
        } else {
            scoreInfoList = null;
        }
        if (scoreInfoList != null) {
            Iterator<T> it = scoreInfoList.iterator();
            while (true) {
                if (it.hasNext()) {
                    iGuestBattleScoreInfo = (IGuestBattleScoreInfo) it.next();
                    if (iGuestBattleScoreInfo != null) {
                        numValueOf3 = Integer.valueOf(iGuestBattleScoreInfo.getScoreType());
                    } else {
                        numValueOf3 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf3, numLIZ)) {
                        break;
                    }
                } else {
                    for (IGuestBattleScoreInfo iGuestBattleScoreInfo : scoreInfoList) {
                        if (iGuestBattleScoreInfo != null) {
                            numValueOf2 = Integer.valueOf(iGuestBattleScoreInfo.getScoreType());
                        } else {
                            numValueOf2 = null;
                        }
                        if (Intrinsics.areEqual(numValueOf2, numValueOf)) {
                            break;
                        }
                    }
                }
            }
        } else {
            if (Lists.isEmpty(scoreInfoList) || scoreInfoList == null) {
                return 0;
            }
            iGuestBattleScoreInfo = scoreInfoList.get(0);
        }
        if (iGuestBattleScoreInfo == null) {
            return 0;
        }
        return iGuestBattleScoreInfo.getScoreType();
    }
}
