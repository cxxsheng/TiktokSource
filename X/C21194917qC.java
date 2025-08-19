package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.dress.config.ISurpriseGiftFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21194917qC {
    public static final /* synthetic */ C21194917qC LIZ = new C21194917qC();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("subtitle", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("effect", 3, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(221));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("fortune_label", 4, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(225));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("exclusive_gift_icon", 5, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(229));
        LJFF = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ISurpriseGiftFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.RedEnvelopeSkin.SurpriseGift");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(ISurpriseGiftFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
