package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAutoMatchBannerFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267780AUr {
    public static final /* synthetic */ C267780AUr LIZ = new C267780AUr();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("main_guide_text", 1, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(618));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_guide_text", 2, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(636));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_text", 3, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(655));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAutoMatchBannerFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.AutoMatchBanner");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IAutoMatchBannerFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
