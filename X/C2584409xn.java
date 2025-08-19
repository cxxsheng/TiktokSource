package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfoFlexImpl;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2584409xn {
    public static final /* synthetic */ C2584409xn LIZ = new C2584409xn();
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
    public static final C21247917yk LJIIJJI;
    public static final C21247817yj LJIIL;

    public static C21247817yj LIZ() {
        return LJIIL;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("panel_type", 1, C260330A2a.LIZJ, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(876));
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pk_to_linkmic_image", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(893));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linkmic_to_pk_image", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(910));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("lead_pk_image", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(928));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("lead_pk_freq_key", 7, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("pk_icon", 8, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(478));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("anchor_icon", 9, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(496));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("word_type", 10, c260390A2g, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("button_lead", 11, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.AnchorLinkmicEntranceInfo.LeadInfo")), new AObjectS15S0000000_5(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk10, c21247917yk5, c21247917yk11, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkmicEntranceInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLinkmicEntranceInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(IAnchorLinkmicEntranceInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
