package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.IGiftExtraListModelFlexImpl;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IPageExtraWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ADO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADO {
    public static final /* synthetic */ C0ADO LIZ = new C0ADO();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("gift_extra", 2, new C1607280rop(C260350A2c.LIZ(IGiftExtraWrapper.class)), new AObjectS15S0000000_5(213));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("scene_config", 3, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.GiftSceneConfig")), new AObjectS15S0000000_5(218));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("page_extra", 4, new C1607300ror(C0A2Z.LIZJ, C260350A2c.LIZ(IPageExtraWrapper.class)), new AObjectS15S0000000_5(223));
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGiftExtraListModelFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftExtraResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(IGiftExtraListModelFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
