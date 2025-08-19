package com.bytedance.android.live.ktv.common.util;

import X.C0PAU;
import X.C0PQI;
import X.C270760AcZ;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C669030Q5y;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import com.bytedance.android.livesdk.config.LiveKtvConfig;
import com.bytedance.android.livesdk.config.LiveKtvRTChorusBusinessConfig;
import com.bytedance.android.livesdk.config.LiveKtvRTChorusVolumeConfig;
import com.bytedance.android.livesdk.config.RealTimeChorusDownloadOptConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvSettingHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(45));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(56));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(44));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(17));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(19));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(27));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(24));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(80));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(559));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(102));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(100));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(103));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(108));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(104));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(550));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(557));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(49));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(41));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(43));
    public static final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(95));
    public static final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(59));
    public static final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(47));
    public static final Lazy LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(46));
    public static final Lazy LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(76));
    public static final Lazy LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(78));
    public static final Lazy LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(65));
    public static final Lazy LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(63));
    public static final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(67));
    public static final Lazy LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(66));
    public static final Lazy LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(64));
    public static final Lazy LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(88));
    public static final Lazy LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(89));
    public static final Lazy LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(560));
    public static final Lazy LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(33));
    public static final Lazy LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(92));
    public static final Lazy LJJIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(115));
    public static final Lazy LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(25));
    public static final Lazy LJJIJLIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(26));
    public static final Lazy LJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(51));
    public static final Lazy LJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(555));
    public static final Lazy LJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(23));
    public static final Lazy LJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(42));
    public static final Lazy LJJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(61));
    public static final Lazy LJJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(22));
    public static final Lazy LJJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(20));
    public static final Lazy LJJJJIZL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(21));
    public static final Lazy LJJJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(16));
    public static final Lazy LJJJJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(548));
    public static final Lazy LJJJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(30));
    public static final Lazy LJJJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(60));
    public static final Lazy LJJJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(31));
    public static final Lazy LJJJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(84));
    public static final Lazy LJJJJZI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(18));
    public static final Lazy LJJJLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(549));
    public static final Lazy LJJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(563));
    public static final Lazy LJJJLZIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(552));
    public static final Lazy LJJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(73));
    public static final Lazy LJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(71));
    public static final Lazy LJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(72));
    public static final Lazy LJJLIIIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(38));
    public static final Lazy LJJLIIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(36));
    public static final Lazy LJJLIIIJILLIZJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(37));
    public static final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(90));
    public static final Lazy LJJLIIIJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(32));
    public static final Lazy LJJLIIIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(28));
    public static final Lazy LJJLIIIJLJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(547));
    public static final Lazy LJJLIIIJLLLLLLLZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(40));
    public static final Lazy LJJLIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(79));
    public static final Lazy LJJLIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(85));
    public static final Lazy LJJLJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(77));
    public static final Lazy LJJLJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(29));
    public static final Lazy LJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(69));
    public static final Lazy LJJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(34));
    public static final Lazy LJJZZI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(52));
    public static final Lazy LJJZZIII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(70));
    public static final Lazy LJL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(551));
    public static final Lazy LJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(75));
    public static final Lazy LJLIIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(564));
    public static final Lazy LJLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(110));
    public static final Lazy LJLIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(83));
    public static final Lazy LJLILLLLZI = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(554));
    public static final Lazy LJLJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(32));
    public static final Lazy LJLJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(109));
    public static final Lazy LJLJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(55));
    public static final Lazy LJLJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(53));
    public static final Lazy LJLJL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(54));
    public static final Lazy LJLJLJ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(553));
    public static final Lazy LJLJLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(112));
    public static final Lazy LJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(113));
    public static final Lazy LJLLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(62));
    public static final Lazy LJLLILLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(111));
    public static final Lazy LJLLJ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(562));
    public static final Lazy LJLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(558));
    public static final Lazy LJLLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(556));
    public static final Lazy LJLLLLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(50));
    public static final Lazy LJLZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(86));
    public static final Lazy LJZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(57));
    public static final Lazy LJZI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(107));
    public static final Lazy LJZL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(87));
    public static final Lazy LL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(93));
    public static final Lazy LLD = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(91));
    public static final Lazy LLF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(97));
    public static final Lazy LLFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(101));
    public static final Lazy LLFFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(82));
    public static final Lazy LLFII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(58));
    public static final Lazy LLFZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(98));
    public static final Lazy LLI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(94));
    public static final Lazy LLIFFJFJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(99));
    public static final Lazy LLII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(105));
    public static final Lazy LLIIII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(68));
    public static final Lazy LLIIIILZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(39));
    public static final Lazy LLIIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(48));
    public static final Lazy LLIIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(74));
    public static final Lazy LLIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(561));
    public static final Lazy LLIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(96));
    public static final Lazy LLIIJLIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(35));
    public static final Lazy LLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(106));
    public static final Lazy LLIILII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(33));
    public static final Lazy LLIILZL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(34));
    public static final Lazy LLIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(81));
    public static final Lazy LLIL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(114));

    public static Boolean LIZIZ() {
        return (Boolean) LJ.getValue();
    }

    public static LiveKtvRTChorusVolumeConfig LIZJ() {
        return (LiveKtvRTChorusVolumeConfig) LJJIJL.getValue();
    }

    public static C0PAU LIZLLL() {
        return (C0PAU) LJJIJLIJ.getValue();
    }

    public static boolean LJ() {
        return ((Boolean) LJJLIIIJLLLLLLLZ.getValue()).booleanValue();
    }

    public static LiveKtvConfig LJFF() {
        return (LiveKtvConfig) LJIIZILJ.getValue();
    }

    public static boolean LJI() {
        return ((Boolean) LJIJ.getValue()).booleanValue();
    }

    public static boolean LJII() {
        return ((Boolean) LLIIIJ.getValue()).booleanValue();
    }

    public static int LJIIIIZZ() {
        return ((Number) LJLJLJ.getValue()).intValue();
    }

    public static int LJIIIZ() {
        return ((Number) LJLJJLL.getValue()).intValue();
    }

    public static boolean LJIIJ() {
        return ((Boolean) LLFII.getValue()).booleanValue();
    }

    public static boolean LJIIJJI() {
        return ((Boolean) LJJJJLI.getValue()).booleanValue();
    }

    public static LiveKtvRTChorusBusinessConfig LJIIL() {
        return (LiveKtvRTChorusBusinessConfig) LJJIFFI.getValue();
    }

    public static Boolean LJIILIIL() {
        return (Boolean) LJJZ.getValue();
    }

    public static long LJIILJJIL() {
        return ((Number) LJJZZIII.getValue()).longValue();
    }

    public static boolean LJIILL() {
        return ((Boolean) LJJL.getValue()).booleanValue();
    }

    public static boolean LJIILLIIL() {
        return ((Boolean) LJJLI.getValue()).booleanValue();
    }

    public static RealTimeChorusDownloadOptConfig LJIIZILJ() {
        return (RealTimeChorusDownloadOptConfig) LJLZ.getValue();
    }

    public static boolean LJIJ() {
        return ((Boolean) LJZL.getValue()).booleanValue();
    }

    public static C0PQI LJIJI() {
        return (C0PQI) LJJLIIIJJI.getValue();
    }

    public static boolean LJIJJ() {
        return ((Boolean) LLFZ.getValue()).booleanValue();
    }

    public static boolean LJIJJLI() {
        return ((Boolean) LJLIIIL.getValue()).booleanValue();
    }

    public static C669030Q5y LJIL() {
        return (C669030Q5y) LJLL.getValue();
    }

    public static String LJJ() {
        return (String) LJJIJIL.getValue();
    }

    public static boolean LIZ() {
        String str;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Map<String, String> anchorABMap;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            str = anchorABMap.get("ktv_profit_dress_bg");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static boolean LJJI() {
        String anchorAbValue;
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            anchorAbValue = currentRoom.getAnchorAbValue("real_time_chorus_gift");
        } else {
            anchorAbValue = null;
        }
        if (Intrinsics.areEqual(anchorAbValue, "2")) {
            if (C309490Bxw.LJI() || C270760AcZ.LJIIIIZZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
