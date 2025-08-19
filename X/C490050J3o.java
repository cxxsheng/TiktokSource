package X;

/* renamed from: X.0J3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490050J3o {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(java.lang.String r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.hashCode()
            java.lang.String r5 = "this.optString(i)"
            java.lang.String r7 = ""
            r6 = 0
            switch(r0) {
                case -1377687758: goto L68;
                case -1314752164: goto L5f;
                case -525198577: goto L56;
                case 3347807: goto L13;
                default: goto L11;
            }
        L11:
            r6 = 1
        L12:
            return r6
        L13:
            java.lang.String r0 = "menu"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService> r0 = com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r1 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService r1 = (com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService) r1
            java.lang.String r0 = "pai_douyin_permission_align_share_panel"
            org.json.JSONArray r4 = r1.getSettingJsonArray(r0)
            if (r4 == 0) goto L48
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r2 = r4.length()
            r1 = 0
        L39:
            if (r1 >= r2) goto L4c
            java.lang.String r0 = r4.optString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r3.add(r0)
            int r1 = r1 + 1
            goto L39
        L48:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L4c:
            if (r9 != 0) goto L4f
            r9 = r7
        L4f:
            boolean r0 = r3.contains(r9)
            if (r0 != 0) goto L12
            goto L11
        L56:
            java.lang.String r0 = "mission_select"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L12
            goto L11
        L5f:
            java.lang.String r0 = "mission_publish"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L12
            goto L11
        L68:
            java.lang.String r0 = "button"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService> r0 = com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r1 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService r1 = (com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService) r1
            java.lang.String r0 = "pai_douyin_permission_align_button"
            org.json.JSONArray r4 = r1.getSettingJsonArray(r0)
            if (r4 == 0) goto L9d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r2 = r4.length()
            r1 = 0
        L8e:
            if (r1 >= r2) goto La1
            java.lang.String r0 = r4.optString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r3.add(r0)
            int r1 = r1 + 1
            goto L8e
        L9d:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        La1:
            if (r9 != 0) goto La4
            r9 = r7
        La4:
            boolean r0 = r3.contains(r9)
            if (r0 != 0) goto L12
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C490050J3o.LIZ(java.lang.String, java.lang.String):boolean");
    }
}
