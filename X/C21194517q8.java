package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.IMainLinkmicDecorationConfigExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17q8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21194517q8 {
    public static final /* synthetic */ C21194517q8 LIZ = new C21194517q8();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("sponsor_bg_color", 9, C260390A2g.LIZJ, null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainLinkmicDecorationConfigExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.LinkmicDecorationConfig");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkmicDecorationConfig.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMainLinkmicDecorationConfigExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
