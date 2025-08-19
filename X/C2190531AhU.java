package X;

import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190531AhU {
    public final boolean LIZ;
    public String LIZIZ;
    public String LIZLLL;
    public String LJFF;
    public boolean LIZJ = true;
    public boolean LJ = true;
    public boolean LJI = true;

    public C2190531AhU(boolean z) {
        this.LIZ = z;
    }

    public static Observable LIZ(C2190531AhU c2190531AhU, String secUID) {
        C2190541AhV c2190541AhV;
        c2190531AhU.getClass();
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        if (c2190531AhU.LIZ) {
            if (c2190531AhU.LJI) {
                c2190541AhV = new C2190541AhV(LunaRepository.PlaylistFetchType.AI, c2190531AhU.LJFF, 10);
            } else if (c2190531AhU.LIZJ) {
                c2190541AhV = new C2190541AhV(LunaRepository.PlaylistFetchType.MY_CREATED, c2190531AhU.LIZIZ, 10);
            } else {
                if (!c2190531AhU.LJ) {
                    return null;
                }
                c2190541AhV = new C2190541AhV(LunaRepository.PlaylistFetchType.MY_COLLECT, c2190531AhU.LIZLLL, 10);
            }
        } else if (c2190531AhU.LIZJ) {
            c2190541AhV = new C2190541AhV(LunaRepository.PlaylistFetchType.OTHER_CREATED, c2190531AhU.LIZIZ, 10);
        } else {
            if (!c2190531AhU.LJ) {
                return null;
            }
            c2190541AhV = new C2190541AhV(LunaRepository.PlaylistFetchType.OTHER_COLLECT, c2190531AhU.LIZLLL, 10);
        }
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        return LunaRepository.LIZIZ(c2190541AhV.LIZ, secUID, c2190541AhV.LIZIZ, c2190541AhV.LIZJ).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(c2190531AhU, c2190541AhV, 115), 84));
    }
}
