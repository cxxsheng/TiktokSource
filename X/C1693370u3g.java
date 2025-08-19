package X;

import com.ss.android.ugc.aweme.commercialize.ab.SoftAdVideoContinuePlayConfig;
import com.ss.android.ugc.aweme.commercialize.ab.SoftAdVideoContinuePlayExp;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693370u3g {
    public static final Boolean LIZ(Aweme aweme) {
        if (Intrinsics.areEqual(((SoftAdVideoContinuePlayConfig) SoftAdVideoContinuePlayExp.LIZIZ.getValue()).getEnable(), Boolean.TRUE)) {
            if (aweme != null) {
                return Boolean.valueOf(AwemeAdRankUtilsKt.LIZ(aweme));
            }
            return null;
        }
        boolean z = true;
        if (aweme == null || !aweme.isAd() || CommonAdDataBaseUtils.LJJJJL(aweme)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
