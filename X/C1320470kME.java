package X;

import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.hotspot.data.HotSearchAwemeApi;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRequestType;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320470kME extends AbstractC1320420kM9<C1320480kMF, HotSpotAwemes> {
    public static Observable LIZ(C1320480kMF req) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(req, "req");
        int i2 = 1;
        if (req.LIZIZ.LIZIZ == HotSpotRequestType.HIDDEN_VIDEO) {
            i = 1;
        } else {
            i = 0;
        }
        HotSearchAwemeApi.LIZ.getClass();
        HotSearchAwemeApi hotSearchAwemeApi = C1260150imw.LIZIZ;
        String str2 = req.LIZJ;
        int i3 = req.LIZIZ.LIZ;
        if (!req.LJIIZILJ) {
            if (i != 0) {
                i2 = 10;
            } else {
                i2 = 50;
            }
        }
        String str3 = req.LJFF;
        Long l = req.LJI;
        boolean z = req.LJ;
        String str4 = req.LJII;
        String str5 = req.LJIIIIZZ;
        boolean z2 = req.LJIIIZ;
        String str6 = req.LJIIJ;
        if (req.LJIIJJI) {
            str = "click";
        } else {
            str = "slide";
        }
        Observable<HotSpotAwemes> awemesByHotWord = hotSearchAwemeApi.getAwemesByHotWord(str2, i3, i2, str3, l, z ? 1 : 0, str4, str5, z2 ? 1 : 0, str, i, str6, req.LJIIL, req.LJIILIIL, req.LJIILLIIL, req.LJIILJJIL);
        String str7 = HotSpotUtils.LIZ;
        Observable<HotSpotAwemes> observableRetry = awemesByHotWord.retry(3L);
        Intrinsics.checkNotNullExpressionValue(observableRetry, "retry(...)");
        return observableRetry;
    }
}
