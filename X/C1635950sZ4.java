package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.profit.privilege.model.danmu.IScreenChatTabResponseFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0sZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635950sZ4 {
    public static final /* synthetic */ C1635950sZ4 LIZ = new C1635950sZ4();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("item", 1, new C1607280rop(new C21247617yh("webcast.api.privilege.TabItem")), new AObjectS39S0000000_32(33));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("shadow_type", 2, C0A2Z.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IScreenChatTabResponseFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.privilege.ScreenChatTabResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IScreenChatTabResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
