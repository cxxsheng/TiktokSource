package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.model.main.IMainListUserExtraExtensionImpl;
import com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A5M, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A5M {
    public static final /* synthetic */ C0A5M LIZ = new C0A5M();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("rank_contributor_ids", 11, new C1607280rop(C0A2Z.LIZJ), null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainListUserExtraExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserExtra");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IListUserExtraBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMainListUserExtraExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
