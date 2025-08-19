package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694870u66 implements QModel {
    public final FragmentActivity a;
    public final Fragment b;
    public final C0LMC c;
    public final VerticalViewPager d;
    public final SeriesViewModel e;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C1694870u66(FragmentActivity fragmentActivity, SeriesVideoPlayDetailPageFragment fragment, C0LMC c0lmc, VerticalViewPager verticalViewPager, SeriesViewModel seriesVm) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(seriesVm, "seriesVm");
        this.a = fragmentActivity;
        this.b = fragment;
        this.c = c0lmc;
        this.d = verticalViewPager;
        this.e = seriesVm;
    }
}
