package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategyFlexImpl;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2504609kv {
    public static final /* synthetic */ C2504609kv LIZ = new C2504609kv();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247817yj LJIIJJI;

    public static C21247817yj LIZ() {
        return LJIIJJI;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("gift_ids", 2, new C1607280rop(c0a2z), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tag_ids", 3, new C1607280rop(c0a2z), null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_time", 4, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("end_time", 5, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, c260390A2g, null);
        LJI = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("strategy_type", 7, c260330A2a, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("update_type", 8, c260330A2a, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("effected_gift_ids", 9, new C1607280rop(c0a2z), null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("event_track", 10, new C1607300ror(c260390A2g, c260390A2g), null);
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk8, c21247917yk6, c21247917yk9, c21247917yk5, c21247917yk7, c21247917yk10, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGiftSortStrategyFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftSortStrategy");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        LJIIJJI = new C21247817yj(IGiftSortStrategyFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
