package X;

import cn.everphoto.model.ReframeBoundingBox;
import cn.everphoto.model.SegmentInfo;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149770fuu {
    public static boolean LIZ = true;

    @JvmStatic
    public static final Pair<Integer, MediaItem> LIZIZ(List<MediaItem> mutableMediaList, MediaItem newItem) {
        Intrinsics.checkNotNullParameter(mutableMediaList, "mutableMediaList");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        Iterator<MediaItem> it = mutableMediaList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().a, newItem.a)) {
                if (i != -1) {
                    Pair<Integer, MediaItem> pair = TuplesKt.to(Integer.valueOf(i), mutableMediaList.get(i));
                    mutableMediaList.set(i, MediaItem.LIZ(mutableMediaList.get(i), 0L, null, newItem.l, newItem.f13791m, newItem.o, newItem.p, newItem.q, 927743));
                    return pair;
                }
                return null;
            }
            i++;
        }
        return null;
    }

    @JvmStatic
    public static final ArrayList<MediaItem> LIZ(List<SegmentInfo> list, List<MediaItem> list2) {
        Object next;
        String str;
        long startTime;
        if (list != null && list2 != null) {
            ArrayList<MediaItem> arrayList = new ArrayList<>(list2);
            Iterator<MediaItem> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                MediaItem next2 = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MediaItem mediaItem = next2;
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((SegmentInfo) next).getOptimizeInfo().getFragmentId(), mediaItem.a)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                SegmentInfo segmentInfo = (SegmentInfo) next;
                if (segmentInfo != null) {
                    MediaItem mediaItem2 = arrayList.get(i);
                    String resourcePath = segmentInfo.getMaterial().getResourcePath();
                    Intrinsics.checkNotNullExpressionValue(resourcePath, "getResourcePath(...)");
                    String resourcePath2 = segmentInfo.getMaterial().getResourcePath();
                    Intrinsics.checkNotNullExpressionValue(resourcePath2, "getResourcePath(...)");
                    if (segmentInfo.getMaterial().isVideo()) {
                        str = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str = UGCMonitor.TYPE_PHOTO;
                    }
                    if (segmentInfo.getMaterial().isVideo()) {
                        startTime = (long) segmentInfo.getOptimizeInfo().getStartTime();
                    } else {
                        startTime = 0;
                    }
                    ReframeBoundingBox clip = segmentInfo.getOptimizeInfo().getClip();
                    float f = 2;
                    arrayList.set(i, MediaItem.LIZ(mediaItem2, 0L, null, resourcePath2, startTime, new ItemCrop(clip.getCenterX() - (clip.getWidth() / f), clip.getCenterY() - (clip.getHeight() / f), clip.getCenterX() + (clip.getWidth() / f), clip.getCenterY() + (clip.getHeight() / f)), str, resourcePath, 927743));
                }
                i = i2;
            }
            return arrayList;
        }
        return new ArrayList<>();
    }
}
