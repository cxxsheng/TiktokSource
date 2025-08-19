package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetailFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206917s8 {
    public static final /* synthetic */ C21206917s8 LIZ = new C21206917s8();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247817yj LJIIJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("panel_detail", 1, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(304));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("panel_url", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bubble_text", 3, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(305));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bubble_background_img", 4, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(306));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bubble_url", 5, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("award_tips", 6, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(307));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("light_info", 7, new C21247617yh("webcast.data.LightInfo"), new AObjectS15S0000000_5(981));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("dynamic_info", 8, new C21247617yh("webcast.data.DynamicInfo"), new AObjectS46S0000000_43(308));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_EXTRA, 9, new C1607300ror(c260390A2g, c260390A2g), null);
        LJIIIZ = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk9, c21247917yk8, c21247917yk, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftPanelEntranceDetailFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftPanelEntranceDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(GiftPanelEntranceDetailFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
