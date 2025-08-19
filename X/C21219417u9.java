package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftDialogInfoSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17u9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21219417u9 {
    public static final /* synthetic */ C21219417u9 LIZ = new C21219417u9();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("page_list", 0, new C1607280rop(new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftPageList")), new AObjectS46S0000000_43(159));
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("log_extra", 1, new C1607300ror(c260390A2g, c260390A2g), null);
        LIZJ = c21247917yk2;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftDialogInfoSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftDialogInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(GiftDialogInfoSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
