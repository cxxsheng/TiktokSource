package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IMvpListInfo_IMvpExtraFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2528409ol {
    public static final /* synthetic */ C2528409ol LIZ = new C2528409ol();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("score", 4, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("nickname", 2, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(650));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_id", 1, c0a2z, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMvpListInfo_IMvpExtraFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleArmy.RankUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(IMvpListInfo_IMvpExtraFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
