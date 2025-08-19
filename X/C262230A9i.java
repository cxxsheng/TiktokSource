package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBizExtraExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262230A9i {
    public static final /* synthetic */ C262230A9i LIZ = new C262230A9i();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("open_game_config", 1, new C21247617yh("webcast.data.OpenGameConfig"), new AObjectS15S0000000_5(716));
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBizExtraExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMicBizExtra");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBizExtraBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(ILinkMicBizExtraExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
