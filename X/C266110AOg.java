package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.PageInfoFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266110AOg {
    public static final /* synthetic */ C266110AOg LIZ = new C266110AOg();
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

    public static C21247817yj LIZ() {
        return LJIIJ;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_text", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("scheme_url", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("title_img", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(157));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("background_img", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(162));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("icon_img", 7, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(167));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, new C1607300ror(c260390A2g, c260390A2g), null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("bar", 8, new C21247617yh("webcast.api.gift.PageInfoBar"), new AObjectS15S0000000_5(171));
        LJIIIZ = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk7, c21247917yk4, c21247917yk8, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PageInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.PageInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(PageInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
