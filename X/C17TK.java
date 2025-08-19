package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting_ForeConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17TK, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17TK {
    public static final /* synthetic */ C17TK LIZ = new C17TK();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("interval", 0, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sample_count", 1, C260330A2a.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 2, c0a2z, null);
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkPerformanceSetting_ForeConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.config.LinkPerformanceSetting.ForeConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(LinkPerformanceSetting_ForeConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
