package X;

import com.bytedance.push.settings.PushOnlineSettings;
import java.util.List;

/* renamed from: X.0HbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448290HbE {
    public static volatile C448290HbE LJIIZILJ;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public List<String> LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public List<List<String>> LJIIJ;
    public List<String> LJIIJJI;
    public List<String> LJIIL;
    public List<C0HB5> LJIILIIL;
    public long LJIILJJIL;
    public List<String> LJIILL;
    public List<String> LJIILLIIL;

    public static C448290HbE LIZ() {
        if (LJIIZILJ == null) {
            synchronized (C448290HbE.class) {
                if (LJIIZILJ == null) {
                    LJIIZILJ = ((PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class)).LJIILL();
                }
            }
        }
        return LJIIZILJ;
    }
}
