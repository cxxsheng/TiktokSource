package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IPanelAreaFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AVY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AVY {
    public static final /* synthetic */ C0AVY LIZ = new C0AVY();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("ui_type", 1, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("title_area", 2, new C21247617yh("webcast.api.battle.TitleArea"), new AObjectS15S0000000_5(738));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rivals_area", 4, new C21247617yh("webcast.api.battle.RivalsArea"), new AObjectS15S0000000_5(756));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("content_area", 3, new C21247617yh("webcast.api.battle.ContentArea"), new AObjectS15S0000000_5(774));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_list_area", 5, new C21247617yh("webcast.api.battle.UserListArea"), new AObjectS15S0000000_5(792));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pk_record_list_area", 6, new C21247617yh("webcast.api.battle.PKRecordListArea"), new AObjectS15S0000000_5(810));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IPanelAreaFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.Area");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(IPanelAreaFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
