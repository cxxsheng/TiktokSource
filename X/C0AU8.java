package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLinkmicConfigContentFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AU8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AU8 {
    public static final /* synthetic */ C0AU8 LIZ = new C0AU8();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    public static C21247817yj LIZ() {
        return LIZLLL;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("forbid_invite_by_general", 1, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("forbid_apply_from_other", 2, c260360A2d, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorUpdateLinkmicConfigContentFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorUpdateLinkmicConfigContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IAnchorUpdateLinkmicConfigContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
