package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.gift.platform.core.setting.HarmonyGiftPanelSettingSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17u2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21218717u2 {
    public static final /* synthetic */ C21218717u2 LIZ = new C21218717u2();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("scheme", 1, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("disable_diy_card_name_list", 2, new C1607280rop(c260390A2g), null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("disable_buff_card_id_list", 3, new C1607280rop(C260330A2a.LIZJ), null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("banner_open_schema_config", 4, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.platform.core.setting.GiftPanelBannerOpenSchemaConfig"), new AObjectS46S0000000_43(126));
        LJFF = c21247917yk5;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HarmonyGiftPanelSettingSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.platform.core.setting.HarmonyGiftPanelSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(HarmonyGiftPanelSettingSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
