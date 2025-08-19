package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.IOneKeyPayFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21190117pQ {
    public static final /* synthetic */ C21190117pQ LIZ = new C21190117pQ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("support_one_key_pay", 1, C260360A2d.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("one_key_pay_msg", 2, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IOneKeyPayFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.diamond.OneKeyPay");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IOneKeyPayFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
