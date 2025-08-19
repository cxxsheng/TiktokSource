package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicInfoExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ATz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267600ATz {
    public static final /* synthetic */ C267600ATz LIZ = new C267600ATz();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("link_mic_id", 2, c0a2z, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 5, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linkmic_id_str", 8, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("vendor", 9, c0a2z, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicInfo.class}[0];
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
        } while (i < 4);
        LJFF = new C21247817yj(ILinkMicInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
