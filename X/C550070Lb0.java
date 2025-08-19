package X;

/* renamed from: X.0Lb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550070Lb0 {
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r5 == 1) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.feed.model.MixStruct r6, androidx.appcompat.widget.AppCompatTextView r7) {
        /*
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 == 0) goto L64
            com.ss.android.ugc.aweme.feed.model.MixStatusStruct r0 = r6.status
            if (r0 == 0) goto L64
            int r5 = r0.getStatus()
            int r0 = r6.mixType
            r2 = 8
            if (r0 != 0) goto L80
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.author
            r4 = 0
            if (r0 == 0) goto L7e
            java.lang.String r1 = r0.getUid()
        L1e:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L80
            r1 = 3
            if (r5 == r1) goto L74
            r0 = 1
            if (r5 != r0) goto L80
        L32:
            r3 = 0
            r7.setVisibility(r3)
            if (r5 != r1) goto L65
            android.content.Context r1 = r7.getContext()
            r0 = 2131251268(0x7f085044, float:1.8119177E38)
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            if (r2 == 0) goto L56
            android.content.Context r1 = r7.getContext()
            r0 = 1092616192(0x41200000, float:10.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r2.setBounds(r3, r3, r0, r0)
            r7.setCompoundDrawables(r2, r4, r4, r4)
        L56:
            android.content.Context r1 = r7.getContext()
            r0 = 2131849108(0x7f116f94, float:1.933174E38)
            java.lang.String r0 = r1.getString(r0)
        L61:
            r7.setText(r0)
        L64:
            return
        L65:
            r7.setCompoundDrawables(r4, r4, r4, r4)
            android.content.Context r1 = r7.getContext()
            r0 = 2131849109(0x7f116f95, float:1.9331743E38)
            java.lang.String r0 = r1.getString(r0)
            goto L61
        L74:
            boolean r0 = X.C1699130uCy.LIZLLL(r6)
            if (r0 == 0) goto L32
            r7.setVisibility(r2)
            return
        L7e:
            r1 = r4
            goto L1e
        L80:
            r7.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C550070Lb0.LIZ(com.ss.android.ugc.aweme.feed.model.MixStruct, androidx.appcompat.widget.AppCompatTextView):void");
    }
}
