package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerEnterContentExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A6L, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6L {
    public static final /* synthetic */ C0A6L LIZ = new C0A6L();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("link_icon_config", 10, new C21247617yh("webcast.data.LinkIconConfig"), new AObjectS15S0000000_5(789));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ui_config", 12, new C21247617yh("webcast.data.LinkmicUIConfig"), new AObjectS15S0000000_5(807));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("battle_display_entrance", 13, C260360A2d.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerEnterContentExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerEnterContent");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkerEnterContentBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(ILinkerEnterContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
