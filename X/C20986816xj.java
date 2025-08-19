package X;

import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleConfigSetting;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20986816xj {
    public static final C20988116xw LIZLLL(C20987816xt c20987816xt) {
        Intrinsics.checkNotNullParameter(c20987816xt, "<this>");
        int i = c20987816xt.LIZ;
        long j = c20987816xt.LIZIZ;
        int i2 = c20987816xt.LIZJ;
        long j2 = c20987816xt.LIZLLL;
        String str = c20987816xt.LJ;
        if (str == null) {
            str = "0";
        }
        return new C20988116xw(i, j, i2, j2, str, c20987816xt.LJFF);
    }

    public static final C20991016yP LIZ(C20987616xr c20987616xr) {
        Intrinsics.checkNotNullParameter(c20987616xr, "<this>");
        int i = c20987616xr.LIZ;
        long j = c20987616xr.LIZIZ;
        long j2 = c20987616xr.LIZJ;
        int i2 = c20987616xr.LIZLLL;
        String str = c20987616xr.LJ;
        String str2 = c20987616xr.LJFF;
        long j3 = c20987616xr.LJI;
        IRoom iRoom = c20987616xr.LJII;
        Intrinsics.checkNotNull(iRoom, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
        return new C20991016yP(i, j, j2, i2, str, str2, j3, (Room) iRoom, c20987616xr.LJIIIIZZ, c20987616xr.LJIIIZ);
    }

    public static final C20990916yO LIZIZ(C20962016tj c20962016tj) {
        Intrinsics.checkNotNullParameter(c20962016tj, "<this>");
        int i = c20962016tj.LIZ;
        long j = c20962016tj.LIZIZ;
        long j2 = c20962016tj.LIZJ;
        String str = c20962016tj.LIZLLL;
        if (str == null) {
            str = "0";
        }
        String str2 = c20962016tj.LJ;
        if (str2 == null) {
            str2 = "";
        }
        return new C20990916yO(j, j2, i, str, str2, c20962016tj.LJI, c20962016tj.LJII, c20962016tj.LJFF);
    }

    public static final C20990216yH LIZJ(C20986916xk c20986916xk) {
        Intrinsics.checkNotNullParameter(c20986916xk, "<this>");
        int i = c20986916xk.LIZ;
        long j = c20986916xk.LIZIZ;
        long j2 = c20986916xk.LIZJ;
        int i2 = c20986916xk.LIZLLL;
        int i3 = c20986916xk.LJ;
        String str = c20986916xk.LJFF;
        if (str == null) {
            str = "0";
        }
        String str2 = c20986916xk.LJI;
        if (str2 == null) {
            str2 = "";
        }
        Room room = (Room) c20986916xk.LJII;
        if (room == null) {
            room = new Room();
        }
        return new C20990216yH(i, j, j2, i2, i3, str, str2, room, c20986916xk.LJIIIZ, c20986916xk.LJIIJ, c20986916xk.LJIIJJI, c20986916xk.LJIIL, c20986916xk.LJIILIIL, c20986916xk.LJIILJJIL, c20986916xk.LJIILL, c20986916xk.LJIILLIIL, c20986916xk.LJIIZILJ, c20986916xk.LJIJ, c20986916xk.LJIJI, c20986916xk.LJIJJ, c20986916xk.LJIJJLI, c20986916xk.LJIL, c20986916xk.LJJI);
    }

    public static final C20990516yK LJ(C20987116xm c20987116xm) {
        FlexModel flexModelLIZ;
        Intrinsics.checkNotNullParameter(c20987116xm, "<this>");
        int i = c20987116xm.LIZ;
        long j = c20987116xm.LIZJ;
        long j2 = c20987116xm.LIZLLL;
        int i2 = c20987116xm.LJ;
        String str = c20987116xm.LJFF;
        String str2 = "0";
        if (str == null) {
            str = "0";
        }
        String str3 = c20987116xm.LJI;
        Boolean bool = c20987116xm.LJII;
        Integer num = c20987116xm.LJIIIIZZ;
        C20941516qQ c20941516qQ = c20987116xm.LJIIIZ;
        Intrinsics.checkNotNullParameter(c20941516qQ, "<this>");
        int i3 = c20941516qQ.LIZ;
        int i4 = c20941516qQ.LIZIZ;
        int i5 = c20941516qQ.LIZJ;
        IBattleConfigSettingBridge iBattleConfigSettingBridge = c20941516qQ.LIZLLL;
        FlexModel flexModelLIZ2 = null;
        if (iBattleConfigSettingBridge != null) {
            flexModelLIZ = C21045717Hg.LIZ(iBattleConfigSettingBridge);
        } else {
            flexModelLIZ = null;
        }
        BattleConfigSetting battleConfigSetting = (BattleConfigSetting) flexModelLIZ;
        boolean z = c20941516qQ.LJ;
        boolean z2 = c20941516qQ.LJFF;
        boolean z3 = c20941516qQ.LJI;
        String str4 = c20941516qQ.LJII;
        int i6 = c20941516qQ.LJIIIIZZ;
        String str5 = c20941516qQ.LJIIIZ;
        if (str5 != null) {
            str2 = str5;
        }
        ILinkerInviteContentBridge iLinkerInviteContentBridge = c20941516qQ.LJIIJ;
        if (iLinkerInviteContentBridge != null) {
            flexModelLIZ2 = C21045717Hg.LIZ(iLinkerInviteContentBridge);
        }
        return new C20990516yK(i, j, j2, i2, str, str3, bool, num, new C20990416yJ(i3, i4, i5, 0, battleConfigSetting, z, z2, z3, str4, i6, str2, (LinkerInviteContent) flexModelLIZ2));
    }
}
