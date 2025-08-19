package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.gift.configmodel.CleanStrategyConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21142117hg {
    public static final /* synthetic */ C21142117hg LIZ = new C21142117hg();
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
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("pool_config", 1, new C1607300ror(c260390A2g, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.AssetPoolConfigSetting")), new AObjectS46S0000000_43(5));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("download_black_list_config", 2, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.BlackAndWhiteListConfig"), new AObjectS46S0000000_43(6));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("clean_white_list_config", 3, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.BlackAndWhiteListConfig"), new AObjectS46S0000000_43(7));
        LJ = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("asset_expire_duration", 4, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("diff_clean_enable", 5, c260360A2d, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("live_effect_api_add_user_portrait_param", 6, new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.DeviceStorageSetting"), new AObjectS46S0000000_43(8));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("download_asset_trigger_related_pool_clean_interval", 7, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("live_asset_pool_not_add_black_list", 8, new C1607280rop(c260390A2g), null);
        LJIIIZ = c21247917yk9;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk7, c21247917yk8, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk6, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CleanStrategyConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.CleanStrategyConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        LJIIJ = new C21247817yj(CleanStrategyConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
