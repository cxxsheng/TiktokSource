package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382200lxn extends AbstractC1382210lxo {
    @Override // X.AbstractC1382210lxo
    public final void Z() {
        FeedParam feedParamLJJ;
        MomentFeedPageParam momentFeedPageParam;
        FeedParam feedParamLJJ2;
        QArchLiveData<String> qArchLiveData;
        Aweme aweme = this.l;
        if (aweme == null) {
            return;
        }
        VideoItemParams videoItemParams = this.d;
        String value = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        if (feedParamLJJ instanceof MomentFeedPageParam) {
            momentFeedPageParam = (MomentFeedPageParam) feedParamLJJ;
        } else {
            momentFeedPageParam = null;
        }
        boolean z = false;
        if (momentFeedPageParam != null && Intrinsics.areEqual(momentFeedPageParam.isFromMomentTab(), Boolean.TRUE)) {
            C1402880mV9 c1402880mV9 = this.a.LIZ;
            if (c1402880mV9 != null && (qArchLiveData = c1402880mV9.i) != null) {
                value = qArchLiveData.getValue();
            }
            if (TextUtils.equals(value, aweme.getAuthorUid())) {
                z = true;
            }
        }
        C1404840mYJ.LIZIZ(aweme, Boolean.valueOf(z), "click_avatar");
        C1402430mUQ c1402430mUQ = this.a.LJFF;
        VideoItemParams videoItemParams2 = this.d;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            feedParamLJJ2.getEnterFrom();
        }
        C1402410mUO.LJIIIZ(c1402430mUQ, "click_avatar");
    }
}
