package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.configmodel.DeviceStorageSettingSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21142317hi {
    public static final /* synthetic */ C21142317hi LIZ = new C21142317hi();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("rank_array", 1, new C1607280rop(c0a2z), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("refresh_interval", 2, c0a2z, null);
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DeviceStorageSettingSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livesdk.gift.configmodel.DeviceStorageSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(DeviceStorageSettingSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
