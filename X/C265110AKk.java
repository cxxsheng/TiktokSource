package X;

/* renamed from: X.0AKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265110AKk {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r9) {
        /*
            if (r9 == 0) goto L8f
            r0 = 5
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r9.getAnchorId()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            long r0 = r9.getRoomId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3 = 1
            r2[r3] = r0
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r9.getStreamUrl()
            java.lang.String r8 = "0"
            java.lang.String r7 = "2"
            java.lang.String r6 = "1"
            java.lang.String r5 = "-1"
            r4 = 2
            if (r0 == 0) goto L8d
            int r0 = r0.vrType
            if (r0 == r3) goto L8b
            if (r0 == r4) goto L89
            r1 = r8
        L39:
            java.lang.String r0 = "vr_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r4] = r0
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r9.getStreamUrl()
            if (r0 == 0) goto L4f
            int r0 = r0.vrType
            if (r0 == r3) goto L87
            if (r0 != r4) goto L4e
            r8 = r7
        L4e:
            r5 = r8
        L4f:
            java.lang.String r0 = "vr_sub_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r5)
            r0 = 3
            r2[r0] = r1
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r9.getStreamUrl()
            if (r0 == 0) goto L84
            int r0 = r0.vrType
            if (r0 == r3) goto L81
            if (r0 != r4) goto L84
            com.bytedance.android.livesdkapi.depend.model.live.PicoInfo r0 = r9.picoInfo
            if (r0 == 0) goto L7e
            int r0 = r0.getClientLiveType()
            if (r0 != r3) goto L7e
            java.lang.String r1 = "pico_vr_3dof"
        L70:
            java.lang.String r0 = "image_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r2[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r2)
            return r0
        L7e:
            java.lang.String r1 = "pico_vr_180"
            goto L70
        L81:
            java.lang.String r1 = "normal_vr_180"
            goto L70
        L84:
            java.lang.String r1 = ""
            goto L70
        L87:
            r8 = r6
            goto L4e
        L89:
            r1 = r7
            goto L39
        L8b:
            r1 = r6
            goto L39
        L8d:
            r1 = r5
            goto L39
        L8f:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265110AKk.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.HashMap");
    }
}
