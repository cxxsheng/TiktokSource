package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.privilege.model.touch.LightInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AA5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AA5 {
    public static final /* synthetic */ C0AA5 LIZ = new C0AA5();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("is_on", 1, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(982));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LightInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LightInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(LightInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
