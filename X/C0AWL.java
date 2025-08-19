package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleSettingExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AWL {
    public static final /* synthetic */ C0AWL LIZ = new C0AWL();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247817yj LJIIJJI;

    public static C21247817yj LIZ() {
        return LJIIJJI;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("finished", 6, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("channel_id", 1, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 2, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_time_ms", 4, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("theme", 5, C260390A2g.LIZJ, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("battle_id", 7, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("match_type", 8, c0a2z, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("play_mode", 9, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("team_mode", 10, c0a2z, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("activity_mode", 11, c0a2z, null);
        LJIIJ = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk9, c21247917yk6, c21247917yk7, c21247917yk10, c21247917yk, c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkMicBattleSettingExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMic.LinkMicBattleSetting");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ILinkMicBattleSetting.class}[0];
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
        } while (i < 10);
        LJIIJJI = new C21247817yj(ILinkMicBattleSettingExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
