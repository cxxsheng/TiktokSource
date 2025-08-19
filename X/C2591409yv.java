package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.ILinkmicGiftRecipientContentFlexImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2591409yv {
    public static final /* synthetic */ C2591409yv LIZ = new C2591409yv();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247817yj LJFF;

    public static C21247817yj LIZ() {
        return LJFF;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(MiPushCommandMessage.KEY_REASON, 2, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_recipient_user_id", 1, C0A2Z.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gift_recipient_open_id", 5000, c260390A2g, null);
        LJ = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGiftRecipientContentFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicGiftRecipientContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        LJFF = new C21247817yj(ILinkmicGiftRecipientContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
