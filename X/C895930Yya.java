package X;

import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0Yya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895930Yya {
    @JvmStatic
    public static void LIZ() {
        C19826012at c19826012atLJIILIIL;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c19826012atLJIILIIL = iLiveOuterServiceLLLLLLIL.LJIILIIL()) != null) {
            c19826012atLJIILIIL.LIZJ("ttlive_search_live_all", 2, new JSONObject());
        }
    }

    @JvmStatic
    public static void LIZIZ() {
        C19826012at c19826012atLJIILIIL;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c19826012atLJIILIIL = iLiveOuterServiceLLLLLLIL.LJIILIIL()) != null) {
            c19826012atLJIILIIL.LIZJ("ttlive_search_live_all", 0, new JSONObject());
        }
    }
}
