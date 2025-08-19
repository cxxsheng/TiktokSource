package X;

/* renamed from: X.18Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21324018Qh {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LIZ(int r10, java.lang.String r11) throws org.json.JSONException {
        /*
            int r8 = r10 + 1
            org.json.JSONArray r7 = new org.json.JSONArray
            r7.<init>()
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C2244541CmP.LIZ()
            if (r0 == 0) goto L13
            java.lang.String r6 = r0.getUid()
            if (r6 != 0) goto L15
        L13:
            java.lang.String r6 = ""
        L15:
            r5 = 0
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r5)
            com.ss.android.ugc.aweme.im.service.service.IExternalContactService r1 = r0.getContactService()
            java.lang.String r0 = "ImDataFetchUtil-fetchFriendsList"
            java.util.List r1 = r1.LJJIIJZLJL(r0)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r4 = 1
            if (r1 == 0) goto Lad
            int r0 = r1.size()
            if (r0 < r8) goto Laa
            java.util.List r9 = r1.subList(r5, r8)
        L36:
            java.util.Iterator r9 = r9.iterator()
        L3a:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r8 = r9.next()
            com.ss.android.ugc.aweme.im.service.model.IMUser r8 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r8
            java.lang.String r0 = r8.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L3a
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService$IMUserMock r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.IMUserMock.NICK_NAME
            java.lang.String r1 = r0.value()
            java.lang.String r0 = r8.getNickName()
            r2.put(r1, r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r8.getAvatarThumb()
            if (r0 == 0) goto L81
            java.util.List r3 = r0.getUrlList()
            if (r3 == 0) goto L81
            int r0 = r3.size()
            if (r0 <= 0) goto L81
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService$IMUserMock r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.IMUserMock.AVATAR_SMALL
            java.lang.String r1 = r0.value()
            java.lang.Object r0 = r3.get(r5)
            r2.put(r1, r0)
        L81:
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService$IMUserMock r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.IMUserMock.SEC_UID
            java.lang.String r1 = r0.value()
            java.lang.String r0 = r8.getSecUid()
            r2.put(r1, r0)
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService$IMUserMock r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.IMUserMock.IS_FRIEND
            java.lang.String r0 = r0.value()
            r2.put(r0, r4)
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService$IMUserMock r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.IMUserMock.IS_FREQUENCY_CONTROL
            java.lang.String r0 = r0.value()
            r2.put(r0, r5)
            r7.put(r2)
            int r0 = r7.length()
            if (r0 != r10) goto L3a
        La9:
            return r7
        Laa:
            r9.addAll(r1)
        Lad:
            com.ss.android.ugc.aweme.im.service.IIMService r2 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r5)
            java.lang.String r0 = "getService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken r1 = new com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken
            com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey r0 = com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey.MicroApp
            r1.<init>(r0, r11)
            java.util.List r1 = com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension.getAllFriends(r2, r1)
            if (r1 == 0) goto L36
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto Ld8
            int r0 = r1.size()
            if (r0 < r8) goto Ld5
            java.util.List r9 = r1.subList(r5, r8)
            goto L36
        Ld5:
            r9 = r1
            goto L36
        Ld8:
            java.util.Iterator r3 = r1.iterator()
        Ldc:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r2 = r3.next()
            java.util.Iterator r1 = r9.iterator()
        Lea:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L102
            java.lang.Object r0 = r1.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Lea
        Lfa:
            int r0 = r9.size()
            if (r0 < r8) goto Ldc
            goto L36
        L102:
            r9.add(r2)
            goto Lfa
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21324018Qh.LIZ(int, java.lang.String):org.json.JSONArray");
    }
}
