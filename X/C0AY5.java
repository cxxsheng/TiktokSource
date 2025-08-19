package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.vip.IInfoResponse;
import com.bytedance.android.live.profit.vip.IMainInfoResponseExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AY5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AY5 {
    public static final /* synthetic */ C0AY5 LIZ = new C0AY5();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_member", 4, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("entrance", 5, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("entrance_tab", 6, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("member_type", 7, C260330A2a.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_data", 11, new C21247617yh("webcast.api.subscribe.SubscribeInfoResponse.UserData"), new AObjectS15S0000000_5(98));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_data", 12, new C21247617yh("webcast.api.subscribe.SubscribeInfoResponse.AnchorData"), new AObjectS15S0000000_5(99));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainInfoResponseExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.subscribe.SubscribeInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IInfoResponse.class}[0];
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
        } while (i < 6);
        LJII = new C21247817yj(IMainInfoResponseExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
