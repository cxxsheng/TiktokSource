package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkRecordsResponseFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268310AWs {
    public static final /* synthetic */ C268310AWs LIZ = new C268310AWs();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    public static C21247817yj LIZ() {
        return LJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("records", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic.AnchorLinkmicRecordsResponse.RecordInfo")), new AObjectS15S0000000_5(540));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("next_offset", 2, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("has_more_record", 3, C260360A2d.LIZJ, null);
        LIZLLL = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkRecordsResponseFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.AnchorLinkmicRecordsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(ILinkRecordsResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
