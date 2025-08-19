package X;

import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.11aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19571511aw {
    public static final C19571511aw LIZ = new C19571511aw();

    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.downloadad.api.download.AdDownloadModel LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r31, boolean r32, java.lang.String r33) {
        /*
            r30 = this;
            r14 = 0
            if (r31 != 0) goto L4
            return r14
        L4:
            r7 = 0
            java.lang.Long r0 = r31.getCreativeId()     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L11
            long r5 = r0.longValue()     // Catch: java.lang.Exception -> L26
            goto L13
        L11:
            r5 = 0
        L13:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r31.getClickTrackUrlList()     // Catch: java.lang.Exception -> L24
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r31.getClickTrackUrlList()     // Catch: java.lang.Exception -> L24
            if (r0 == 0) goto L34
            java.util.List r22 = r0.getUrlList()     // Catch: java.lang.Exception -> L24
            goto L36
        L24:
            r4 = move-exception
            goto L29
        L26:
            r4 = move-exception
            r5 = 0
        L29:
            java.lang.String r3 = "c.s.a.u.aw.ad.do.fac.dow11"
            java.lang.String r2 = "cdowmod"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L34:
            r22 = r14
        L36:
            java.lang.String r9 = r31.getOpenUrl()
            if (r32 == 0) goto L79
            r3 = 2
            java.lang.String r2 = "__back_url__"
            r12 = 0
            if (r9 == 0) goto L79
            boolean r0 = kotlin.text.StringsKt.contains$default(r9, r2, r12, r3, r14)
            if (r0 == 0) goto L79
            java.lang.String r0 = X.InterfaceC1553840qQd.LIZ
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r1 = r0.buildUpon()
            r4 = r33
            if (r4 == 0) goto L5b
            java.lang.String r0 = "tag"
            r1.appendQueryParameter(r0, r4)
        L5b:
            if (r9 != 0) goto L5f
            java.lang.String r9 = ""
        L5f:
            java.lang.String r1 = r1.toString()
            boolean r0 = kotlin.text.StringsKt.contains$default(r9, r2, r12, r3, r14)
            if (r0 == 0) goto L79
            java.lang.String r10 = "__back_url__"
            java.lang.String r11 = android.net.Uri.encode(r1)
            java.lang.String r0 = "encode(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
            r13 = 4
            java.lang.String r9 = kotlin.text.StringsKt.replace$default(r9, r10, r11, r12, r13, r14)
        L79:
            java.lang.Long r0 = r31.getGroupId()
            if (r0 == 0) goto L83
            long r7 = r0.longValue()
        L83:
            java.lang.String r10 = r31.getLogExtra()
            java.lang.String r14 = r31.getPackageName()
            java.lang.String r11 = r31.getDownloadUrl()
            java.lang.String r15 = r31.getAppName()
            java.lang.String r16 = r31.getAppIcon()
            com.ss.android.download.api.model.DeepLink r13 = new com.ss.android.download.api.model.DeepLink
            java.lang.String r1 = r31.getWebUrl()
            java.lang.String r0 = r31.getWebTitle()
            r13.<init>(r9, r1, r0)
            java.lang.String r12 = r31.getQuickAppUrl()
            r9 = 0
            r17 = 0
            r24 = 0
            r29 = 2063364(0x1f7c04, float:2.891389E-39)
            r4 = r30
            r18 = r9
            r19 = r9
            r20 = r17
            r21 = r17
            r23 = r17
            r26 = r17
            r27 = r17
            r28 = r9
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = LIZIZ(r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19571511aw.LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd, boolean, java.lang.String):com.ss.android.downloadad.api.download.AdDownloadModel");
    }

    public final AdDownloadModel LIZJ(InterfaceC19571411av params, String str, String str2, String str3, JSONObject jSONObject) {
        long jLongValue;
        Long longOrNull;
        String downloadUrl = str;
        JSONObject extra = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        String cid = params.getCid();
        long jLongValue2 = 0;
        if (cid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(cid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getGroupId());
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        }
        boolean zIsAd = params.isAd();
        String logExtra = params.getLogExtra();
        if (downloadUrl == null) {
            downloadUrl = params.getDownloadUrl();
        }
        String appQuickAppUrl = params.getAppQuickAppUrl();
        DeepLink adDeepLink = params.getAdDeepLink();
        String downloadAppPackageName = params.getDownloadAppPackageName();
        String downloadAppName = params.getDownloadAppName();
        String downloadAppIcon = params.getDownloadAppIcon();
        String downloadAppVersion = params.getDownloadAppVersion();
        boolean autoInstall = params.getAutoInstall();
        int modelType = params.getModelType();
        LinkedList<String> clickTrackUrlList = params.getClickTrackUrlList();
        if (extra == null) {
            extra = params.getExtra();
        }
        return LIZIZ(this, jLongValue, jLongValue2, zIsAd, logExtra, downloadUrl, appQuickAppUrl, adDeepLink, downloadAppPackageName, downloadAppName, downloadAppIcon, downloadAppVersion, autoInstall, modelType, str3, str2, clickTrackUrlList, extra, 0L, params.getDownloadToast(), params.getSourceAvatar(), params.isStarMapLink(), 131072);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0188  */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.downloadad.api.download.AdDownloadModel LIZIZ(X.C19571511aw r26, long r27, long r29, boolean r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, com.ss.android.download.api.model.DeepLink r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, boolean r40, int r41, java.lang.String r42, java.lang.String r43, java.util.List r44, org.json.JSONObject r45, long r46, java.lang.String r48, java.lang.String r49, boolean r50, int r51) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19571511aw.LIZIZ(X.11aw, long, long, boolean, java.lang.String, java.lang.String, java.lang.String, com.ss.android.download.api.model.DeepLink, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, int, java.lang.String, java.lang.String, java.util.List, org.json.JSONObject, long, java.lang.String, java.lang.String, boolean, int):com.ss.android.downloadad.api.download.AdDownloadModel");
    }
}
