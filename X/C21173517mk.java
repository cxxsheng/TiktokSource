package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IMainCustomDiamondExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21173517mk {
    public static final /* synthetic */ C21173517mk LIZ = new C21173517mk();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("icon_image", 8, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(315));
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainCustomDiamondExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CustomizedDiamond");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ICustomDiamond.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMainCustomDiamondExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
