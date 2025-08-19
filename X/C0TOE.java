package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.ugc.aweme.creative.ReportModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOE, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TOE {
    public static ReportModel LIZ(AwemeDraft draft) {
        String strLLIIZ;
        String strLJLL;
        String strLLIILII;
        String searchPublishTheme;
        String strLJJ;
        int iLJJIJIIJIL;
        PublishExternalModel publishExternalModelLLFZ;
        String activityMobContent;
        PublishExternalModel publishExternalModelLLFZ2;
        MagicReportData magicReportData;
        PublishExternalModel publishExternalModelLLFZ3;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLJIL = null;
        ReportModel reportModel = new ReportModel(null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, null, null, null, null, null, null, null, null);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLLIIZ = c750150TNyLJJJJI.LLIIZ();
        } else {
            strLLIIZ = null;
        }
        reportModel.setShootWay(strLLIIZ);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 != null) {
            strLJLL = c750150TNyLJJJJI2.LJLL();
        } else {
            strLJLL = null;
        }
        reportModel.setSelectedMethod(strLJLL);
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        if (c750150TNyLJJJJI3 != null) {
            strLLIILII = c750150TNyLJJJJI3.LLIILII();
        } else {
            strLLIILII = null;
        }
        reportModel.setShootEnterFrom(strLLIILII);
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        if (c750150TNyLJJJJI4 != null && (publishExternalModelLLFZ3 = c750150TNyLJJJJI4.LLFZ()) != null) {
            searchPublishTheme = publishExternalModelLLFZ3.getSearchPublishTheme();
        } else {
            searchPublishTheme = null;
        }
        reportModel.setSearchClueId(searchPublishTheme);
        C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
        if (c750150TNyLJJJJI5 != null && (publishExternalModelLLFZ2 = c750150TNyLJJJJI5.LLFZ()) != null && (magicReportData = publishExternalModelLLFZ2.getMagicReportData()) != null) {
            com.ss.ugc.aweme.creative.MagicReportData magicReportData2 = new com.ss.ugc.aweme.creative.MagicReportData(null, null, null);
            magicReportData2.setMagicCompid(magicReportData.getMagicCompid());
            magicReportData2.setMagicActivityid(magicReportData.getMagicActivityId());
            magicReportData2.setMagicSource(magicReportData.getMagicSource());
            reportModel.setMagic3(magicReportData2);
        }
        C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
        if (c750150TNyLJJJJI6 != null && (publishExternalModelLLFZ = c750150TNyLJJJJI6.LLFZ()) != null && (activityMobContent = publishExternalModelLLFZ.getActivityMobContent()) != null) {
            reportModel.setActivityMobJson(activityMobContent);
        }
        C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
        if (c750150TNyLJJJJI7 != null) {
            strLJJ = c750150TNyLJJJJI7.LJJ();
        } else {
            strLJJ = null;
        }
        reportModel.setContentType(strLJJ);
        C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
        if (c750150TNyLJJJJI8 != null) {
            strLJIL = c750150TNyLJJJJI8.LJIL();
        }
        reportModel.setContentSource(strLJIL);
        C750150TNy c750150TNyLJJJJI9 = draft.LJJJJI();
        if (c750150TNyLJJJJI9 != null) {
            iLJJIJIIJIL = c750150TNyLJJJJI9.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        reportModel.setDraftId(iLJJIJIIJIL);
        return reportModel;
    }
}
