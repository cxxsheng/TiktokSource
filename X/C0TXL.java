package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TXL, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXL {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final String LIZJ(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1731750228:
                    if (str.equals("single_song")) {
                        return "single_song";
                    }
                    break;
                case -1354431870:
                    if (str.equals("aweme_edit")) {
                        return "aweme_to_lv";
                    }
                    break;
                case -1109843021:
                    if (str.equals("launch")) {
                        return "auto";
                    }
                    break;
                case -780236168:
                    if (str.equals("music_list")) {
                        return "aweme_music_list";
                    }
                    break;
                case -100571918:
                    if (str.equals("aweme_template")) {
                        return "aweme_same_style";
                    }
                    break;
                case 106069776:
                    if (str.equals("other")) {
                        return "other_app";
                    }
                    break;
            }
        }
        return "";
    }

    public static final String LIZIZ(String str, String str2) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        if (str == null || (jsonElement = GsonProtectorUtils.parse(new JsonParser(), str).getAsJsonObject().get("data")) == null || jsonElement.isJsonNull() || (jsonElement2 = jsonElement.getAsJsonObject().get(str2)) == null || jsonElement2.isJsonNull()) {
            return null;
        }
        String asString = jsonElement2.getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) asString, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            return null;
        }
        return jsonElement2.getAsString();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[LOOP:0: B:31:0x0079->B:33:0x007f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(X.C0S1H r9, java.util.List<? extends com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment> r10) {
        /*
            java.lang.String r0 = "segments"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8 = 0
            if (r9 == 0) goto L2d
            java.lang.String r0 = "com.apple.quicktime.artwork"
            java.lang.String r7 = r9.LJIIJ(r0)
        Le:
            r2 = 1
            if (r7 == 0) goto L17
            int r0 = r7.length()
            if (r0 != 0) goto L1f
        L17:
            if (r9 == 0) goto L2b
            java.lang.String r0 = "LvMetaInfo"
            java.lang.String r7 = r9.LJIIJ(r0)
        L1f:
            X.0wDM r1 = X.C1776250wDM.LIZIZ
            java.lang.String r0 = "fillDescription "
            java.lang.String r0 = O.O.C(r0, r7)
            X.C1G59.LJIILIIL(r1, r0)
            goto L2f
        L2b:
            r7 = r8
            goto L1f
        L2d:
            r7 = r8
            goto Le
        L2f:
            int r0 = r10.size()     // Catch: java.lang.Exception -> L5f
            if (r0 != r2) goto L5c
            java.lang.String r0 = "musicId"
            java.lang.String r1 = LIZIZ(r7, r0)     // Catch: java.lang.Exception -> L5f
            java.lang.String r0 = "launchMode"
            java.lang.String r0 = LIZIZ(r7, r0)     // Catch: java.lang.Exception -> L63
            java.lang.String r6 = LIZJ(r0)     // Catch: java.lang.Exception -> L63
            java.lang.String r0 = "editType"
            java.lang.String r8 = LIZIZ(r7, r0)     // Catch: java.lang.Exception -> L58
            java.lang.String r0 = "template_edit"
            boolean r0 = android.text.TextUtils.equals(r8, r0)     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L55
            java.lang.String r8 = "same_style"
        L55:
            r0 = r8
            r8 = r1
            goto L75
        L58:
            r5 = move-exception
            r0 = r8
            r8 = r1
            goto L67
        L5c:
            r0 = r8
            r6 = r8
            goto L75
        L5f:
            r5 = move-exception
            r0 = r8
            r6 = r8
            goto L67
        L63:
            r5 = move-exception
            r6 = r8
            r8 = r1
            r0 = r6
        L67:
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r2 = "c.s.a.u.aw.sho.cut2.vec6"
            java.lang.String r1 = "fil1des3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r1, r4, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
        L75:
            java.util.Iterator r2 = r10.iterator()
        L79:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L8e
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r1 = (com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment) r1
            r1.x = r7
            r1.y = r8
            r1.z = r6
            r1.A = r0
            goto L79
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TXL.LIZ(X.0S1H, java.util.List):void");
    }
}
