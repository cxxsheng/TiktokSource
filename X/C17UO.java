package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.settings.live.model.RevlinkAudioAbnormalCheckOptConfigSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17UO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UO {
    public static final /* synthetic */ C17UO LIZ = new C17UO();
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
    public static final C21247917yk LJIIL;
    public static final C21247817yj LJIILIIL;

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("enable", 0, c260360A2d, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("abnormal_audio_review_check_window", 1, c260330A2a, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("abnormal_audio_review_threshold", 2, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("diagnosis_loop_callback_time", 3, c260330A2a, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("diagnosis_duration", 4, c260330A2a, null);
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("no_volume_str_list", 5, new C1607280rop(c260390A2g), null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("volume_low_str_list", 6, new C1607280rop(c260390A2g), null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("exclude_str_list", 7, new C1607280rop(c260390A2g), null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("experience_abnormal_reason_enable", 8, c260360A2d, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("toast_gap_duration", 9, c260330A2a, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("same_toast_gap_duration", 10, c260330A2a, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("active_detect_abnormal_reason_enable", 11, c260360A2d, null);
        LJIIL = c21247917yk12;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk12, c21247917yk11, c21247917yk3, c21247917yk, c21247917yk8, c21247917yk2, c21247917yk4, c21247917yk9, c21247917yk10, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RevlinkAudioAbnormalCheckOptConfigSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revlink.impl.settings.live.model.RevlinkAudioAbnormalCheckOptConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(RevlinkAudioAbnormalCheckOptConfigSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
