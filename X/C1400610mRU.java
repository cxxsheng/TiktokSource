package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.ALambdaS860S0100000_29;

/* renamed from: X.0mRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400610mRU {
    public C1402880mV9 LIZ;
    public C1401650mTA LIZIZ;
    public C968603jl LIZJ;
    public InterfaceC1402700mUr LIZLLL;
    public VideoItemParams LJ;
    public C1402430mUQ LJFF;
    public InterfaceC1400690mRc LJI;
    public IMomentPost LJII;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0mRc] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final void LIZ(VideoItemParams videoItemParams, boolean z) {
        C1402430mUQ c1402430mUQZk1;
        ?? Yk1;
        Aweme aweme;
        C1402880mV9 c1402880mV9;
        Aweme aweme2;
        C1402880mV9 c1402880mV92;
        Fragment fragment;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        this.LJ = videoItemParams;
        IMomentPost iMomentPost = null;
        if (!z) {
            if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = fragment.getActivity()) != null) {
                this.LIZJ = C03DM.LIZ(c1025120cfr);
                this.LIZ = C1301480jrb.LIZ(fragment);
                this.LIZIZ = (C1401650mTA) ViewModelProviders.of(c1025120cfr).get(C1401650mTA.class);
                this.LIZLLL = new C1403110mVW(new ALambdaS860S0100000_29(fragment, 162));
                DataCenter.create(ViewModelProviders.of(activity), activity);
            } else {
                return;
            }
        }
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (c1402880mV92 = this.LIZ) != null) {
            c1402430mUQZk1 = c1402880mV92.Zk1(aweme2);
        } else {
            c1402430mUQZk1 = null;
        }
        this.LJFF = c1402430mUQZk1;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (c1402880mV9 = this.LIZ) != null) {
            Yk1 = c1402880mV9.Yk1(aweme);
        } else {
            Yk1 = 0;
        }
        this.LJI = Yk1;
        if (Yk1 != 0) {
            if (Yk1 instanceof IMomentPost) {
                iMomentPost = Yk1;
            }
            iMomentPost = iMomentPost;
        }
        this.LJII = iMomentPost;
    }
}
