package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.configmodel.RevLiveSendGiftPlayNowConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0sid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641880sid {
    public static final /* synthetic */ C1641880sid LIZ = new C1641880sid();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247817yj LJIIJ;

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("send_log", 1, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("send_trace", 2, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("last_consume_duration", 3, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("last_fail_duration", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("support_list", 5, new C1607280rop(c0a2z), null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("remote_list", 6, new C1607280rop(c0a2z), null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ban_list", 7, new C1607280rop(c0a2z), null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("remote_enable", 8, c260360A2d, null);
        LJIIIZ = c21247917yk9;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk7, c21247917yk9, c21247917yk3, c21247917yk8, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RevLiveSendGiftPlayNowConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.RevLiveSendGiftPlayNowConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(RevLiveSendGiftPlayNowConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
