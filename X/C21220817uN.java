package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftPageListSerialImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21220817uN {
    public static final /* synthetic */ C21220817uN LIZ = new C21220817uN();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247817yj LJI;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("gift_list", 0, new C1607280rop(new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.DialogIcon")), new AObjectS46S0000000_43(BalanceExecutionNormalLow.ID));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tab_name", 1, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(161));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("page_type", 3, C260330A2a.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("page_info", 4, new C21247617yh("webcast.api.gift.PageInfo"), new AObjectS15S0000000_5(457));
        LJFF = c21247917yk5;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftPageListSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.kmp.livesdk.gift.platform.aio.model.GiftPageList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        LJI = new C21247817yj(GiftPageListSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
