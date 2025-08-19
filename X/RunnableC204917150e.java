package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.150e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC204917150e implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C204921150i a;

    public RunnableC204917150e(C204921150i c204921150i) {
        this.a = c204921150i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            java.util.HashMap<java.lang.String, androidx.lifecycle.MutableLiveData<java.lang.Integer>> r1 = X.C20319914Wc.LIZ
            X.150i r0 = r8.a
            java.lang.String r0 = r0.f4159t
            java.lang.Object r0 = r1.get(r0)
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            r4 = 0
            if (r0 == 0) goto L45
            java.lang.Object r6 = r0.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
        L15:
            java.util.HashMap<java.lang.String, X.14We> r1 = X.C20319914Wc.LIZIZ
            X.150i r0 = r8.a
            java.lang.String r0 = r0.f4159t
            java.lang.Object r3 = r1.get(r0)
            X.14We r3 = (X.C20320114We) r3
            if (r6 == 0) goto L43
            X.150i r1 = r8.a
            int r0 = r6.intValue()
            java.util.Map<java.lang.Integer, com.ss.ugc.aweme.ActivityBtn> r1 = r1.v
            if (r1 == 0) goto L43
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r5 = r1.get(r0)
            com.ss.ugc.aweme.ActivityBtn r5 = (com.ss.ugc.aweme.ActivityBtn) r5
        L37:
            java.lang.String r2 = "OrderConcertBottomPresenter"
            if (r5 != 0) goto L47
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "updateBtnView error: curStateBtnData is null"
            r1.d(r2, r0)
            return
        L43:
            r5 = r4
            goto L37
        L45:
            r6 = r4
            goto L15
        L47:
            java.lang.String r0 = r5.iconUrl
            r1 = 0
            if (r0 == 0) goto Lcf
            int r0 = r0.length()
            if (r0 == 0) goto Lcf
            X.150i r0 = r8.a
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r0.r
            if (r0 == 0) goto L5b
            r0.setVisibility(r1)
        L5b:
            X.150i r0 = r8.a
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r0.r
            java.lang.String r0 = r5.iconUrl
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r1, r0)
        L64:
            if (r3 == 0) goto Lc3
            java.lang.String r0 = r3.LIZ
            if (r0 == 0) goto Lc3
            int r0 = r0.length()
            if (r0 == 0) goto Lc3
            X.150i r0 = r8.a
            com.bytedance.dux.text.DuxTextView r1 = r0.s
            if (r1 == 0) goto L7d
            if (r3 == 0) goto Lc1
            java.lang.String r0 = r3.LIZ
        L7a:
            r1.setText(r0)
        L7d:
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateBtnView: activityName="
            r7.append(r0)
            X.150i r0 = r8.a
            java.lang.String r0 = r0.f4159t
            r7.append(r0)
            java.lang.String r0 = ", curState="
            r7.append(r0)
            r7.append(r6)
            java.lang.String r0 = ", curStateBtnData="
            r7.append(r0)
            r7.append(r5)
            java.lang.String r0 = ", updateText="
            r7.append(r0)
            if (r3 == 0) goto La8
            java.lang.String r4 = r3.LIZ
        La8:
            r7.append(r4)
            java.lang.String r0 = ", hasCode="
            r7.append(r0)
            X.150i r0 = r8.a
            int r0 = r0.hashCode()
            r7.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r7)
            r1.d(r2, r0)
            return
        Lc1:
            r0 = r4
            goto L7a
        Lc3:
            X.150i r0 = r8.a
            com.bytedance.dux.text.DuxTextView r1 = r0.s
            if (r1 == 0) goto L7d
            java.lang.String r0 = r5.text
            r1.setText(r0)
            goto L7d
        Lcf:
            X.150i r0 = r8.a
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r0.r
            if (r1 == 0) goto L64
            r0 = 8
            r1.setVisibility(r0)
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC204917150e.run():void");
    }
}
