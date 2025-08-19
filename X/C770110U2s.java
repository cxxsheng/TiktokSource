package X;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.challenge.recommend.RecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0U2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770110U2s {
    public static AVRecommendHashTagResponse LIZ(RecommendHashTagResponse recommendHashTagResponse) {
        if (recommendHashTagResponse == null) {
            return null;
        }
        AVRecommendHashTagResponse aVRecommendHashTagResponse = new AVRecommendHashTagResponse();
        aVRecommendHashTagResponse.LJII(recommendHashTagResponse.c);
        aVRecommendHashTagResponse.LJIIIZ(recommendHashTagResponse.b);
        aVRecommendHashTagResponse.LJIIJJI(recommendHashTagResponse.e);
        aVRecommendHashTagResponse.LJIIJ(recommendHashTagResponse.d);
        List arrayList = recommendHashTagResponse.a;
        if (arrayList == null) {
            arrayList = new ArrayList(0);
        }
        aVRecommendHashTagResponse.LJI(Lists.newArrayList(Lists.LIZIZ(arrayList, new Function() { // from class: X.0U4M
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                C0U4N c0u4n = (C0U4N) obj;
                C0U4L c0u4l = new C0U4L();
                if (c0u4n != null) {
                    c0u4l.LIZ = c0u4n.LIZ;
                    c0u4l.LIZIZ = c0u4n.LIZJ;
                    c0u4l.LIZJ = new C1346830l2k().LIZ(c0u4n.LIZIZ);
                    c0u4l.LIZLLL = c0u4n.LJ;
                    if (c0u4n.LIZLLL != null) {
                        c0u4l.LJ = C0U4V.LIZIZ.LIZLLL(c0u4n);
                    }
                }
                return c0u4l;
            }
        })));
        aVRecommendHashTagResponse.LJIIIIZZ(recommendHashTagResponse.LJJLIIIJLJLI());
        return aVRecommendHashTagResponse;
    }
}
