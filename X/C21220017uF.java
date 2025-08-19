package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftTipSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17uF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21220017uF {
    public static final /* synthetic */ C21220017uF LIZ = new C21220017uF();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("display_text", 0, new C21247617yh("webcast.data.Text"), new AObjectS46S0000000_43(144));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("back_ground_color", 1, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("prefix_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(145));
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftTipSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftTip");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(GiftTipSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
