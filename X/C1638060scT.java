package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.livesdk.gift.configmodel.TraySpecialComboRangeConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0scT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638060scT {
    public static final /* synthetic */ C1638060scT LIZ = new C1638060scT();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("big_gift_config", 1, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.TrayComboAnimationConfig"), new AObjectS39S0000000_32(1));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("small_gift_config", 2, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.TrayComboAnimationConfig"), new AObjectS39S0000000_32(0));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("live_small_gift_combo_view_show_time", 3, C0A2Z.LIZJ, null);
        LJ = c21247917yk4;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TraySpecialComboRangeConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.TraySpecialComboRangeConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(TraySpecialComboRangeConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
