package X;

import android.content.Context;
import android.view.View;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0tvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688420tvh extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        Context context;
        String aid;
        String string;
        Map<String, String> map;
        if (getAweme() == null) {
            return;
        }
        View rootView = getRootView();
        String str = null;
        if (rootView != null) {
            context = rootView.getContext();
        } else {
            context = null;
        }
        Aweme aweme = getAweme();
        if (aweme != null && (map = aweme.mlVideoBannerStruct) != null) {
            str = map.get("landingSchema");
        }
        SmartRouter.buildRoute(context, str).open();
        Aweme aweme2 = getAweme();
        Integer numValueOf = Integer.valueOf(getCardContext().LJFF());
        Map<String, Integer> map2 = C1688550tvu.LIZIZ;
        Aweme aweme3 = getAweme();
        String str2 = "";
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        Integer num = (Integer) ((LinkedHashMap) map2).get(aid);
        if (num != null && (string = num.toString()) != null) {
            str2 = string;
        }
        C2203401B5j.LIZJ(aweme2, numValueOf, str2);
    }
}
