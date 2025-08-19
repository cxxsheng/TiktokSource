package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfigFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0sZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635980sZ7 {
    public static final /* synthetic */ C1635980sZ7 LIZ = new C1635980sZ7();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C21247917yk c21247917yk = new C21247917yk("enable_preview", 1, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("right_button", 3, new C21247617yh("webcast.data.ProfileCardPreviewButton"), new AObjectS39S0000000_32(32));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, C260390A2g.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("asset_id", 2, C0A2Z.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("text_alignment", 4, C260330A2a.LIZJ, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IDressProfilePreviewConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProfileCardPreviewDock");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(IDressProfilePreviewConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
