package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicBackstageInviteMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2509609lj {
    public static final /* synthetic */ C2509609lj LIZ = new C2509609lj();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), new AObjectS15S0000000_5(858));
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkmicBackstageInviteMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorLinkmicBackstageInviteMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IAnchorLinkmicBackstageInviteMessageBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IAnchorLinkmicBackstageInviteMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
