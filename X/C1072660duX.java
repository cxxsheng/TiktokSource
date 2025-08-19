package X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.0duX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072660duX {
    public static final boolean LIZ(float f, Collection<Float> collection) {
        boolean z = false;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Math.abs(((Number) it.next()).floatValue() - f) < 0.001f) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r5, com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.Float r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) throws org.json.JSONException {
        /*
            java.lang.String r3 = "change_speed_mode"
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r0 = "enter_from"
            r4.put(r0, r9)
            r2 = 0
            if (r6 == 0) goto La2
            java.lang.String r1 = r6.getAid()
        L13:
            java.lang.String r0 = "group_id"
            r4.put(r0, r1)
            if (r6 == 0) goto La0
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getAuthor()
            if (r0 == 0) goto La0
            java.lang.String r1 = r0.getUid()
        L24:
            java.lang.String r0 = "author_id"
            r4.put(r0, r1)
            java.lang.String r0 = "enter_method"
            r4.put(r0, r8)
            java.lang.String r0 = "watch_type"
            r4.put(r0, r10)
            if (r7 == 0) goto L9e
            java.lang.String r1 = r7.toString()
        L39:
            java.lang.String r0 = "to_status"
            r4.put(r0, r1)
            java.lang.String r1 = "speed_method"
            java.lang.String r0 = "click"
            r4.put(r1, r0)
            java.lang.String r1 = "speed_position"
            java.lang.String r0 = "long_press_panel"
            r4.put(r1, r0)
            if (r6 == 0) goto L56
            int r0 = r6.getAwemeType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L56:
            java.lang.String r0 = "aweme_type"
            r4.put(r0, r2)
            if (r6 == 0) goto L9c
            boolean r1 = r6.isStory()
            r0 = 1
            if (r1 != r0) goto L9c
        L64:
            java.lang.String r2 = ""
            if (r0 == 0) goto L9a
            java.lang.String r1 = "fast_video"
        L6a:
            java.lang.String r0 = "fast_type"
            r4.put(r0, r1)
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            X.0tR7 r0 = r0.getSpeedService()
            java.lang.String r1 = r0.LJIIJ(r6, r9)
            if (r1 == 0) goto L80
            java.lang.String r0 = "ad_type"
            r4.put(r0, r1)
        L80:
            X.0duY r0 = new X.0duY
            if (r9 != 0) goto L85
            r9 = r2
        L85:
            r0.<init>(r5, r9)
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.String r6 = "com.ss.android.ugc.aweme.feed.ui.masklayer2.SpeedPlayManagerKt"
            java.lang.String r7 = "com.ss.android.ugc.aweme.feed.ui.masklayer2.SpeedPlayManagerKt"
            java.lang.String r8 = "mobChangeSpeedModeExtend"
            java.lang.String r9 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V"
            java.lang.String r10 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.LJI(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L9a:
            r1 = r2
            goto L6a
        L9c:
            r0 = 0
            goto L64
        L9e:
            r1 = r2
            goto L39
        La0:
            r1 = r2
            goto L24
        La2:
            r1 = r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1072660duX.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Float, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
