package X;

import O.O;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;

/* renamed from: X.0L97, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L97 {
    public static int LIZJ(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        if (aweme != null && (interactStickerStructs = aweme.getInteractStickerStructs()) != null) {
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                if (interactStickerStruct.getType() == 15 || interactStickerStruct.getType() == 23) {
                    return LIZ(interactStickerStruct);
                }
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r8) {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "gimindfstistr5"
            java.lang.String r2 = "c.s.a.u.aw.f.ut.vid99"
            r7 = -1
            if (r8 == 0) goto Lc
            goto L66
        Lc:
            r6 = 0
            if (r8 == 0) goto L22
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r8.postShareInfo     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.imageIndex     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L22
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L22
            int r7 = r0.intValue()     // Catch: java.lang.Throwable -> L79
            return r7
        L22:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L79
            if (r8 == 0) goto L2e
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r8.postShareInfo     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.extra     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L30
        L2e:
            java.lang.String r0 = ""
        L30:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = "jumpUrl"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L79
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L78
            java.lang.String r0 = "image_album_index"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L49
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L49
            goto L54
        L49:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L79
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L79
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L79
        L54:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L5b
            r1 = r6
        L5b:
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L78
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r1)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L78
            goto L74
        L66:
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r8.videoShareInfo     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.imageIndex     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto Lc
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto Lc
        L74:
            int r7 = r0.intValue()     // Catch: java.lang.Throwable -> L79
        L78:
            return r7
        L79:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0L97.LIZ(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct):int");
    }

    public static void LIZIZ(int i, String str, String str2) {
        ToolsLogUtil.e(C530360KkJ.LIZIZ, O.C("postShareToStoryMobEvent invoked >> failStage : ", str, " , isSuccess : ", Integer.valueOf(i), ", enterFrom : ", str2));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", i);
        eventMapBuilderNewBuilder.appendParam("failStage", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_story_enter_edit_page_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.VideoShareToDailyHelper", "com.ss.android.ugc.aweme.feed.utils.VideoShareToDailyHelper$Companion", "postShareToStoryMobEvent", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
