package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.settings.pk.PkAnimalMoveDistanceSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17T6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17T6 {
    public static final /* synthetic */ C17T6 LIZ = new C17T6();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    static {
        C260380A2f c260380A2f = C260380A2f.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("pk_start", 0, c260380A2f, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pk_end", 1, c260380A2f, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multi_pk_start", 2, c260380A2f, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_pk_end", 3, c260380A2f, null);
        LJ = c21247917yk4;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PkAnimalMoveDistanceSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.settings.pk.PkAnimalMoveDistance");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(PkAnimalMoveDistanceSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
