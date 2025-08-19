package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLegoShowIconExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2302808tT {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(20);
        if (C2296808sV.LIZ && C2199921Awd.LIZIZ.LIZJ(aweme)) {
            arrayList.add(110);
        }
        if (C793202wZ.LIZ) {
            DownLoadUtils.LIZ.getClass();
            if (DownLoadUtils.LIZ(aweme)) {
                arrayList.add(30);
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(arrayList.add(10));
        }
        callScope.getCallResult();
        if (arrayList.size() < 3) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme) {
        User author;
        Video video;
        UrlModel downloadAddr;
        List<String> urlList;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!CastLegoShowIconExperiment.getDistance()) {
            return false;
        }
        if (aweme.isCopyRightLongVideo()) {
            if (PrivacyPermissionService.LIZIZ.LIZ(aweme) || C1694520u5X.LIZIZ.LJIIL(aweme)) {
                return false;
            }
            return C1D7C.LIZ();
        }
        if (aweme.isSelfSee() || !PrivacyPermissionService.LIZIZ.LJFF(aweme) || ((author = aweme.getAuthor()) != null && author.isSecret())) {
            return false;
        }
        if (!SVCastIconShowExperiment.LIZIZ() && (aweme.isNotFreeSeriesAweme() || aweme.isNorFreeAweme())) {
            return false;
        }
        Video video2 = aweme.getVideo();
        if (((video2 == null || (downloadAddr = video2.getH264PlayAddr()) == null) && ((video = aweme.getVideo()) == null || (downloadAddr = video.getDownloadAddr()) == null)) || (urlList = downloadAddr.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null || str.length() == 0) {
            return false;
        }
        return C1D7C.LIZ();
    }
}
