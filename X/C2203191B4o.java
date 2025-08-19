package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203191B4o extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Aweme aweme = getAweme();
        if (aweme != null && aweme.awemePosition == 0) {
            if (aweme.getOtherParam("ug_info_res") != null || aweme.getOtherParam("ug_info_parse_seq_gid") != null) {
                IAwemeJingxuanService.LIZ.getClass();
                C2202971B3s.LIZ().LJIIJJI();
                aweme.removeOtherParam("ug_info_res");
                aweme.removeOtherParam("ug_info_recall_gids");
                aweme.removeOtherParam("ug_info_parse_seq_gid");
                aweme.removeOtherParam("ug_info_parse_gid");
            }
        }
    }
}
