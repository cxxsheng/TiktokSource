package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.link.model.IPKIconBubbleFlexImpl;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2500809kJ {
    public static final /* synthetic */ C2500809kJ LIZ = new C2500809kJ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;
    public static final IText LJIIIZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("bubble_type", 4, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("display_text", 2, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(668));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_icon", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(686));
        LIZLLL = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("schema", 3, c260390A2g, null);
        LJ = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("show_time", 6, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("show_count", 7, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("activity_name", 5, c260390A2g, null);
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IPKIconBubbleFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PKIconBubble");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IPKIconBubbleFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        LJIIIZ = (IText) ((FlexModel) C21248617yr.LIZLLL(IText.class));
    }
}
