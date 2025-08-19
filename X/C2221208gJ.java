package X;

import Y.AObjectS144S0100000_4;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* renamed from: X.08gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2221208gJ extends C818150VwQ {
    public FrameLayout a;
    public Aweme b;
    public FeedItemFragmentVM c;
    public CoverImageView d;
    public final C20279914Gs e = new C20279914Gs();

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<Integer> doAdaptation;
        QLiveData<Boolean> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.c;
        if (feedItemFragmentVM != null && (qLiveData4 = feedItemFragmentVM.m4) != null) {
            qLiveData4.observe(fragment, new AObjectS144S0100000_4(this, 283));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.c;
        if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.p) != null) {
            qLiveData3.observe(fragment, new AObjectS144S0100000_4(this, 284));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.c;
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.b) != null) {
            C792950Uws.LIZIZ(qLiveData2, fragment, getComponentContext(), new AObjectS144S0100000_4(this, 285));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.c;
        if (feedItemFragmentVM4 != null && (doAdaptation = feedItemFragmentVM4.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObjectS144S0100000_4(this, 286));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.c;
        if (feedItemFragmentVM5 != null && (qLiveData = feedItemFragmentVM5.k) != null) {
            qLiveData.observe(fragment, new AObjectS144S0100000_4(this, 287));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(boolean r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "---lin--->  updateBlurCover:  "
            r1.append(r4)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r3 = 0
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getAid()
        L16:
            r1.append(r0)
            java.lang.String r2 = "     "
            r1.append(r2)
            r1.append(r6)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L37
            java.lang.String r3 = r0.getAid()
        L37:
            r1.append(r3)
            r1.append(r2)
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 0
            if (r6 == 0) goto L5c
            android.widget.FrameLayout r0 = r5.a
            if (r0 == 0) goto L82
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L82
            return
        L5a:
            r0 = r3
            goto L16
        L5c:
            r1 = 8
            if (r6 != 0) goto L82
            android.widget.FrameLayout r0 = r5.a
            if (r0 == 0) goto L67
            r0.setVisibility(r1)
        L67:
            android.widget.FrameLayout r0 = r5.a
            if (r0 == 0) goto L72
            if (r6 != 0) goto L6f
            r3 = 8
        L6f:
            r0.setVisibility(r3)
        L72:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r5.c
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.n4
            if (r1 == 0) goto L81
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            r1.postValue(r0)
        L81:
            return
        L82:
            android.widget.FrameLayout r1 = r5.a
            if (r1 == 0) goto L8a
            r0 = 0
            r1.setAlpha(r0)
        L8a:
            android.widget.FrameLayout r0 = r5.a
            if (r0 == 0) goto L91
            r0.setVisibility(r3)
        L91:
            android.widget.FrameLayout r2 = r5.a
            android.util.Property r1 = android.view.View.ALPHA
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x00a8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r1, r0)
            r0 = 200(0xc8, double:9.9E-322)
            r2.setDuration(r0)
            r2.start()
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2221208gJ.T(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2221208gJ.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
