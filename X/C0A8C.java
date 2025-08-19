package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainMatchRoomInfoExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A8C, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8C {
    public static final /* synthetic */ C0A8C LIZ = new C0A8C();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_host_channel", 4, new C1607300ror(c0a2z, c0a2z), null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainMatchRoomInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchRoomInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IMatchRoomInfo.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMainMatchRoomInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
