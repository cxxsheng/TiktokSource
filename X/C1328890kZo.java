package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328890kZo extends FragmentPagerAdapter {
    public final Function1<Integer, Unit> a;
    public final Activity b;
    public final CommerceChallengeTask c;
    public final Challenge d;
    public final Lifecycle e;
    public final String f;
    public final List<Aweme> g;
    public final SimpleAdInfo h;
    public final InterfaceC2050207tp i;
    public C941670aVG j;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (i == 0) {
            return new C1328850kZk(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.a, this.i);
        }
        C941670aVG c941670aVG = new C941670aVG();
        c941670aVG.d = this.d;
        this.j = c941670aVG;
        return c941670aVG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1328890kZo(Function1 onViewCreated, Activity activity, CommerceChallengeTask task, Challenge mChallenge, Lifecycle lifecycle, String str, List list, SimpleAdInfo simpleAdInfo, C2176508Xw c2176508Xw, FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(onViewCreated, "onViewCreated");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(mChallenge, "mChallenge");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = onViewCreated;
        this.b = activity;
        this.c = task;
        this.d = mChallenge;
        this.e = lifecycle;
        this.f = str;
        this.g = list;
        this.h = simpleAdInfo;
        this.i = c2176508Xw;
    }
}
