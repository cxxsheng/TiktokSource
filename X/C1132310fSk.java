package X;

import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0fSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132310fSk {
    public static long LIZ;
    public static long LIZIZ;
    public static NormalizedExtendData LIZJ;
    public static String LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI = true;
    public static final Map<String, Boolean> LJII = new LinkedHashMap();

    public static void LIZ() {
        InterfaceC1132230fSc interfaceC1132230fSc;
        String str;
        if (LIZJ != null && LJ && (interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class)) != null) {
            NormalizedExtendData normalizedExtendData = LIZJ;
            if (normalizedExtendData != null) {
                str = normalizedExtendData.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1132230fSc.LLI(str, null);
        }
    }
}
