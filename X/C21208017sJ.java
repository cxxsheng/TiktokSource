package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.privilege.model.touch.TouchButtonFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17sJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21208017sJ {
    public static final /* synthetic */ C21208017sJ LIZ = new C21208017sJ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    static {
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(293));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_img", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(295));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("jump_url", 3, C260390A2g.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("button_type", 4, C0A2Z.LIZJ, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TouchButtonFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TouchButton");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(TouchButtonFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
