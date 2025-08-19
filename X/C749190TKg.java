package X;

import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$AIGCInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749190TKg {
    public static final /* synthetic */ int LIZ = 0;

    public static final Pair<String, Boolean> LIZ(String str) {
        String strLIZLLL;
        C749630TLy c749630TLyLIZIZ = C2268221DjV.LIZ().LJLLILLLL().LIZIZ(str);
        String stickerId = null;
        if (c749630TLyLIZIZ != null) {
            String strLJ = c749630TLyLIZIZ.LJ();
            IMetadataCacheManager$AIGCInfo iMetadataCacheManager$AIGCInfoLIZIZ = c749630TLyLIZIZ.LIZIZ();
            if (strLJ != null && (strLIZLLL = C749180TKf.LIZLLL(strLJ)) != null) {
                if (iMetadataCacheManager$AIGCInfoLIZIZ != null) {
                    stickerId = iMetadataCacheManager$AIGCInfoLIZIZ.getStickerId();
                }
                return new Pair<>(strLIZLLL, Boolean.valueOf(Intrinsics.areEqual(stickerId, strLIZLLL)));
            }
        }
        return null;
    }
}
