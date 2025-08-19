package X;

import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0hzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229350hzG {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    public static void LIZ(Aweme aweme, VideoPlayTimeEvent videoPlayTimeEvent, String str) {
        String str2;
        if (aweme == null || str == null) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(!DetailPagePanelProxy.LJII(aweme, str));
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        String desc = aweme.getDesc();
        if (desc != null && desc.length() != 0) {
            if (aweme.getIsTitleFold() == 1) {
                str2 = "fold_caption";
            } else {
                str2 = "unfolded_caption";
            }
        } else {
            str2 = "empty_title";
        }
        videoPlayTimeEvent.LIZLLL("video_caption_type", str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    public static void LIZIZ(Aweme aweme, VideoPlayEvent videoPlayEvent, String str) {
        int i;
        if (str == null) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        int i2 = 1;
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(!DetailPagePanelProxy.LIZLLL(str));
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        if (DetailPagePanelConfig.LIZIZ() && DetailPagePanelProxy.LJII(aweme, str)) {
            i = 1;
            if (!DetailPagePanelProxy.LJIIJJI(aweme)) {
            }
            videoPlayEvent.LIZLLL("is_related_recommended_entrance", String.valueOf(i));
            videoPlayEvent.LIZLLL("have_c_video", String.valueOf(i2));
        }
        i = 0;
        i2 = 0;
        videoPlayEvent.LIZLLL("is_related_recommended_entrance", String.valueOf(i));
        videoPlayEvent.LIZLLL("have_c_video", String.valueOf(i2));
    }
}
