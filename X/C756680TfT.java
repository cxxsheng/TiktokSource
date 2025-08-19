package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniEditLiveUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756680TfT {
    public static void LIZ(C756680TfT c756680TfT, CreationData creationData, InterfaceC756950Tfu infiniProject, C0SG4 dataDiffService) {
        boolean z;
        String coverUrl;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        Intrinsics.checkNotNullParameter(dataDiffService, "dataDiffService");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0TJ7 c0tj7 = C0TJ7.LIZIZ;
        C1G59.LJIILJJIL(c0tj7, "store", "start start");
        creationData.setEditorData(infiniProject.LIZ(false));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end :");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        C1G59.LJIILJJIL(c0tj7, "store", StringBuilderCache.release(sb));
        for (InterfaceC741680SwN interfaceC741680SwN : infiniProject.LJJIJLIJ()) {
            InfiniPackData data = interfaceC741680SwN.getData();
            InfiniEditStateData editedData = data.getEditedData();
            DataDiff$Stage dataDiff$Stage = DataDiff$Stage.INIT;
            editedData.setHasEditedFromStage(dataDiffService.LIZIZ(data, dataDiff$Stage, C725290SQi.LIZIZ));
            if (EditorNextStepOpt.LIZ().getEditorDiffOpt()) {
                if (CreationReviewerExtKt.i(creationData) && data.getEditedData().getHasEditedFromStage()) {
                    data.getEditedData().setHasMusicEditedFromStage(dataDiffService.LIZIZ(data, dataDiff$Stage, new AbstractC756710TfW() { // from class: X.0TfU
                        {
                            SetsKt__SetsKt.hashSetOf(4);
                        }
                    }));
                    data.getEditedData().setHasSkipEditedFromStage(dataDiffService.LIZIZ(data, dataDiff$Stage, new AbstractC756710TfW() { // from class: X.0TfV
                        {
                            SetsKt__SetsKt.hashSetOf(100, 2, 3, 5, 201, 6, 202, 7, 8, 9, 203);
                        }
                    }));
                } else {
                    data.getEditedData().setHasMusicEditedFromStage(false);
                    data.getEditedData().setHasSkipEditedFromStage(false);
                }
            } else {
                data.getEditedData().setHasMusicEditedFromStage(dataDiffService.LIZIZ(data, dataDiff$Stage, new AbstractC756710TfW() { // from class: X.0TfU
                    {
                        SetsKt__SetsKt.hashSetOf(4);
                    }
                }));
                data.getEditedData().setHasSkipEditedFromStage(dataDiffService.LIZIZ(data, dataDiff$Stage, new AbstractC756710TfW() { // from class: X.0TfV
                    {
                        SetsKt__SetsKt.hashSetOf(100, 2, 3, 5, 201, 6, 202, 7, 8, 9, 203);
                    }
                }));
            }
            String coverUrl2 = data.getCoverUrl();
            boolean z2 = true;
            if (coverUrl2 != null && coverUrl2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String draftDirFilePath = null;
            if (z && CreationReviewerExtKt.LLLJ(creationData) && !InfiniPackDataReviewerExtKt.LJIJJ(data)) {
                if (!dataDiffService.LIZIZ(data, dataDiff$Stage, C725310SQk.LIZIZ)) {
                    Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) data.getOriginDataList());
                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) objFirst;
                    if (infiniClipOriginalData.getType() != InfiniResourceMode.IMAGE || infiniClipOriginalData.getOriginRotation() != 0) {
                        z2 = false;
                    }
                    if (!Boolean.valueOf(z2).booleanValue()) {
                        objFirst = null;
                    }
                    InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) objFirst;
                    if (infiniClipOriginalData2 != null) {
                        draftDirFilePath = infiniClipOriginalData2.getDraftDirFilePath();
                    }
                    data.setCoverUrl(draftDirFilePath);
                }
            } else {
                data.getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(dataDiffService.LIZIZ(data, DataDiff$Stage.LATEST_STEP_INTO_PUBLISH_PAGE, C725310SQk.LIZIZ));
                if (data.getEditedData().getEditTwiceWhenBackToEditPageFromPublishPage() && !InfiniEditLiveUtilsKt.LIZJ(data)) {
                    data.setCoverUrl(null);
                }
                if (C760580Tll.LJII(interfaceC741680SwN) && (coverUrl = data.getCoverUrl()) != null && StringsKt__StringsKt.contains$default((CharSequence) coverUrl, (CharSequence) "infini_preview", false, 2, (Object) null)) {
                    data.setCoverUrl(null);
                }
            }
            dataDiffService.LIZ(interfaceC741680SwN.getData(), DataDiff$Stage.LATEST_STEP_INTO_PUBLISH_PAGE);
        }
        C0TJ7 c0tj72 = C0TJ7.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("diff end: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        C1G59.LJIILJJIL(c0tj72, "diff", StringBuilderCache.release(sb2));
    }
}
