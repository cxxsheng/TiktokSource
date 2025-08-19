package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleBanUserInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWN {
    public static final /* synthetic */ C0AWN LIZ = new C0AWN();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("nick_name", 2, C260390A2g.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(708));
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("auto_remove_time", 4, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rival_living_room_id", 6, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("sex", 5, C260330A2a.LIZJ, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user_id", 1, c0a2z, null);
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleBanUserInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleUserSettingsList.UserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(IBattleBanUserInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
