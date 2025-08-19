package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.kmp.gamecp.base.settings.GameCPSettingFilterConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09VC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VC {
    public static final /* synthetic */ C09VC LIZ = new C09VC();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("filter_rules", 0, new C1607300ror(c260390A2g, new C21247617yh("__serializable_object__.com.bytedance.kmp.gamecp.base.settings.FilterRule")), new AObjectS15S0000000_5(953));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("filter_config", 1, new C1607300ror(c260390A2g, new C21247617yh("__serializable_object__.com.bytedance.kmp.gamecp.base.settings.FilterConfig")), new AObjectS15S0000000_5(954));
        LIZJ = c21247917yk2;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameCPSettingFilterConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.kmp.gamecp.base.settings.GameCPSettingFilterConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(GameCPSettingFilterConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
