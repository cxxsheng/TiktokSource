package X;

import Y.AObjectS166S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358800lM3 extends C818150VwQ {
    public C1358820lM5 a;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        C1358820lM5 c1358820lM5 = this.a;
        if (c1358820lM5 != null) {
            c1358820lM5.f.setVisibility(8);
            c1358820lM5.e = null;
        }
        this.a = null;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        if (fragment != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.s) != null) {
            qLiveData.observe(fragment, new AObjectS166S0100000_29(this, 137));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Set<Integer> setEmptySet;
        String string;
        FeedParam feedParamLJJ;
        super.onBindSafe(qModel);
        View view = getView();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (feedParamLJJ = videoItemParams2.LJJ()) == null || (setEmptySet = feedParamLJJ.getSplitSet()) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        if (this.videoItemParams.LJJ().isPoiTalent()) {
            string = getQContext().context().getText(R.string.__res_0x7f111bc7).toString();
        } else if (this.videoItemParams.LJJ().isFromPoiOgcCard()) {
            string = getQContext().context().getText(R.string.__res_0x7f111bc4).toString();
        } else {
            string = "";
        }
        C1358820lM5 c1358820lM5 = new C1358820lM5(view, fragmentActivityActivity, videoItemParams, setEmptySet, string);
        this.a = c1358820lM5;
        Aweme aweme = this.videoItemParams.getAweme();
        int i = this.videoItemParams.selectPosition;
        if (aweme != null) {
            c1358820lM5.f.setVisibility(8);
            c1358820lM5.e = new Pair<>(aweme, Integer.valueOf(i));
            C1358790lM2 c1358790lM2 = c1358820lM5.c;
            if (!Intrinsics.areEqual(c1358790lM2.b.getFirst(), aweme)) {
                if (i == 0 && c1358790lM2.c.getFirst() == null) {
                    c1358790lM2.c = new Pair<>(aweme, Integer.valueOf(i));
                    return;
                }
                if (i == 1 && c1358790lM2.d.getFirst() == null) {
                    c1358790lM2.d = new Pair<>(aweme, Integer.valueOf(i));
                    Set<Integer> set = c1358790lM2.a;
                    if (set == null || !set.contains(1)) {
                        return;
                    }
                    c1358790lM2.e.setValue(c1358790lM2.d.getFirst());
                    return;
                }
                if (i > c1358790lM2.d.getSecond().intValue()) {
                    c1358790lM2.b = c1358790lM2.c;
                    c1358790lM2.c = c1358790lM2.d;
                    c1358790lM2.d = new Pair<>(aweme, Integer.valueOf(i));
                } else if (i < c1358790lM2.d.getSecond().intValue()) {
                    c1358790lM2.d = c1358790lM2.c;
                    c1358790lM2.c = c1358790lM2.b;
                    c1358790lM2.b = new Pair<>(aweme, Integer.valueOf(i));
                }
                Set<Integer> set2 = c1358790lM2.a;
                if (set2 == null || !set2.contains(c1358790lM2.d.getSecond())) {
                    return;
                }
                c1358790lM2.e.setValue(c1358790lM2.d.getFirst());
            }
        }
    }
}
