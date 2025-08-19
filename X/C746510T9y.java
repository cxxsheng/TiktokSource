package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;

/* renamed from: X.0T9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746510T9y {
    public static final UploadAuthKeyConfig LIZ;
    public static boolean LIZIZ;

    static {
        UploadAuthKeyConfig uploadAuthKeyConfig;
        String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
        if (TextUtils.isEmpty(sdkV4AuthKey)) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "HDVideoStrategy -> sdkV4AuthKey from AvSettings is empty");
            sdkV4AuthKey = C1382910lyw.LIZ();
        }
        if (TextUtils.isEmpty(sdkV4AuthKey)) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "HDVideoStrategy -> sdkV4AuthKey from AuthKeyCenter is empty");
        } else {
            try {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "HDVideoStrategy -> do-gson-converting");
                uploadAuthKeyConfig = (UploadAuthKeyConfig) CreativeNetworkFactory.LIZLLL().fromJson(sdkV4AuthKey, UploadAuthKeyConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.hdv", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIILIIL(C0GHI.LIZIZ, "HDVideoStrategy -> gson-converting failed");
            }
            LIZ = uploadAuthKeyConfig;
        }
        uploadAuthKeyConfig = null;
        LIZ = uploadAuthKeyConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r1 = "enable_hd_strategy"
            r2 = 1
            r0 = 0
            int r1 = r4.getIntValue(r2, r1, r3, r0)
            if (r1 == r2) goto L27
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 == r0) goto L1f
            r0 = 4
            if (r1 == r0) goto L1f
        L1e:
            r2 = 0
        L1f:
            X.C746510T9y.LIZIZ = r2
            return r2
        L22:
            boolean r2 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLJLLIL(r5)
            goto L1f
        L27:
            com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r0 = X.C746510T9y.LIZ
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig r0 = r0.b
            if (r0 == 0) goto L1e
            int r0 = r0.u
            if (r0 != r2) goto L1e
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C746510T9y.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r7) {
        /*
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r1 = "enable_hd_strategy"
            r5 = 1
            r0 = 0
            int r1 = r3.getIntValue(r5, r1, r2, r0)
            if (r1 == r5) goto L7f
            r0 = 2
            if (r1 == r0) goto L39
            r0 = 3
            if (r1 == r0) goto L36
            r0 = 4
            if (r1 != r0) goto L93
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r0 = r7.uploadSpeedInfo
            if (r0 == 0) goto L8c
            long r0 = r0.getSpeed()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L8c
            long r3 = r0.longValue()
            r1 = 300(0x12c, double:1.48E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L93
        L36:
            X.C746510T9y.LIZIZ = r5
            return r5
        L39:
            java.lang.String r0 = r7.getUploadProductName()
            java.lang.String r6 = "lv"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L36
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Exception -> L72
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel r0 = r7.getShareModel()     // Catch: java.lang.Exception -> L72
            java.lang.String r0 = r0.getSourceInfo()     // Catch: java.lang.Exception -> L72
            r4.<init>(r0)     // Catch: java.lang.Exception -> L72
            int r3 = r4.length()     // Catch: java.lang.Exception -> L72
            r2 = 0
        L57:
            if (r2 >= r3) goto L93
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r4, r2)     // Catch: java.lang.Exception -> L72
            java.lang.String r0 = "data"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L72
            java.lang.String r0 = "faceu_product"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Exception -> L72
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)     // Catch: java.lang.Exception -> L72
            if (r0 != 0) goto L36
            int r2 = r2 + 1
            goto L57
        L72:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.pu.hdv"
            java.lang.String r0 = "iscap6cut"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L93
        L7f:
            com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r0 = X.C746510T9y.LIZ
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig r0 = r0.b
            if (r0 == 0) goto L93
            int r0 = r0.u
            if (r0 != r5) goto L93
            goto L36
        L8c:
            X.0GHI r1 = X.C0GHI.LIZIZ
            java.lang.String r0 = "HDVideoStrategy -> edit page speed test failed"
            X.C1G59.LJIILIIL(r1, r0)
        L93:
            r5 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C746510T9y.LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):boolean");
    }
}
