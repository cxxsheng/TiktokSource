package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContentExtensionImpl;
import com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJD {
    public static final /* synthetic */ C0AJD LIZ = new C0AJD();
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
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("layout_type", 1, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_ui_layout", 3, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("anchor_layout_range", 4, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("layout_details", 6, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.AnchorLayoutDetail")), new AObjectS15S0000000_5(601));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("update_user_id", 2, C0A2Z.LIZJ, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorUpdateLayoutContentExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorUpdateLayoutContent");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IAnchorUpdateLayoutContent.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IAnchorUpdateLayoutContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
