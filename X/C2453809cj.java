package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2453809cj {
    public static final /* synthetic */ C2453809cj LIZ = new C2453809cj();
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
        C21247917yk c21247917yk = new C21247917yk("guest_type", 1, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("source_ui_layout_max_members", 3, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max_members_except_enlarge", 4, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("enlarged_user_ids", 2, new C1607280rop(c0a2z), null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("enlarged_open_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EnlargeGuestInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EnlargeGuestInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(EnlargeGuestInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
