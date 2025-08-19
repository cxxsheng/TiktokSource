package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.platform.business.config.BuffAndDiyCardConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21217817tt {
    public static final /* synthetic */ C21217817tt LIZ = new C21217817tt();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable_manual_select_locked_card_tabs", 0, new C1607280rop(c260330A2a), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enable_default_select_locked_card_tabs", 1, new C1607280rop(c260330A2a), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable_show_icon_for_last_send_card", 2, C260360A2d.LIZJ, null);
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BuffAndDiyCardConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.platform.business.config.BuffAndDiyCardConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(BuffAndDiyCardConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
