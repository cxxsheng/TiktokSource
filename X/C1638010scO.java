package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0scO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638010scO {
    public static final /* synthetic */ C1638010scO LIZ = new C1638010scO();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("duration", 1, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("static_img", 2, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(19));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dynamic_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(20));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SeriesTrayInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SeriesTrayInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(SeriesTrayInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
