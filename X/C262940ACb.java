package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionFlexImpl;
import com.coremedia.iso.boxes.MetaBox;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262940ACb {
    public static final /* synthetic */ C262940ACb LIZ = new C262940ACb();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        C21247917yk c21247917yk = new C21247917yk(MetaBox.TYPE, 1, new C21247617yh("webcast.data.TouchPositionMeta"), new AObjectS15S0000000_5(977));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("detail", 2, new C21247617yh("webcast.data.TouchPositionDetail"), new AObjectS15S0000000_5(978));
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("biz_extra", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TouchPositionFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TouchPosition");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(TouchPositionFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
