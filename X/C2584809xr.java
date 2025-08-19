package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizInviteMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2584809xr {
    public static final /* synthetic */ C2584809xr LIZ = new C2584809xr();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247817yj LJIIJJI;

    public static C21247817yj LIZ() {
        return LJIIJJI;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("invite_type", 3, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("biz_type", 2, c260330A2a, null);
        LIZJ = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("invite_uid", 6, c0a2z, null);
        LIZLLL = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("invite_name", 7, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("invite_user", 9, new C21247617yh("webcast.data.ListUser"), new AObjectS15S0000000_5(733));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("tags", 8, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), new AObjectS15S0000000_5(751));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("invite_title", 10, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invite_sub_title", 11, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("wait_sec", 12, c0a2z, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("link_mic_biz_extra", 15, new C21247617yh("webcast.data.LinkMicBizExtra"), new AObjectS15S0000000_5(769));
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk9, c21247917yk3, c21247917yk2, c21247917yk7, c21247917yk8, c21247917yk4, c21247917yk10, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBizInviteMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicBizInviteMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBizInviteMessageBridge.class}[0];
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
        } while (i < 10);
        LJIIJJI = new C21247817yj(ILinkMicBizInviteMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
