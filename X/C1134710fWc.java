package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0fWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134710fWc {
    public static NormalizedExtendData LIZ;
    public static NormalizedExtendData LIZIZ;
    public static NormalizedExtendData LIZJ;

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleClick: ");
        sb.append(str);
        C779860Ubl.LIZJ("PlayletDataUtils", StringBuilderCache.release(sb));
        C1132100fSP.LJI("playlet", C1134550fWM.LIZLLL, false);
        EventBusWrapper.post(new Object() { // from class: X.0fY9
        });
    }
}
