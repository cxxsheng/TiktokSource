package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.privilege.model.touch.DiamondListBannerDetailFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17sI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21207917sI {
    public static final /* synthetic */ C21207917sI LIZ = new C21207917sI();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    static {
        C21247917yk c21247917yk = new C21247917yk("main_text", 1, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(291));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("main_text_button", 2, new C21247617yh("webcast.data.TouchButton"), new AObjectS46S0000000_43(292));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("deputy_text", 3, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(294));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bg_img", 4, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(296));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("progress_bar", 5, new C21247617yh("webcast.data.ProgressBar"), new AObjectS46S0000000_43(297));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("upper_right_text", 6, new C1607280rop(new C21247617yh("webcast.data.RichText")), new AObjectS46S0000000_43(298));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DiamondListBannerDetailFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DiamondListBannerDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(DiamondListBannerDetailFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
