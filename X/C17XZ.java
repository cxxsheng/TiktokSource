package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData_IJumpSchemaFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17XZ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17XZ {
    public static final /* synthetic */ C17XZ LIZ = new C17XZ();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("jump_text", 1, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("jump_schema", 2, c260390A2g, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILuckyBoxResponseData_IJumpSchemaFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.BoxListResponse.ResponseData.JumpSchema");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(ILuckyBoxResponseData_IJumpSchemaFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
