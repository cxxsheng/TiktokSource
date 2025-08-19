package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AKI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKI {
    public static final /* synthetic */ C0AKI LIZ = new C0AKI();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    public static C21247817yj LIZ() {
        return LJIIIZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("button", 2, new C21247617yh("webcast.data.DIYPageEnterButton"), new AObjectS15S0000000_5(141));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_gift_describe_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(142));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cards", 1, new C1607280rop(new C21247617yh("webcast.data.DIYGiftCardInfo")), new AObjectS15S0000000_5(145));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("force_index_cards", 4, new C1607280rop(new C21247617yh("webcast.data.DIYGiftCardInfo")), new AObjectS15S0000000_5(148));
        LJ = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("max_total_card_number", 5, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("max_local_card_number", 6, c260330A2a, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("config_id", 7, C0A2Z.LIZJ, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gift_show_name", 8, C260390A2g.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk8, c21247917yk5, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DIYGiftToolbarInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DIYGiftToolbarInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(DIYGiftToolbarInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
