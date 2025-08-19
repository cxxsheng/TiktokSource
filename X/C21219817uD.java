package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.DefaultDialogIconModelSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21219817uD {
    public static final /* synthetic */ C21219817uD LIZ = new C21219817uD();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("gift_icon", 0, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(146));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("gift_name", 1, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_price_text", 2, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("top_left_label", 3, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(148));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("center_label", 4, new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftTip"), new AObjectS46S0000000_43(150));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("lock_status", 5, c260390A2g, null);
        LJI = c21247917yk6;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DefaultDialogIconModelSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.DefaultDialogIconModel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(DefaultDialogIconModelSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
