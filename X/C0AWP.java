package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleRivalInviteButtonFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWP {
    public static final /* synthetic */ C0AWP LIZ = new C0AWP();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_DESC, 1, C260390A2g.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("forbidden", 2, C260360A2d.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 3, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleRivalInviteButtonFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleRival.InviteButton");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IBattleRivalInviteButtonFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
