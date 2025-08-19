package X;

import Y.ACListenerS61S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre.ReplyPadUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.ReplyUISizeManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0VrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814930VrE extends C1348700l5l {
    @Override // X.C1348700l5l
    public final void LJJIL(final View view, VideoItemParams videoItemParams) {
        int iLIZ;
        getQuery().LJIIJ(R.id.v2w).LJJIJIL().setFocusableInTouchMode(false);
        getQuery().LJIIJ(R.id.v2w).LJFF(new ACListenerS61S0100000_24(this, 82));
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.v1q);
        ATListenerS630S0100000_24 aTListenerS630S0100000_24LJIIIIZZ = ViewUtils.LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(aTListenerS630S0100000_24LJIIIIZZ, "newClickScaleTouchListener(...)");
        asyncQueryLJIIJ.LJJIJIIJI(aTListenerS630S0100000_24LJIIIIZZ);
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0VrH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1012950cME.LIZJ(view);
                }
            });
        }
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            iLIZ = ReplyUISizeManager.Companion.LIZ();
        } else {
            iLIZ = ReplyPadUISizeManager.Companion.LIZ();
        }
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            getQuery().LJIIJ(R.id.v1x).LJJIJ(iLIZ * LargeFontModeService.LIZ().getCurrentFontScale(), 1);
        } else {
            getQuery().LJIIJ(R.id.v1x).LJJIJ(iLIZ, 1);
        }
    }
}
