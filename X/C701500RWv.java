package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701500RWv {
    public static final /* synthetic */ int LIZ = 0;

    public static AVChallenge LIZIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        AVChallenge aVChallengeLJIJ = shortVideoContext.LJIJ();
        if (aVChallengeLJIJ == null) {
            return C701580RXd.LIZ;
        }
        return aVChallengeLJIJ;
    }

    public static List LIZ(ShortVideoContext shortVideoContext) {
        AVChallenge aVChallenge;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        List<AVChallenge> listLJIJI = shortVideoContext.LJIJI();
        Intrinsics.checkNotNullExpressionValue(listLJIJI, "getRecordChallenges(...)");
        if (listLJIJI.isEmpty() && (aVChallenge = C701580RXd.LIZ) != null) {
            listLJIJI.add(aVChallenge);
        }
        return listLJIJI;
    }

    public static List LIZJ(ShortVideoContext shortVideoContext) {
        ShareContext shareContext;
        ArrayList<String> hashTags;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (TextUtils.equals(shortVideoContext.getEditReportModel().getEnterFrom(), "open_platform_share") && (shareContext = shortVideoContext.f12355O) != null && (hashTags = shareContext.getHashTags()) != null && (!hashTags.isEmpty())) {
            ArrayList<String> hashTags2 = shortVideoContext.f12355O.getHashTags();
            Intrinsics.checkNotNullExpressionValue(hashTags2, "getHashTags(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashTags2, 10));
            Iterator<String> it = hashTags2.iterator();
            while (it.hasNext()) {
                String next = it.next();
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = next;
                arrayList.add(aVChallenge);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
