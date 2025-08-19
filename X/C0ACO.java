package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkStatsMetaFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACO {
    public static final /* synthetic */ C0ACO LIZ = new C0ACO();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    public static C21247817yj LIZ() {
        return LJI;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("multi_pk_mode_info", 1, new C21247617yh("webcast.data.MultiPKModeInfo"), new AObjectS15S0000000_5(683));
        LIZIZ = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("battle_display_entrance", 2, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("forbid_invite_by_general", 3, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("forbid_apply_from_other", 4, c260360A2d, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ui_config", 6, new C21247617yh("webcast.data.LinkmicUIConfig"), new AObjectS15S0000000_5(700));
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkStatsMetaFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkerStats");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ILinkStatsMetaFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
