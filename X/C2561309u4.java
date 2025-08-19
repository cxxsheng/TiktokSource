package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09u4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2561309u4 {
    public static final /* synthetic */ C2561309u4 LIZ = new C2561309u4();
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
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_low_client_version", 2, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_not_support_app", 4, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_selected", 3, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightReplyGuestInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CrossRoomLinkReplyGuestInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(LinkRoomFightReplyGuestInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
