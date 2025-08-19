package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.browser.jsbridge.base.StartAutoMatchParamModelSerialImpl;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17TR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17TR {
    public static final /* synthetic */ C17TR LIZ = new C17TR();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("matchType", 0, c260330A2a, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("matchStyleType", 1, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(Scene.SCENE_SERVICE, 2, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("activityType", 3, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("source", 4, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, c260390A2g, null);
        LJI = c21247917yk6;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk6, c21247917yk5, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StartAutoMatchParamModelSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.browser.jsbridge.base.StartAutoMatchParamModel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(StartAutoMatchParamModelSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
