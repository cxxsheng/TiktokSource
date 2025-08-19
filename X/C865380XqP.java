package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;

/* renamed from: X.0XqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865380XqP {
    public static void LIZ(Aweme aweme, MusicTimeView musicTimeView) {
        Boolean boolValueOf;
        if (SearchIterationCodeSettings.LIZIZ("iap_time_hide")) {
            C1181120gjT.LIZLLL("CommonVideo", "[hideTimeWhenChargeContent] ftIapTimeHideDisable");
            return;
        }
        if (C1697760uAl.LIZIZ.LJIIZILJ(aweme)) {
            C1181120gjT.LIZ("CommonVideo", "[hideTimeWhenChargeContent] musicTimeView GONE");
            if (musicTimeView == null) {
                return;
            }
            musicTimeView.setVisibility(8);
            return;
        }
        Boolean boolValueOf2 = null;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(C1693080u3D.LIZLLL(aweme));
            boolValueOf2 = Boolean.valueOf(C1693080u3D.LJIIIZ(aweme));
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hideTimeWhenChargeContent] isChargeAwemeAndNotLimitedFree:false isChargeContent:");
        sb.append(boolValueOf);
        sb.append(" isInLimitedFree:");
        sb.append(boolValueOf2);
        C1181120gjT.LIZ("CommonVideo", StringBuilderCache.release(sb));
    }
}
