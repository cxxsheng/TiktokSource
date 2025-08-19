package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfoFlexImpl;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AKX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKX {
    public static final /* synthetic */ C0AKX LIZ = new C0AKX();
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
    public static final C21247917yk LJIIJJI;
    public static final C21247917yk LJIIL;
    public static final C21247917yk LJIILIIL;
    public static final C21247817yj LJIILJJIL;
    public static final Lazy<IGiftMarketingInfo> LJIILL;

    public static C21247817yj LIZ() {
        return LJIILJJIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(143));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("main_title", 2, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS15S0000000_5(146));
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("main_title_after_mission", 11, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sub_title", 3, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("sub_title_schema", 4, c260390A2g, null);
        LJFF = c21247917yk5;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("left_count", 5, c260330A2a, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("gift_marketing_button", 6, new C21247617yh("webcast.data.GiftMarketingBtn"), new AObjectS15S0000000_5(149));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("buff_merge_type", 7, c260330A2a, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("marketing_type", 8, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("main_title_img", 9, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(153));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("jump_icon", 10, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(156));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("sub_marketing_type", 12, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("related_gift_ids", 13, new C1607280rop(C0A2Z.LIZJ), null);
        LJIILIIL = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk8, c21247917yk, c21247917yk5, c21247917yk9, c21247917yk3, c21247917yk13, c21247917yk7, c21247917yk10, c21247917yk11, c21247917yk12, c21247917yk2, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGiftMarketingInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftMarketingInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        LJIILJJIL = new C21247817yj(IGiftMarketingInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        LJIILL = LazyKt__LazyJVMKt.lazy(new AObjectS15S0000000_5(161));
    }
}
