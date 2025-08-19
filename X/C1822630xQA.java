package X;

/* renamed from: X.0xQA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822630xQA {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1822970xQi r11, com.bytedance.android.xr.chatroom.data.server.ServerRoom r12) {
        /*
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r5 = 1
            if (r12 == 0) goto L71
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.Long r0 = r12.getFromImUid()
            if (r0 == 0) goto L71
            long r1 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L71
            r1 = 1
        L1b:
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper r10 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LIZ
            if (r12 == 0) goto L6a
            java.lang.Integer r0 = r12.getCallType()
            if (r0 == 0) goto L6a
            int r0 = r0.intValue()
        L29:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r7 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJI(r0)
            java.lang.String r8 = com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJIIIIZZ(r1)
            if (r12 == 0) goto L68
            java.lang.String r9 = r12.getRoomId()
        L3b:
            int r1 = r11.LIZJ
            com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod r0 = com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod.SELF
            int r0 = r0.getValue()
            if (r1 != r0) goto L65
            java.lang.String r4 = "self"
        L47:
            java.lang.String r3 = r11.LJIILL
            int r1 = r11.LJIIJJI
            com.bytedance.android.xr.interaction.model.XRStickerActionType r0 = com.bytedance.android.xr.interaction.model.XRStickerActionType.CANCEL
            int r0 = r0.getValue()
            if (r1 == r0) goto L54
            r5 = 0
        L54:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            if (r9 == 0) goto L78
            goto L73
        L65:
            java.lang.String r4 = "other"
            goto L47
        L68:
            r9 = 0
            goto L3b
        L6a:
            com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_1V1
            int r0 = r0.getValue()
            goto L29
        L71:
            r1 = 0
            goto L1b
        L73:
            java.lang.String r0 = "room_id"
            r6.put(r0, r9)     // Catch: org.json.JSONException -> L9a
        L78:
            java.lang.String r0 = "rtc_user_role"
            r6.put(r0, r8)     // Catch: org.json.JSONException -> L9a
            java.lang.String r0 = "chat_type"
            r6.put(r0, r7)     // Catch: org.json.JSONException -> L9a
            java.lang.String r0 = "effect_target"
            r6.put(r0, r4)     // Catch: org.json.JSONException -> L9a
            if (r3 == 0) goto L8e
            java.lang.String r0 = "resource_id"
            r6.put(r0, r3)     // Catch: org.json.JSONException -> L9a
        L8e:
            if (r2 == 0) goto La6
            java.lang.String r1 = "is_cancel"
            int r0 = r2.intValue()     // Catch: org.json.JSONException -> L9a
            r6.put(r1, r0)     // Catch: org.json.JSONException -> L9a
            goto La6
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.x.bu.ev.xrr"
            java.lang.String r2 = "lvicaldev1chasti"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        La6:
            java.lang.String r1 = "video_call_dev_change_sticker"
            r0 = 0
            r10.getClass()
            com.bytedance.android.xr.business.event.XrRtcMonitorHelper.LJJJI(r1, r6, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1822630xQA.LIZ(X.0xQi, com.bytedance.android.xr.chatroom.data.server.ServerRoom):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1822970xQi r15, com.bytedance.android.xr.chatroom.data.server.ServerRoom r16, java.lang.Boolean r17, boolean r18, java.lang.Integer r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1822630xQA.LIZIZ(X.0xQi, com.bytedance.android.xr.chatroom.data.server.ServerRoom, java.lang.Boolean, boolean, java.lang.Integer):void");
    }
}
