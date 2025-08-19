package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResultExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21076817Tf {
    public static final /* synthetic */ C21076817Tf LIZ = new C21076817Tf();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("expand_award", 20, new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.ExpandAward"), new AObjectS46S0000000_43(43));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("dress_id", 16, C260390A2g.LIZJ, null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainLuckyBoxRushResultExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILuckyBoxRushResult.class}[0];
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
        LIZLLL = new C21247817yj(IMainLuckyBoxRushResultExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
