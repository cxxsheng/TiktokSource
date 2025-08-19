package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.settings.panel.LinkAutoMatchParamSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17TY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17TY {
    public static final /* synthetic */ C17TY LIZ = new C17TY();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("auto_wait_sec", 1, C0A2Z.LIZJ, null);
        LIZJ = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("auto_acc_limite", 2, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("auto_default_limite", 3, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("auto_invite_limite", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("auto_pk_auto_index", 5, c260330A2a, null);
        LJI = c21247917yk6;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkAutoMatchParamSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.settings.panel.LinkAutoMatchParam");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(LinkAutoMatchParamSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
