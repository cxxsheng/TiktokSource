package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Vrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815180Vrd {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://webview/", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview/", false, 2, null)) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detail/", false, 2, null)) {
                return "";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        return "H5";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r17, java.lang.String r18) {
        /*
            r2 = 0
            if (r17 == 0) goto L9f
            com.ss.android.ugc.aweme.feed.model.AwemeRiskModel r1 = r17.getAwemeRiskModel()
            if (r1 == 0) goto La0
            java.lang.String r6 = r1.getUrl()
            java.lang.String r2 = r1.getIconUrl()
            int r9 = r1.getType()
        L15:
            java.lang.String r5 = ""
            if (r17 == 0) goto L1f
            java.lang.String r11 = r17.getAid()
            if (r11 != 0) goto L20
        L1f:
            r11 = r5
        L20:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r10 = r0.getUid()
            if (r10 != 0) goto L2f
            r10 = r5
        L2f:
            if (r1 == 0) goto L37
            java.lang.String r8 = r1.getContent()
            if (r8 != 0) goto L38
        L37:
            r8 = r5
        L38:
            if (r2 == 0) goto L9c
            int r0 = r2.length()
            if (r0 == 0) goto L9c
            java.lang.String r7 = "prompt_label"
        L42:
            boolean r3 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r6)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.String r12 = "show_feed_warning_strip"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r11)
            java.lang.String r0 = "user_id"
            r4.appendParam(r0, r10)
            java.lang.String r0 = "warn_type"
            r4.appendParam(r0, r9)
            java.lang.String r0 = "strip_text"
            r4.appendParam(r0, r8)
            java.lang.String r0 = "strip_type"
            r4.appendParam(r0, r7)
            java.lang.String r0 = "is_href"
            r4.appendParam(r0, r3)
            java.lang.String r3 = LIZ(r6)
            java.lang.String r0 = "href_type"
            r4.appendParam(r0, r3)
            java.lang.String r0 = "time"
            r4.appendParam(r0, r1)
            java.lang.String r0 = "href_type_id"
            r4.appendParam(r0, r6)
            if (r18 == 0) goto L85
            r5 = r18
        L85:
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r5)
            java.util.Map r13 = r4.builder()
            java.lang.String r14 = "com.ss.android.ugc.aweme.feed.quick.helper.FeedReportWarnMobHelper"
            java.lang.String r15 = "com.ss.android.ugc.aweme.feed.quick.helper.FeedReportWarnMobHelper"
            java.lang.String r16 = "mobShowWarnStrip"
            java.lang.String r17 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V"
            java.lang.String r18 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r12, r13, r14, r15, r16, r17, r18)
            return
        L9c:
            java.lang.String r7 = "default_exclamation_mark"
            goto L42
        L9f:
            r1 = r2
        La0:
            r6 = r2
            r9 = -1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C815180Vrd.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
