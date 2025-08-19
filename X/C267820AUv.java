package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBanUserFlexImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267820AUv {
    public static final /* synthetic */ C267820AUv LIZ = new C267820AUv();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushCommandMessage.KEY_REASON, 2, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("url", 3, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("schema_url", 6, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBanUserFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BanUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(IBanUserFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
