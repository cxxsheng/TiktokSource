package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.ResourceRecordModelSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21127717fM {
    public static final /* synthetic */ C21127717fM LIZ = new C21127717fM();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("last_used_time", 0, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("size", 1, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("md5", 2, C260390A2g.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("asset_id", 3, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("keep_alive_time", 4, c0a2z, null);
        LJFF = c21247917yk5;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ResourceRecordModelSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.platform.business.effect.delete.ResourceRecordModel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ResourceRecordModelSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
