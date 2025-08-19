package X;

/* renamed from: X.0MPT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MPT {
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r9, com.ss.android.ugc.aweme.sharer.ui.SharePackage r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "event"
            r5 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "contact"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.extractAwemeFromSharePackage(r10)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            android.os.Bundle r0 = r10.getExtras()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r0.getString(r1)
            r3.appendParam(r1, r0)
            java.lang.String r1 = "platform"
            java.lang.String r0 = "chat_publish"
            r3.appendParam(r1, r0)
            android.os.Bundle r0 = r10.getExtras()
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = r0.getString(r1)
            r3.appendParam(r1, r0)
            java.lang.String r1 = X.C1748520vUd.LJII(r9)
            if (r1 == 0) goto L48
            java.lang.String r0 = "to_user_id"
            r3.appendParam(r0, r1)
        L48:
            if (r2 == 0) goto Lb6
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getAuthor()
        L4e:
            java.lang.String r4 = ""
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getUid()
        L5d:
            java.lang.String r0 = "author_id"
            r3.appendParam(r0, r1)
            if (r2 == 0) goto L6a
            java.lang.String r1 = r2.getAid()
            if (r1 != 0) goto L6b
        L6a:
            r1 = r4
        L6b:
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "conversation_id"
            java.lang.String r0 = X.C1748520vUd.LIZLLL(r9)
            r3.appendParam(r1, r0)
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            r2 = 1
            if (r0 != 0) goto Lb1
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.im.service.model.IMConversation r9 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r9
            int r1 = r9.getConversationType()
            if (r1 == r2) goto Lb1
            r0 = 2
            if (r1 != r0) goto L8f
            java.lang.String r4 = "group"
        L8f:
            java.lang.String r0 = "chat_type"
            r3.appendParam(r0, r4)
            java.lang.String r0 = "chat_cnt"
            r3.appendParam(r0, r2)
            java.lang.String r1 = "is_with_text"
            r0 = 0
            r3.appendParam(r1, r0)
            java.util.Map r6 = r3.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishShareAvatarAdapter"
            java.lang.String r8 = "com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishShareAvatarAdapter$Companion"
            java.lang.String r9 = "mobIMContact"
            java.lang.String r10 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/service/model/IMContact;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        Lb1:
            java.lang.String r4 = "private"
            goto L8f
        Lb4:
            r1 = r4
            goto L5d
        Lb6:
            r0 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MPT.LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String):void");
    }
}
