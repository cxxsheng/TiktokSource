package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKW {
    public static final CreationData LIZ(Intent intent, InfiniComposer infiniComposer) {
        String prePage;
        String stringExtra;
        Serializable serializableExtra;
        RecordPerfData recordPerfData;
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        long jCurrentTimeMillis = System.currentTimeMillis();
        CreationData creationData = new CreationData();
        creationData.setRestoreType(0);
        InfiniProjectData editorData = creationData.getEditorData();
        if (intent == null || (recordPerfData = (RecordPerfData) intent.getParcelableExtra("extra_record_perf_data")) == null || (prePage = recordPerfData.getPrePage()) == null) {
            prePage = "album";
        }
        editorData.setEditorPrePage(prePage);
        Iterator<T> it = C2268221DjV.LIZ().LJJIIJ().LJIJ(creationData).iterator();
        while (it.hasNext()) {
            ((InterfaceC545290LKa) it.next()).LIZ(intent, infiniComposer);
        }
        EditReportModel editReportModel = creationData.getEditReportModel();
        VideoQualityParams videoQualityParams = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("today_in_past");
        } else {
            stringExtra = null;
        }
        editReportModel.setTodayInPast(stringExtra);
        creationData.getEditReportModel().setContentSource("upload");
        EditReportModel editReportModel2 = creationData.getEditReportModel();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("infini_video_quality_params");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof VideoQualityParams) {
            videoQualityParams = (VideoQualityParams) serializableExtra;
        }
        editReportModel2.setVideoQualityParams(videoQualityParams);
        creationData.getEditorData().getTimeStamp().recordLaunchTime(infiniComposer.getFirstFrameStartTime(), jCurrentTimeMillis, System.currentTimeMillis());
        return creationData;
    }
}
