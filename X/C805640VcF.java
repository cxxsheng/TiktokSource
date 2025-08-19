package X;

import com.ss.android.ugc.aweme.dislike.ab.FeedRightAreaZoomInV2;
import com.ss.android.ugc.aweme.experiment.FeedRightAreaZoomInAB;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.FeedAvatarAreaEnlargeOpt;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0VcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805640VcF {
    public static final void LIZ(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            if (FeedRightAreaZoomInAB.LIZIZ) {
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            } else if (FeedRightAreaZoomInV2.LIZIZ) {
                if (function02 == null) {
                    return;
                }
                function02.invoke();
                return;
            } else if (FeedAvatarAreaEnlargeOpt.LIZ() == 0 && !LeftHandEnlargeAb.LIZIZ) {
                if (function04 == null) {
                    return;
                }
                function04.invoke();
                return;
            } else {
                if (function03 == null) {
                    return;
                }
                function03.invoke();
                return;
            }
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
