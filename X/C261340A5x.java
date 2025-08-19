package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponseFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261340A5x {
    public static final /* synthetic */ C261340A5x LIZ = new C261340A5x();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("access_key", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_id", 2, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("vendor", 3, C260330A2a.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linkmic_id_str", 6, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rival_linkmic_id", 7, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rival_linkmic_id_str", 8, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rtc_ext_info", 9, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("remote_linker_session_id", 10, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk8, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PermitResponseFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.PermitResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(PermitResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
