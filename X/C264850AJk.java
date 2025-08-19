package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IImageTemplateFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264850AJk {
    public static final /* synthetic */ C264850AJk LIZ = new C264850AJk();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("domain_list", 1, new C1607280rop(c260390A2g), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_params", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("support_custom_params", 3, new C1607280rop(c260390A2g), null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IImageTemplateFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ImageTemplate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IImageTemplateFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
