package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.browser.jsbridge.base.HandlePkNativeViewParamModelSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17TD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17TD {
    public static final /* synthetic */ C17TD LIZ = new C17TD();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("type", 0, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("data", 1, new C1607280rop(C260390A2g.LIZJ), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("play_widget_type", 2, c260330A2a, null);
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HandlePkNativeViewParamModelSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.HandlePkNativeViewParamModel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(HandlePkNativeViewParamModelSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
