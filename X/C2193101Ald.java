package X;

import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ald, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193101Ald {
    public static void LIZ(String trackId, List list, PageContext pageContext, GuideUseLunaScene diversionScene, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(diversionScene, "diversionScene");
        MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(diversionScene);
        MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
        if (miniLunaEnterDataLIZJ == null || (str = miniLunaEnterDataLIZJ.d) == null) {
            str = "";
        }
        MiniLunaGuideUseLunaUtil.LIZ(miniLunaGuideUseLunaUtil, trackId, list, guideUseLunaSceneLIZ, new C2196381Aqv("", str, null, null, null, trackId, null, null, null, null, 988), null, z, null, null, null, null, 8048);
    }
}
