package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.DialogIconSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17u6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21219117u6 {
    public static final /* synthetic */ C21219117u6 LIZ = new C21219117u6();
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
    public static final C21247917yk LJIIJJI;
    public static final C21247917yk LJIIL;
    public static final C21247817yj LJIILIIL;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 0, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("banner_scheme_url", 1, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_gift_icon", 2, new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.DefaultDialogIconModel"), new AObjectS46S0000000_43(151));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("selected_gift_icon", 3, new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.SelectedDialogIconModel"), new AObjectS46S0000000_43(152));
        LJ = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("diamond_count", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("group_info", 5, new C1607280rop(new C21247617yh("webcast.data.GiftGroupInfo")), new AObjectS15S0000000_5(456));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("selected_dynamic_effect", 6, c0a2z, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("is_prop", 7, C260360A2d.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("prop_info", 8, new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.PropInfo"), new AObjectS46S0000000_43(153));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("gift_type", 9, c260330A2a, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("primary_effect_id", 10, c0a2z, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("asset_ids", 11, new C1607280rop(c0a2z), null);
        LJIIL = c21247917yk12;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk8, c21247917yk12, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk10, c21247917yk5, c21247917yk9, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DialogIconSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.DialogIcon");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(DialogIconSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
