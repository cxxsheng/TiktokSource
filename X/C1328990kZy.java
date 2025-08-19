package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328990kZy extends FragmentPagerAdapter {
    public final Function1<Integer, Unit> a;
    public final Activity b;
    public final ChallengeDetail c;
    public Fragment d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (i == 0) {
            return new C1329090ka8(this.b, this.a, this.c);
        }
        C941670aVG c941670aVGLJIIIZ = CommerceChallengeServiceImpl.LJJ().LJIIIZ(this.c.getChallengeSafe());
        this.d = c941670aVGLJIIIZ;
        return c941670aVGLJIIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1328990kZy(Function1<? super Integer, Unit> onViewCreated, Activity activity, ChallengeDetail challengeDetail, FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(onViewCreated, "onViewCreated");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(challengeDetail, "challengeDetail");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = onViewCreated;
        this.b = activity;
        this.c = challengeDetail;
    }
}
