package X;

import Y.AObjectS165S0100000_28;
import Y.AObserverS258S0100000_28;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenPhotosViewPager;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311320k7T extends AbstractC1311350k7W {
    public C1311410k7c g;
    public C1311360k7X h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS165S0100000_28 f3151m = new AObjectS165S0100000_28(this, 141);
    public final C1311330k7U n = new InterfaceC1311380k7Z() { // from class: X.0k7U
        @Override // X.InterfaceC1311380k7Z
        public final void checkNextEnabled() {
        }

        @Override // X.InterfaceC1311380k7Z
        public final boolean checkTaskEnable() {
            TeenAmeBaseFragment teenAmeBaseFragment;
            Fragment fragment = this.LIZ.e;
            if ((fragment instanceof AbstractC1306010jyu) && (teenAmeBaseFragment = (TeenAmeBaseFragment) fragment) != null) {
                return teenAmeBaseFragment.d;
            }
            return false;
        }

        @Override // X.InterfaceC1311380k7Z
        public final void onPlayCompleted(int i) {
            List<ImageUrlStruct> list;
            int size;
            QLiveData<Pair<String, Integer>> qLiveData;
            String aid;
            Aweme aweme = this.LIZ.d;
            if (aweme != null && (list = aweme.images) != null && (size = list.size()) > 0 && i == size - 1) {
                if (size == 1) {
                    C1311320k7T c1311320k7T = this.LIZ;
                    if (c1311320k7T.j) {
                        return;
                    } else {
                        c1311320k7T.j = true;
                    }
                }
                C1311320k7T c1311320k7T2 = this.LIZ;
                C1311360k7X c1311360k7X = c1311320k7T2.h;
                if (c1311360k7X != null && (qLiveData = c1311360k7X.d) != null) {
                    Aweme aweme2 = c1311320k7T2.d;
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    qLiveData.setValue(new Pair<>(aid, Integer.valueOf(i)));
                }
            }
        }

        @Override // X.InterfaceC1311380k7Z
        public final void LIZ(float f, long j, int i) {
            QLiveData<C1311370k7Y> qLiveData;
            String aid;
            C1311320k7T c1311320k7T = this.LIZ;
            C1311360k7X c1311360k7X = c1311320k7T.h;
            if (c1311360k7X != null && (qLiveData = c1311360k7X.b) != null) {
                Aweme aweme = c1311320k7T.d;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                qLiveData.setValue(new C1311370k7Y(i, j, f, aid));
            }
        }
    };

    @Override // X.AbstractC1311350k7W, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1311410k7c c1311410k7c = this.g;
        C1311410k7c c1311410k7c2 = null;
        if (c1311410k7c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
            c1311410k7c = null;
        }
        c1311410k7c.LJIIJJI();
        C1311410k7c c1311410k7c3 = this.g;
        if (c1311410k7c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
        } else {
            c1311410k7c2 = c1311410k7c3;
        }
        c1311410k7c2.LJIIL();
        C1318760kJT c1318760kJT = this.f;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this.f3151m);
        }
        this.j = false;
    }

    @Override // X.AbstractC1311350k7W
    public final void T() {
        C1311410k7c c1311410k7c = this.g;
        C1311410k7c c1311410k7c2 = null;
        if (c1311410k7c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
            c1311410k7c = null;
        }
        c1311410k7c.LIZ(this.d);
        C1311410k7c c1311410k7c3 = this.g;
        if (c1311410k7c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTeenPhotosView");
        } else {
            c1311410k7c2 = c1311410k7c3;
        }
        c1311410k7c2.LJIILJJIL = this.n;
        C1318760kJT c1318760kJT = this.f;
        if (c1318760kJT != null) {
            c1318760kJT.al1("on_page_resume", this.f3151m, false);
            c1318760kJT.al1("on_page_pause", this.f3151m, false);
            c1318760kJT.al1("on_video_resume", this.f3151m, false);
            c1318760kJT.al1("on_video_pause", this.f3151m, false);
        }
        this.j = false;
    }

    @Override // X.AbstractC1311350k7W
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        rootView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rootView.getContext(), R.color.ConstBGInverse));
        TeenPhotosViewPager teenPhotosViewPager = (TeenPhotosViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tb4);
        Intrinsics.checkNotNull(teenPhotosViewPager);
        this.g = new C1311410k7c(teenPhotosViewPager, this.c);
    }

    @Override // X.AbstractC1311350k7W
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Pair<String, Boolean>> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1311360k7X c1311360k7XLIZ = C1304100jvp.LIZ(fragment);
        this.h = c1311360k7XLIZ;
        if (c1311360k7XLIZ != null && (qLiveData4 = c1311360k7XLIZ.g) != null) {
            qLiveData4.observe(fragment, new AObjectS165S0100000_28(this, 140));
        }
        C1311360k7X c1311360k7X = this.h;
        if (c1311360k7X != null && (qLiveData3 = c1311360k7X.f) != null) {
            qLiveData3.observe(fragment, new AObserverS258S0100000_28(this, 24));
        }
        C1311360k7X c1311360k7X2 = this.h;
        if (c1311360k7X2 != null && (qLiveData2 = c1311360k7X2.c) != null) {
            qLiveData2.observe(fragment, new AObserverS258S0100000_28(this, 25));
        }
        C1311360k7X c1311360k7X3 = this.h;
        if (c1311360k7X3 != null && (qLiveData = c1311360k7X3.e) != null) {
            qLiveData.observe(fragment, new AObserverS258S0100000_28(this, 26));
        }
    }
}
