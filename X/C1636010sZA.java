package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKtFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0sZA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636010sZA {
    public static final /* synthetic */ C1636010sZA LIZ = new C1636010sZA();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(26));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MagicBoxDescriptionKtFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxMessage.ImgText");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(MagicBoxDescriptionKtFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
