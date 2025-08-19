package X;

/* renamed from: X.1IFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384381IFl {
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ProfileFollowInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ProfileFollowInfo r2 = new com.bytedance.android.live.base.model.user.ProfileFollowInfo
            r2.<init>()
            X.1IFl r0 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_following_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.followingCount = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_follower_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.followerCount = r0
        L37:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_follow_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.followStatus = r0
        L4b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_follower_count_enable
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.followerCountEnable = r0
        L5f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_follower_list_enable
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.jumpFollowerListEnable = r0
        L73:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_accounts
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L81:
            r2.accounts = r0
        L83:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_mutual_follow_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mutualFollowCount = r0
        L97:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_remark_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.remarkName = r0
        La7:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_invalid_follow_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.invalidFollowStatus = r0
        Lbb:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_follower_count_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.followerCountStr = r0
        Lcb:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFollowInfo__ProtoDecoder.meta_following_count_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.followingCountStr = r0
        Ldb:
            return r2
        Ldc:
            java.util.List<com.bytedance.android.live.base.model.user.MutualFollowUser> r0 = r2.accounts
            if (r0 != 0) goto L83
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2384381IFl.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ProfileFollowInfo");
    }
}
