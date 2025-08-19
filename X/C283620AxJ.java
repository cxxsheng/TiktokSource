package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.episode.ui.SelectEpisodesContainerFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283620AxJ<T extends Fragment> extends AbstractC283610AxI<T> {
    public final int g;
    public final int h;
    public final Function1<Integer, C1217580hgH> i;
    public T j;

    @Override // X.AbstractC283610AxI
    public final void LJJ(int i, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.g;
    }

    @Override // X.AbstractC283610AxI
    public final Fragment LJJI(int i) {
        return this.i.invoke(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        int i2 = SelectEpisodesContainerFragment.D;
        int i3 = i * i2;
        if (i == this.g - 1) {
            i2 = this.h - (i * i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i3 + 1);
        sb.append('-');
        sb.append(i2 + i3);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1175210gZw, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object fragment) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = (T) fragment;
        super.setPrimaryItem(container, i, fragment);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C283620AxJ(FragmentManager fm, Context context, int i, int i2, Function1<? super Integer, ? extends C1217580hgH> getFragment) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getFragment, "getFragment");
        this.g = i;
        this.h = i2;
        this.i = getFragment;
    }
}
