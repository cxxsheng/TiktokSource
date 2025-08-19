package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.IFlexImageModelFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJ6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJ6 {
    public static final /* synthetic */ C0AJ6 LIZ = new C0AJ6();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    public static C21247817yj LIZ() {
        return LJI;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("uri", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("flex_setting", 3, new C1607280rop(c0a2z), null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("text_setting", 4, new C1607280rop(c0a2z), null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("top_border_height", 5, c0a2z, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IFlexImageModelFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FlexImageStruct");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IFlexImageModelFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
