package X;

import com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouKVUtils;
import kotlin.Lazy;

/* renamed from: X.12ON, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ON {
    public static volatile long LIZ;
    public static volatile long LIZIZ;
    public static volatile long LIZJ;
    public static final /* synthetic */ int LIZLLL = 0;

    public static C12O5 LIZ() {
        long j;
        Lazy lazy = LegouKVUtils.LIZ;
        int iIntValue = ((Number) LegouKVUtils.LIZIZ("LEGOU_INSTALL_FREQUENCY", 0)).intValue();
        long j2 = LIZ;
        long j3 = LIZIZ;
        long j4 = LIZJ;
        if (LIZJ <= 0) {
            j = 0;
        } else {
            j = LIZJ - LIZ;
        }
        return new C12O5(iIntValue, j2, j3, j4, j);
    }
}
