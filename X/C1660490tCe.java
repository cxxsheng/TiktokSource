package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0tCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660490tCe {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJII(Aweme aweme) {
        if (!LJIIJJI(aweme)) {
            if (aweme != null && aweme.clipPaging != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(Integer num) {
        if (num != null && num.intValue() == 5) {
            return true;
        }
        return false;
    }

    public static boolean LJIILJJIL(Integer num) {
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 3 || num.intValue() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        if (!LJIIJJI(aweme) || aweme == null || aweme.isSlidesBeat == 1 || !aweme.isImageBeat) {
            return false;
        }
        return true;
    }

    public static List LIZJ(ImageUrlStruct imageUrlStruct) {
        UrlModel cover;
        List<String> urlList;
        if (imageUrlStruct == null) {
            return null;
        }
        if (LJIIIZ(Integer.valueOf(imageUrlStruct.clipType))) {
            return imageUrlStruct.urlList;
        }
        if (LJI(imageUrlStruct)) {
            Video video = imageUrlStruct.video;
            if (video == null || (cover = video.getCover()) == null || (urlList = cover.getUrlList()) == null) {
                return imageUrlStruct.urlList;
            }
            return urlList;
        }
        return imageUrlStruct.urlList;
    }

    public static boolean LJ(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (!LJIIJJI(aweme) || aweme == null || (list = aweme.images) == null || list.isEmpty()) {
            return false;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i = ((ImageUrlStruct) it.next()).clipType;
            if (i != 3 && i != 5) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJI(ImageUrlStruct imageUrlStruct) {
        if (imageUrlStruct != null) {
            int i = imageUrlStruct.clipType;
            if (LJIIJ(Integer.valueOf(i)) || LJIILJJIL(Integer.valueOf(imageUrlStruct.clipType)) || LJIIIZ(Integer.valueOf(i))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIIZZ(ImageUrlStruct imageUrlStruct) {
        Integer numValueOf;
        boolean z;
        if (imageUrlStruct != null) {
            numValueOf = Integer.valueOf(imageUrlStruct.clipType);
        } else {
            numValueOf = null;
        }
        if (!LJIIJ(numValueOf) && !LJIILJJIL(numValueOf) && !LJIIIZ(numValueOf)) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static boolean LJIIJJI(Aweme aweme) {
        Comment comment;
        if (AwemeRawAdExtensions.LJIJ(aweme)) {
            return true;
        }
        if (aweme != null) {
            comment = aweme.commentFeedOuterComment;
        } else {
            comment = null;
        }
        if (C1044620dBJ.LJJIJIL(comment)) {
            return true;
        }
        if (!C1660420tCX.LIZ && !C21629519e6.LJJJJLL(aweme)) {
            return false;
        }
        return C21629519e6.LJJJLL(aweme);
    }

    public static List LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj;
                if (LJI(imageUrlStruct) && imageUrlStruct != null && imageUrlStruct.video != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(HorizonModelHelper.LIZLLL((ImageUrlStruct) it.next()));
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        ArrayList arrayList = null;
        if (aweme != null) {
            list = aweme.images;
        } else {
            list = null;
        }
        if (!LJIIJJI(aweme)) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (LJIILJJIL(Integer.valueOf(((ImageUrlStruct) obj).clipType))) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                Integer numValueOf = Integer.valueOf(((ImageUrlStruct) obj2).clipType);
                if (LJIIJ(numValueOf) || LJIILJJIL(numValueOf) || LJIIIZ(numValueOf)) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public static boolean LJFF(Aweme aweme, int i) {
        ImageUrlStruct imageUrlStruct;
        List<ImageUrlStruct> list;
        if (!LJII(aweme)) {
            return false;
        }
        if (aweme != null && (list = aweme.images) != null) {
            imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            imageUrlStruct = null;
        }
        return LJI(imageUrlStruct);
    }

    public static boolean LIZLLL(int i, Aweme aweme) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && LJIILJJIL(Integer.valueOf(imageUrlStruct.clipType)) && imageUrlStruct.readText) {
            return true;
        }
        return false;
    }

    public static boolean LJIIL(Aweme aweme, int i) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        if (LJIIJJI(aweme) && aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            int i2 = imageUrlStruct.clipType;
            if (LJIIJ(Integer.valueOf(i2)) || LJIIIZ(Integer.valueOf(i2))) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJIILL(CommonHorizonModel commonHorizonModel, int i) {
        Aweme aweme;
        ImageUrlStruct imageUrlStruct;
        Aweme aweme2;
        List<ImageUrlStruct> list;
        Integer numValueOf = null;
        if (commonHorizonModel != null) {
            aweme = commonHorizonModel.getAweme();
        } else {
            aweme = null;
        }
        if (!LJII(aweme)) {
            return false;
        }
        if (commonHorizonModel != null && (aweme2 = commonHorizonModel.getAweme()) != null && (list = aweme2.images) != null) {
            imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            imageUrlStruct = null;
        }
        if (!LJI(imageUrlStruct)) {
            if (imageUrlStruct != null) {
                numValueOf = Integer.valueOf(imageUrlStruct.clipType);
            }
            if (!LJIIIZ(numValueOf)) {
                return false;
            }
        }
        return true;
    }
}
