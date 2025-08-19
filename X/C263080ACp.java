package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IMultiChannelDataExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263080ACp {
    public static final /* synthetic */ C263080ACp LIZ = new C263080ACp();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("pre_rtc_info", 3, new C21247617yh("webcast.data.PreRTCInfo"), new AObjectS15S0000000_5(578));
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMultiChannelDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.GetCrossRoomRTCInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IMultiChannelDataBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMultiChannelDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
