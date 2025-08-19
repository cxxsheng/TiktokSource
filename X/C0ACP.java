package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserListFlexImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACP {
    public static final /* synthetic */ C0ACP LIZ = new C0ACP();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(752));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("battle_stats", 2, new C21247617yh("webcast.data.BattleStatsMeta"), new AObjectS15S0000000_5(770));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linker_stats", 4, new C21247617yh("webcast.data.LinkerStats"), new AObjectS15S0000000_5(788));
        LIZLLL = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("linker_content_map", 3, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), new AObjectS15S0000000_5(806));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, new C21247617yh("webcast.api.linkmic.ListBizExtra"), new AObjectS15S0000000_5(824));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("audio_punish_info", 8, new C21247617yh("webcast.data.AnchorLinkmicAudioPunishInfo"), new AObjectS15S0000000_5(840));
        LJII = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkUserListFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IAnchorLinkUserListFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
