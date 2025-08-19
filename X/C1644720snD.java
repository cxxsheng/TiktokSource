package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.platform.core.model.extension.IRevenuePropConsumeResultExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0snD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644720snD {
    public static final /* synthetic */ C1644720snD LIZ = new C1644720snD();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("gift", 17, new C21247617yh("webcast.data.GiftStruct"), new AObjectS39S0000000_32(66));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("client_gift_source", 18, C0A2Z.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRevenuePropConsumeResultExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.prop.PropConsumeResult.Data");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IPropConsumeResult.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IRevenuePropConsumeResultExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
