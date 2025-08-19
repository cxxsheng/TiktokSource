package X;

import O.O;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TM1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TM1 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        String str2;
        if (Build.MODEL.equals(FileMetaInfoQueryManager.LIZ(str, "Model"))) {
            str2 = "system_camera";
        } else {
            str2 = "other";
        }
        String strLIZ = FileMetaInfoQueryManager.LIZ(str, "UserComment");
        if (strLIZ != null) {
            try {
                String strOptString = new JSONObject(strLIZ).optString("data");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    String strOptString2 = new JSONObject(strOptString).optString("product");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return strOptString2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.anc33", "gimori", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, O.C("UploadInfoHelper getImageOrigin parse userComment error: ", str));
            }
        }
        return str2;
    }

    public static String LIZJ(String str) {
        boolean z;
        HashMap<String, String> metaData = TEVideoUtils.getMetaData(str);
        boolean z2 = false;
        if (metaData != null && !metaData.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "other";
        }
        if (metaData.containsKey("com.android.information")) {
            return "aweme";
        }
        String str2 = metaData.get("LvMetaInfo");
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        }
        if (z2) {
            str2 = metaData.get("com.apple.quicktime.artwork");
        }
        if (str2 != null) {
            try {
                String strOptString = new JSONObject(str2).optString("data");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    String strOptString2 = new JSONObject(strOptString).optString("product");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return strOptString2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.anc33", "gviori", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, O.C("UploadInfoHelper getImageOrigin parse userComment error: ", str));
            }
        }
        return "other";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C765490Ttg LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r15) {
        /*
            java.lang.String r0 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r2 = r15 instanceof com.ss.android.ugc.aweme.shortvideo.ShortVideoContext
            java.lang.String r1 = ""
            if (r2 != 0) goto Led
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r15.getEditReportModel()
            java.lang.String r3 = r0.getContentSource()
            java.lang.String r0 = "upload"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Led
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r15.getEditorData()
            java.util.List r0 = r0.getPackData()
            kotlin.sequences.Sequence r3 = kotlin.collections.CollectionsKt.asSequence(r0)
            r0 = 154(0x9a, float:2.16E-43)
            kotlin.jvm.internal.AFLambdaS375S0000000_18 r0 = kotlin.jvm.internal.AFLambdaS375S0000000_18.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS375S0000000_18 r0 = (kotlin.jvm.internal.AFLambdaS375S0000000_18) r0
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.map(r3, r0)
            java.lang.String r4 = ","
            r5 = 0
            r7 = 0
            r10 = 62
            r6 = r5
            r8 = r5
            r9 = r5
            r11 = r5
            java.lang.String r4 = kotlin.sequences.SequencesKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L45:
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.out.AVExternalServiceImpl.LIZ()
            com.ss.android.ugc.aweme.services.external.IInfoService r0 = r0.infoService()
            com.ss.android.ugc.aweme.common.ShareContext r0 = r0.shareContextInfo(r15)
            if (r0 == 0) goto L57
            java.lang.String r3 = r0.mClientKey
            if (r3 != 0) goto L58
        L57:
            r3 = r1
        L58:
            if (r2 == 0) goto L72
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r15 = (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext) r15
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r15.getEditReportModel()
            com.ss.ugc.aweme.creative.CreationModel r0 = r0.getCreationModel()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getAnchorPublishAlllistBizMap()
            if (r0 != 0) goto L87
        L6c:
            X.0Ttg r0 = new X.0Ttg
            r0.<init>(r3, r4, r1)
            return r0
        L72:
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r15.getEditReportModel()
            com.ss.ugc.aweme.creative.CreationModel r0 = r0.getCreationModel()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getAnchorPublishAlllistBizMap()
            if (r0 != 0) goto L87
            goto L6c
        L87:
            r1 = r0
            goto L6c
        L89:
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            if (r0 == 0) goto Led
            r3 = r15
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r3 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r3
            boolean r0 = r3.isUploadVideo()
            if (r0 == 0) goto Led
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo> r0 = r3.importInfoList
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
            if (r0 != 0) goto Led
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo> r3 = r3.importInfoList
            if (r3 == 0) goto Led
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r3.iterator()
        Lb1:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo r4 = (com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo) r4
            java.lang.String r3 = r4.getReallyImportPath()
            r0 = 1
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJ(r3, r0)
            if (r0 == 0) goto Ld4
            java.lang.String r0 = r4.getReallyImportPath()
            java.lang.String r0 = LIZIZ(r0)
        Ld0:
            r6.add(r0)
            goto Lb1
        Ld4:
            java.lang.String r0 = r4.getReallyImportPath()
            java.lang.String r0 = LIZJ(r0)
            goto Ld0
        Ldd:
            java.lang.String r7 = ","
            r8 = 0
            r10 = 0
            r13 = 62
            r9 = r8
            r11 = r8
            r12 = r8
            r14 = r8
            java.lang.String r4 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r4 != 0) goto L45
        Led:
            r4 = r1
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TM1.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):X.0Ttg");
    }
}
