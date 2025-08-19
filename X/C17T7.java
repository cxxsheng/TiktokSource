package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.settings.dynamic.MultiDynamicConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17T7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17T7 {
    public static final /* synthetic */ C17T7 LIZ = new C17T7();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("live_multi_dynamic_hub_load_enable", 0, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_multi_pk_lynx_control_debug_mode", 1, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_multi_lynx_control_native_view_enable", 2, c260360A2d, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("live_multi_preview_stream_support_dynamic_enable", 3, c260360A2d, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("live_multi_preview_lynx_control_native_view_enable", 4, c260360A2d, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("live_multi_pk_dynamic_offset", 5, c260360A2d, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("live_multi_dynamic_hub_lynx_params", 6, C260390A2g.LIZJ, null);
        LJII = c21247917yk7;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk5, c21247917yk7, c21247917yk3, c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiDynamicConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.settings.dynamic.MultiDynamicConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(MultiDynamicConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
