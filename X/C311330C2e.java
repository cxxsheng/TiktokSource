package X;

import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0C2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311330C2e {
    @JvmStatic
    public static SelfDisciplineContext LIZLLL() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC300090Bim.class);
        if (c1627510sLSLJFF instanceof SelfDisciplineContext) {
            return (SelfDisciplineContext) c1627510sLSLJFF;
        }
        return null;
    }

    public static boolean LIZ() {
        if (LJI() && ((Boolean) C0Q6W.V.getValue(null, C0Q6W.LIZ[279])).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static C0C1Y LJFF() {
        InterfaceC1702506eq interfaceC1702506eq;
        SelfDisciplineContext selfDisciplineContextLIZLLL = LIZLLL();
        if (selfDisciplineContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) selfDisciplineContextLIZLLL.b.LIZ(selfDisciplineContextLIZLLL, SelfDisciplineContext.j[0])) != null) {
            return (C0C1Y) interfaceC1702506eq.getValue();
        }
        return null;
    }

    @JvmStatic
    public static int LIZIZ() {
        IRoom value;
        String anchorAbValue;
        int iIntValue = ((Number) C0Q6W.A0.getValue(null, C0Q6W.LIZ[310])).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue != 2) {
                return 2;
            }
            return 1;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (anchorAbValue = value.getAnchorAbValue("self_discipline_v2")) == null) {
            return 2;
        }
        return Integer.parseInt(anchorAbValue);
    }

    @JvmStatic
    public static int LIZJ() {
        IRoom value;
        String anchorAbValue;
        int iIntValue = ((Number) C0Q6W.B0.getValue(null, C0Q6W.LIZ[311])).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue != 2) {
                return 2;
            }
            return 1;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (anchorAbValue = value.getAnchorAbValue("self_discipline_v3")) == null) {
            return 2;
        }
        return Integer.parseInt(anchorAbValue);
    }

    public static boolean LJII() {
        SelfDisciplineContext selfDisciplineContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        if (!LJI() || (selfDisciplineContextLIZLLL = LIZLLL()) == null || (interfaceC1162204ZtCl1 = selfDisciplineContextLIZLLL.cl1()) == null || !interfaceC1162204ZtCl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static String LJ() {
        String anchorAbValue;
        IRoom value;
        ReadOnlyProperty readOnlyProperty = C0Q6W.C0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        int iIntValue = ((Number) readOnlyProperty.getValue(null, kPropertyArr[312])).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aef6);
                    Intrinsics.checkNotNull(strLJJIII);
                    return strLJJIII;
                }
                return (String) C0Q6W.D0.getValue(null, kPropertyArr[313]);
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11aef6);
            Intrinsics.checkNotNull(strLJJIII2);
            return strLJJIII2;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (anchorAbValue = value.getAnchorAbValue("self_discipline_name")) == null) {
            anchorAbValue = "2";
        }
        if (Integer.parseInt(anchorAbValue) == 1) {
            return (String) C0Q6W.D0.getValue(null, kPropertyArr[313]);
        }
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11aef6);
        Intrinsics.checkNotNull(strLJJIII3);
        return strLJJIII3;
    }

    public static boolean LJI() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl13;
        SelfDisciplineContext selfDisciplineContextLIZLLL = LIZLLL();
        if (selfDisciplineContextLIZLLL != null && (interfaceC1162204ZtBl13 = selfDisciplineContextLIZLLL.bl1()) != null && interfaceC1162204ZtBl13.getValue().intValue() == 1) {
            return true;
        }
        SelfDisciplineContext selfDisciplineContextLIZLLL2 = LIZLLL();
        if (selfDisciplineContextLIZLLL2 != null && (interfaceC1162204ZtBl12 = selfDisciplineContextLIZLLL2.bl1()) != null && interfaceC1162204ZtBl12.getValue().intValue() == 3) {
            return true;
        }
        SelfDisciplineContext selfDisciplineContextLIZLLL3 = LIZLLL();
        if (selfDisciplineContextLIZLLL3 != null && (interfaceC1162204ZtBl1 = selfDisciplineContextLIZLLL3.bl1()) != null && interfaceC1162204ZtBl1.getValue().intValue() == 4) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ(String str) {
        SelfDisciplineContext.l = str;
    }

    @JvmStatic
    public static void LJIIIZ(ILinkmicSetting iLinkmicSetting) {
        ISelfDisciplineInfo selfDisciplineInfo;
        boolean z = C0BST.LIZ;
        if (iLinkmicSetting.getKey() == 76) {
            PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE;
            Integer numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            ISettingContent content = iLinkmicSetting.getContent();
            if (content != null && (selfDisciplineInfo = content.getSelfDisciplineInfo()) != null) {
                PluginProperty<ISelfDisciplineInfo> pluginProperty2 = LiveInfraPluginProperties.SELF_DISCIPLINE_INFO;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, selfDisciplineInfo);
            }
        }
    }
}
