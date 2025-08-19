package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentV2Settings;
import com.ss.android.ugc.aweme.closefriends.moment.api.VisitorListForVideo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402420mUP {
    public static boolean LIZ(float f, float f2) {
        return f2 - 0.01f < f && f < f2 + 0.01f;
    }

    @Deprecated(message = "重构框架爱使用 use MomentResize Util")
    public static boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        return !LIZ(LIZLLL(aweme), 1.0f);
    }

    public static boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!MomentV2Settings.LIZ() && aweme.nowPostType == 1) {
            return true;
        }
        return false;
    }

    public static List LIZIZ(List list) {
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Aweme aweme : list) {
            C1402430mUQ c1402430mUQ = new C1402430mUQ();
            c1402430mUQ.LIZ = aweme;
            arrayList.add(c1402430mUQ);
        }
        return arrayList;
    }

    @Deprecated(message = "重构框架爱使用 use MomentResize Util")
    public static float LIZLLL(Aweme aweme) {
        ImageUrlStruct imageUrlStruct;
        int i;
        UrlModel urlModel;
        float fFloatValue;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.cfItemType == 1) {
            Video video = aweme.getVideo();
            if (video == null || video.getHeight() == 0) {
                return 1.0f;
            }
            fFloatValue = video.getWidth() * 1.0f;
            fFloatValue2 = video.getHeight();
        } else if (LJFF(aweme)) {
            NowPostInfo nowPostInfo = aweme.nowPostInfo;
            if (nowPostInfo == null || (urlModel = nowPostInfo.backImage) == null) {
                return 1.0f;
            }
            Integer height = urlModel.getHeight();
            if (height != null && height.intValue() == 0) {
                return 0.75f;
            }
            Integer width = urlModel.getWidth();
            Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
            fFloatValue = width.floatValue() * 1.0f;
            Integer height2 = urlModel.getHeight();
            Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
            fFloatValue2 = height2.floatValue();
        } else {
            List<ImageUrlStruct> list = aweme.images;
            if (list == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (i = imageUrlStruct.height) == 0) {
                return 1.0f;
            }
            return (imageUrlStruct.width * 1.0f) / i;
        }
        return fFloatValue / fFloatValue2;
    }

    public static List LIZJ(List currentMomentList, C1405530mZQ c1405530mZQ) {
        VisitorListForVideo visitorListForVideo;
        Object next;
        Aweme awemeById;
        AwemeStatistics statistics;
        IAwemeService iAwemeService;
        long commentCount;
        String aid;
        Intrinsics.checkNotNullParameter(currentMomentList, "currentMomentList");
        List<Aweme> listLIZ = c1405530mZQ.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZ) {
            Aweme aweme = (Aweme) obj;
            if (!(currentMomentList instanceof Collection) || !currentMomentList.isEmpty()) {
                Iterator it = currentMomentList.iterator();
                while (it.hasNext()) {
                    C1402430mUQ c1402430mUQ = (C1402430mUQ) it.next();
                    String aid2 = aweme.getAid();
                    Aweme aweme2 = c1402430mUQ.LIZ;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid2, aid)) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Aweme aweme3 = (Aweme) it2.next();
            if (aweme3 != null && aweme3.getAid() != null) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null) {
                    awemeById = iAwemeServiceLJIJI.getAwemeById(aweme3.getAid());
                } else {
                    awemeById = null;
                }
                if (C21629519e6.LJIJI(awemeById)) {
                    ServiceManager serviceManager = ServiceManager.get();
                    long diggCount = 0;
                    if (serviceManager != null && (iAwemeService = (IAwemeService) serviceManager.getService(IAwemeService.class)) != null) {
                        String aid3 = aweme3.getAid();
                        AwemeStatistics statistics2 = aweme3.getStatistics();
                        if (statistics2 != null) {
                            commentCount = statistics2.getCommentCount();
                        } else {
                            commentCount = 0;
                        }
                        iAwemeService.LJIILLIIL(commentCount, aid3);
                    }
                    if (awemeById != null && (statistics = awemeById.getStatistics()) != null) {
                        AwemeStatistics statistics3 = aweme3.getStatistics();
                        if (statistics3 != null) {
                            diggCount = statistics3.getDiggCount();
                        }
                        statistics.setDiggCount(diggCount);
                    }
                } else {
                    IAwemeService iAwemeServiceLJIJI2 = AwemeService.LJIJI();
                    if (iAwemeServiceLJIJI2 != null) {
                        iAwemeServiceLJIJI2.LLIIIZ(aweme3);
                    }
                }
            }
            C1402430mUQ c1402430mUQ2 = new C1402430mUQ();
            c1402430mUQ2.LIZ = aweme3;
            List<VisitorListForVideo> listLJI = c1405530mZQ.LJI();
            if (listLJI != null) {
                Iterator<T> it3 = listLJI.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (Intrinsics.areEqual(((VisitorListForVideo) next).getAid(), aweme3.getAid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                visitorListForVideo = (VisitorListForVideo) next;
            } else {
                visitorListForVideo = null;
            }
            c1402430mUQ2.LIZIZ = visitorListForVideo;
            arrayList2.add(c1402430mUQ2);
        }
        return arrayList2;
    }
}
