package X;

import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* renamed from: X.09Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2379309Dw extends C1348700l5l {
    public VideoItemParams u;

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment != null) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).getDoAdaptation().observe(fragment, new AObserverS238S0100000_4(this, 41));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        if (videoItemParams != null) {
            this.u = videoItemParams;
        }
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 238));
    }
}
