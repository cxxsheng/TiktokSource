package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatusFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2525709oK {
    public static final /* synthetic */ C2525709oK LIZ = new C2525709oK();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    public static C21247817yj LIZ() {
        return LJI;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("subtitle_style", 1, c260330A2a, null);
        LIZIZ = c21247917yk;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("x", 2, c260370A2e, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("y", 3, c260370A2e, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("subtitle_type", 4, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("activate_status", 5, c260330A2a, null);
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicSubtitleSettingStatusFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicSubtitleStatus");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(LinkmicSubtitleSettingStatusFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
