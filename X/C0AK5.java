package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.resources.ResourceH265ModelFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AK5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AK5 {
    public static final /* synthetic */ C0AK5 LIZ = new C0AK5();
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
        C21247917yk c21247917yk = new C21247917yk("resource_url", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(1058));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("resource_uri", 1, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("md5", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ttmd5", 5, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("size", 4, c260390A2g, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ResourceH265ModelFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Format265Resource");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ResourceH265ModelFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
