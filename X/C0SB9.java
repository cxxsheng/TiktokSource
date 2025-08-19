package X;

import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SB9, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SB9 {
    public static final /* synthetic */ int LIZ = 0;

    public static EditPreviewInfo LIZ(boolean z, Workspace workspace, List videoSegment, long[] targetBoundary) {
        Object next;
        int i;
        Object next2;
        int i2;
        int iLJFF;
        VideoCutInfo videoCutInfo;
        VideoCutInfo videoCutInfo2;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        Intrinsics.checkNotNullParameter(targetBoundary, "targetBoundary");
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator it = videoSegment.iterator();
            Object next3 = null;
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    int i3 = ((VideoSegment) next).h;
                    do {
                        Object next4 = it.next();
                        int i4 = ((VideoSegment) next4).h;
                        if (i3 < i4) {
                            next = next4;
                            i3 = i4;
                        }
                    } while (it.hasNext());
                }
            }
            VideoSegment videoSegment2 = (VideoSegment) next;
            if (videoSegment2 != null) {
                i = videoSegment2.h;
            } else {
                i = 0;
            }
            C697720RIh.LIZ(1, "video_height", Integer.valueOf(i));
            Iterator it2 = videoSegment.iterator();
            if (!it2.hasNext()) {
                next2 = null;
            } else {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int i5 = ((VideoSegment) next2).g;
                    do {
                        Object next5 = it2.next();
                        int i6 = ((VideoSegment) next5).g;
                        if (i5 < i6) {
                            next2 = next5;
                            i5 = i6;
                        }
                    } while (it2.hasNext());
                }
            }
            VideoSegment videoSegment3 = (VideoSegment) next2;
            if (videoSegment3 != null) {
                i2 = videoSegment3.g;
            } else {
                i2 = 0;
            }
            C697720RIh.LIZ(1, "video_width", Integer.valueOf(i2));
            Iterator it3 = videoSegment.iterator();
            if (it3.hasNext()) {
                next3 = it3.next();
                if (it3.hasNext()) {
                    int iLJFF2 = ((VideoSegment) next3).LJFF();
                    do {
                        Object next6 = it3.next();
                        int iLJFF3 = ((VideoSegment) next6).LJFF();
                        if (iLJFF2 < iLJFF3) {
                            next3 = next6;
                            iLJFF2 = iLJFF3;
                        }
                    } while (it3.hasNext());
                }
            }
            VideoSegment videoSegment4 = (VideoSegment) next3;
            if (videoSegment4 != null) {
                iLJFF = videoSegment4.LJFF();
            } else {
                iLJFF = 0;
            }
            C697720RIh.LIZ(1, "video_fps", Integer.valueOf(iLJFF));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoSegment, 10));
            Iterator it4 = videoSegment.iterator();
            while (it4.hasNext()) {
                arrayList2.add(EditPageModelExtension.LJIIIIZZ((VideoSegment) it4.next()));
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
            long j = targetBoundary[0];
            long j2 = targetBoundary[1];
            if (j >= 0 && (videoCutInfo2 = ((EditVideoSegment) arrayList.get(0)).getVideoCutInfo()) != null) {
                arrayList.set(0, EditVideoSegment.copy$default((EditVideoSegment) arrayList.get(0), null, null, null, new VideoCutInfo(videoCutInfo2.getStart() + j, videoCutInfo2.getEnd(), videoCutInfo2.getSpeed(), videoCutInfo2.getRotate()), 7, null));
            }
            if (j2 >= 0 && (videoCutInfo = ((EditVideoSegment) arrayList.get(arrayList.size() - 1)).getVideoCutInfo()) != null) {
                arrayList.set(arrayList.size() - 1, EditVideoSegment.copy$default((EditVideoSegment) arrayList.get(arrayList.size() - 1), null, null, null, new VideoCutInfo(videoCutInfo.getStart(), videoCutInfo.getEnd() - j2, videoCutInfo.getSpeed(), videoCutInfo.getRotate()), 7, null));
            }
            return new C701980RYr(C2268221DjV.LIZ().LJIJJ().getVideoWidth(), C2268221DjV.LIZ().LJIJJ().getVideoHeight(), 12).LIZ(arrayList);
        }
        C701970RYq c701970RYq = new C701970RYq(0, 0, 15);
        String path = workspace.sv().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return c701970RYq.LIZ(new EditVideoSegment(path, workspace.M4().getPath(), EditPageModelExtension.LJIIL(workspace.sv().getPath())));
    }
}
