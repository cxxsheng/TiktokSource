package X;

/* renamed from: X.0Adw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271610Adw {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r11) {
        /*
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r11)
            if (r0 == 0) goto L7
            return
        L7:
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            java.util.Iterator r11 = r11.iterator()
        L10:
            boolean r0 = r11.hasNext()
            java.lang.String r5 = "1"
            java.lang.String r4 = "org/json/JSONException"
            java.lang.String r3 = "chdnsta"
            java.lang.String r2 = "c.b.a.li.ch.new2.bu.pl.ses.liv266"
            if (r0 == 0) goto L9b
            java.lang.Object r1 = r11.next()
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            java.lang.String r9 = r1.getMultiStreamData()
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L10
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r10 = r1.getStreamUrl()
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"flv\\\""
            boolean r0 = r9.contains(r0)
            java.lang.String r1 = "flv"
            if (r0 != 0) goto L99
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"lls\\\""
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L8e
            java.lang.String r8 = "lls"
        L46:
            boolean r0 = android.text.TextUtils.equals(r8, r1)
            r7 = 0
            if (r0 == 0) goto L6c
            if (r10 == 0) goto L6c
            java.lang.String r0 = r10.getRtmpPullUrl()
            if (r0 == 0) goto L59
            java.lang.String r7 = r10.getRtmpPullUrl()
        L59:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L10
            java.lang.String r0 = "/"
            java.lang.String[] r1 = r7.split(r0)
            r0 = 2
            r0 = r1[r0]
            r6.put(r0)
            goto L10
        L6c:
            com.bytedance.android.live.core.utils.rxutils.StreamDataUtil r0 = com.bytedance.android.live.core.utils.rxutils.StreamDataUtil.INSTANCE     // Catch: org.json.JSONException -> L89
            org.json.JSONObject r1 = r0.getStreamDataObject(r9)     // Catch: org.json.JSONException -> L89
            java.lang.String r0 = "data"
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L89
            java.lang.String r0 = "origin"
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L89
            java.lang.String r0 = "main"
            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L89
            java.lang.String r7 = r0.optString(r8)     // Catch: org.json.JSONException -> L89
            goto L59
        L89:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            goto L59
        L8e:
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"hls\\\""
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L99
            java.lang.String r8 = "hls"
            goto L46
        L99:
            r8 = r1
            goto L46
        L9b:
            int r0 = r6.length()
            if (r0 <= 0) goto Lbd
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lb9
            r1.<init>()     // Catch: org.json.JSONException -> Lb9
            java.lang.String r0 = "hostList"
            r1.put(r0, r6)     // Catch: org.json.JSONException -> Lb9
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()     // Catch: org.json.JSONException -> Lb9
            if (r0 == 0) goto Lbd
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()     // Catch: org.json.JSONException -> Lb9
            r0.getConfigAndStrategyByKeyInt(r1)     // Catch: org.json.JSONException -> Lb9
            return
        Lb9:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271610Adw.LIZ(java.util.List):void");
    }
}
