package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResultFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17V5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17V5 {
    public static final /* synthetic */ C17V5 LIZ = new C17V5();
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

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("succeed", 1, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("expired", 2, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image", 6, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(38));
        LIZLLL = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("text", 7, c260390A2g, null);
        LJ = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("diamond_count", 3, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cash_count", 11, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("box_type", 5, C260330A2a.LIZJ, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gift_id", 10, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("gift_name", 12, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("gift_guide", 15, new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.GiftGuide"), new AObjectS46S0000000_43(39));
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk, c21247917yk8, c21247917yk9, c21247917yk10, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILuckyBoxRushResultFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        LJIIJJI = new C21247817yj(ILuckyBoxRushResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
