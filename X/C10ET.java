package X;

import android.app.Dialog;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.ugc.aweme.book.book.fragment.BookDetailVideoTabFragment;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ET, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ET extends FragmentPagerAdapter {
    public final Dialog a;
    public final LearningBookDetailViewModel b;
    public final Map<Integer, C10EV> c;

    @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<AnonymousClass1042> value = this.b.f7601m.getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        AnonymousClass1042 anonymousClass1042;
        List<AnonymousClass1042> value = this.b.f7601m.getValue();
        if (value != null && (anonymousClass1042 = value.get(i)) != null) {
            return anonymousClass1042.LIZJ;
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        AnonymousClass1042 tabConfig;
        List<AnonymousClass1042> value = this.b.f7601m.getValue();
        Integer numValueOf = null;
        if (value != null) {
            tabConfig = value.get(i);
            if (tabConfig != null) {
                numValueOf = Integer.valueOf(tabConfig.LIZIZ);
            }
        } else {
            tabConfig = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                BookDetailVideoTabFragment bookDetailVideoTabFragment = new BookDetailVideoTabFragment();
                Dialog dialog = this.a;
                Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
                bookDetailVideoTabFragment.h = dialog;
                bookDetailVideoTabFragment.j = tabConfig;
                this.c.put(Integer.valueOf(i), bookDetailVideoTabFragment);
                bookDetailVideoTabFragment.g = this.b;
                return bookDetailVideoTabFragment;
            }
            if (numValueOf.intValue() == 1) {
                C10ER c10er = new C10ER();
                Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
                c10er.h = tabConfig;
                this.c.put(Integer.valueOf(i), c10er);
                c10er.g = this.b;
                return c10er;
            }
        }
        throw new RuntimeException("unknown tab info");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10ET(FragmentManager fragmentManager, Dialog dialog, LearningBookDetailViewModel bookDetailViewModel) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(bookDetailViewModel, "bookDetailViewModel");
        this.a = dialog;
        this.b = bookDetailViewModel;
        this.c = new LinkedHashMap();
    }
}
