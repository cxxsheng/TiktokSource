package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS23S0310000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SA6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SA6 {
    public static final /* synthetic */ int LIZ = 0;

    public static EventJsonBuilder LIZIZ(Function0 getAllVideoSegmentList) {
        Intrinsics.checkNotNullParameter(getAllVideoSegmentList, "getAllVideoSegmentList");
        Iterable iterable = (Iterable) getAllVideoSegmentList.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!((VideoSegment) obj).j) {
                arrayList.add(obj);
            }
        }
        int i = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((VideoSegment) it.next()).B && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return LIZ(arrayList.size() - i, i);
    }

    public static EventJsonBuilder LIZ(int i, int i2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("video_cnt", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("pic_cnt", Integer.valueOf(i2));
        return eventJsonBuilderNewBuilder;
    }

    public static EventJsonBuilder LJ(String contentType, String mixType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(mixType, "mixType");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("content_type", contentType);
        eventJsonBuilderNewBuilder.addValuePair("mix_type", mixType);
        return eventJsonBuilderNewBuilder;
    }

    public static void LJFF(VideoPublishEditModel videoPublishEditModel, boolean z) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS87S0110000_17(videoPublishEditModel, z, 27));
    }

    public static EventJsonBuilder LIZLLL(VideoPublishEditModel videoPublishEditModel, Function0 getAllVideoSegmentList) {
        int i;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(getAllVideoSegmentList, "getAllVideoSegmentList");
        Iterable iterable = (Iterable) getAllVideoSegmentList.invoke();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ ((VideoSegment) next).j) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() <= 1) {
            i = 0;
        }
        return LIZJ(videoPublishEditModel, i, "clip_edit_page");
    }

    public static void LJI(VideoPublishEditModel videoPublishEditModel, Function0 getAllVideoSegmentList, Function0 getContentType) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(getAllVideoSegmentList, "getAllVideoSegmentList");
        Intrinsics.checkNotNullParameter(getContentType, "getContentType");
        CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS23S0310000_17(videoPublishEditModel, (VideoPublishEditModel) getAllVideoSegmentList, (Function0<? extends List<? extends VideoSegment>>) getContentType, (Function0<String>) false, true));
    }

    public static EventJsonBuilder LIZJ(VideoPublishEditModel videoPublishEditModel, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        eventJsonBuilderNewBuilder.addValuePair("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        eventJsonBuilderNewBuilder.addValuePair("enter_from", enterFrom);
        eventJsonBuilderNewBuilder.addValuePair("content_source", VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel));
        eventJsonBuilderNewBuilder.addValuePair("is_multi_content", Integer.valueOf(i));
        return eventJsonBuilderNewBuilder;
    }
}
