package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContentExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263070ACo {
    public static final /* synthetic */ C263070ACo LIZ = new C263070ACo();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 5, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linked_users", 2, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(576));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linker_content_map", 6, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), new AObjectS15S0000000_5(595));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("leave_source", 7, C260330A2a.LIZJ, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("multi_channel_info", 9, new C21247617yh("webcast.data.MultiChannelInfo"), new AObjectS15S0000000_5(612));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pre_rtc_info", 8, new C21247617yh("webcast.data.PreRTCInfo"), new AObjectS15S0000000_5(629));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerLeaveContentExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerLeaveContent");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkerLeaveContentBridge.class}[0];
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
        } while (i < 6);
        LJII = new C21247817yj(ILinkerLeaveContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
