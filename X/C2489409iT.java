package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2489409iT {
    public static final /* synthetic */ C2489409iT LIZ = new C2489409iT();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("precision_match", 2, new C21247617yh("webcast.im.PrecisionMatch"), new AObjectS15S0000000_5(681));
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBattlePrecisionMatchMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattlePrecisionMatchMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBattlePrecisionMatchMessageBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(ILinkMicBattlePrecisionMatchMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
