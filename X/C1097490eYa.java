package X;

import com.ss.android.ugc.aweme.smartvideo.SVItemCrop;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097490eYa {
    public static final ArrayList<MediaItem> LIZ(List<SVMediaItem> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<MediaItem> arrayList = new ArrayList<>();
        for (SVMediaItem sVMediaItem : list) {
            ItemCrop itemCrop = new ItemCrop(sVMediaItem.getCrop().getUpperLeftX(), sVMediaItem.getCrop().getUpperLeftY(), sVMediaItem.getCrop().getLowerRightX(), sVMediaItem.getCrop().getLowerRightY());
            String materialId = sVMediaItem.getMaterialId();
            long targetStartTime = sVMediaItem.getTargetStartTime();
            boolean zIsMutable = sVMediaItem.isMutable();
            String alignMode = sVMediaItem.getAlignMode();
            boolean zIsSubVideo = sVMediaItem.isSubVideo();
            boolean zIsReverse = sVMediaItem.isReverse();
            int cartoonType = sVMediaItem.getCartoonType();
            int width = sVMediaItem.getWidth();
            int height = sVMediaItem.getHeight();
            long duration = sVMediaItem.getDuration();
            String source = sVMediaItem.getSource();
            String str = "";
            if (source == null) {
                source = "";
            }
            long sourceStartTime = sVMediaItem.getSourceStartTime();
            float cropScale = sVMediaItem.getCropScale();
            String type = sVMediaItem.getType();
            String mediaSrcPath = sVMediaItem.getMediaSrcPath();
            String gamePlayAlgorithm = sVMediaItem.getGamePlayAlgorithm();
            if (gamePlayAlgorithm != null) {
                str = gamePlayAlgorithm;
            }
            arrayList.add(new MediaItem(materialId, targetStartTime, zIsMutable, alignMode, zIsSubVideo, zIsReverse, cartoonType, str, width, height, duration, source, sourceStartTime, cropScale, itemCrop, type, mediaSrcPath, sVMediaItem.getTargetEndTime(), sVMediaItem.getVolume(), sVMediaItem.getAiMatting()));
        }
        return arrayList;
    }

    public static final ArrayList<SVMediaItem> LIZIZ(List<MediaItem> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<SVMediaItem> arrayList = new ArrayList<>();
        for (MediaItem mediaItem : list) {
            ItemCrop itemCrop = mediaItem.o;
            arrayList.add(new SVMediaItem(mediaItem.a, mediaItem.b, mediaItem.c, mediaItem.d, mediaItem.e, mediaItem.f, mediaItem.g, mediaItem.i, mediaItem.j, mediaItem.k, mediaItem.l, mediaItem.f13791m, mediaItem.n, new SVItemCrop(itemCrop.a, itemCrop.b, itemCrop.c, itemCrop.d), mediaItem.p, mediaItem.q, mediaItem.h, mediaItem.r, mediaItem.s, 0));
        }
        return arrayList;
    }
}
