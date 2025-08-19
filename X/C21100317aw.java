package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livedress.impl.jsb.GetDressInfoParamModelSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21100317aw {
    public static final /* synthetic */ C21100317aw LIZ = new C21100317aw();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("dressId", 0, c260390A2g, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("dressType", 1, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("definition", 2, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("definitionName", 3, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("autoFetch", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetDressInfoParamModelSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livedress.impl.jsb.GetDressInfoParamModel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(GetDressInfoParamModelSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
