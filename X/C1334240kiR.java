package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334240kiR extends FragmentPagerAdapter {
    public LinkedList<C1302680jtX> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334240kiR(FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.a = new LinkedList<>();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        C1302680jtX c1302680jtX = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(c1302680jtX, "get(...)");
        return c1302680jtX;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return this.a.get(i).hashCode();
    }
}
