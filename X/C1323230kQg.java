package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323230kQg extends FragmentStatePagerAdapter {
    public final ArrayList<C1323330kQq> a;
    public final ArrayList<Aweme> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1323230kQg(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final C1323330kQq getItem(int i) {
        if (i < this.a.size()) {
            C1323330kQq c1323330kQq = this.a.get(i);
            Intrinsics.checkNotNull(c1323330kQq);
            return c1323330kQq;
        }
        Aweme aweme = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(aweme, "get(...)");
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        C1323330kQq c1323330kQq2 = new C1323330kQq();
        c1323330kQq2.g = data;
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        c1323330kQq2.setArguments(bundle);
        this.a.add(c1323330kQq2);
        return c1323330kQq2;
    }
}
