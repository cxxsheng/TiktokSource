package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.p0_gov_media.P0GovMediaAccountMock;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.p0_gov_media.P0GovMediaModuleWhiteList;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.p0_gov_media.P0GovMediaSwitchV2;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.19QB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19QB {
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.isGovMediaFeedComponentCtrl != 1) {
                Lazy lazy = P0GovMediaAccountMock.LIZ;
                if (!((Boolean) P0GovMediaAccountMock.LIZ.getValue()).booleanValue()) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean LIZ(Aweme aweme, String str) {
        C19QC c19qc;
        List<String> listLIZIZ;
        List<String> listLIZ;
        if (P0GovMediaSwitchV2.LIZ()) {
            boolean zLIZIZ = LIZIZ(aweme);
            boolean z = false;
            if (!zLIZIZ) {
                return false;
            }
            Lazy lazy = P0GovMediaModuleWhiteList.LIZIZ;
            C19QC c19qc2 = (C19QC) lazy.getValue();
            if ((c19qc2 != null && (listLIZ = c19qc2.LIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZ, str)) || ((c19qc = (C19QC) lazy.getValue()) != null && (listLIZIZ = c19qc.LIZIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, str))) {
                z = true;
            }
            return !z;
        }
        return LIZIZ(aweme);
    }
}
