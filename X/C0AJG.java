package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserDressInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJG {
    public static final /* synthetic */ C0AJG LIZ = new C0AJG();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("dress_own_ids", 2, new C1607280rop(c260390A2g), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("dress_wear_ids", 1, new C1607280rop(c260390A2g), null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UserDressInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.UserDressInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(UserDressInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
