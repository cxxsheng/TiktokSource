package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.MvDataChangeEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Gbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423210Gbs extends FragmentPagerAdapter implements InterfaceC423180Gbp {
    public final ArrayList<NewMvItem> a;
    public final Category b;
    public final String c;
    public final String d;
    public WeakReference<VerticalViewPager> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // X.InterfaceC423180Gbp
    public final void LJIIZILJ(final MvDataChangeEvent result) {
        WeakReference<VerticalViewPager> weakReference;
        VerticalViewPager verticalViewPager;
        Intrinsics.checkNotNullParameter(result, "result");
        if (C423190Gbq.LIZ[result.getType().ordinal()] == 1 && (!result.getData().isEmpty()) && (weakReference = this.e) != null && (verticalViewPager = weakReference.get()) != null) {
            TimonTransmit.android_view_View_post(verticalViewPager, new Runnable() { // from class: X.0Gbr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.addAll(result.getData());
                    this.a.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        boolean z;
        AbstractC423170Gbo abstractC423170GboLIZIZ = C432830GrO.LIZIZ();
        boolean z2 = false;
        if (abstractC423170GboLIZIZ != null) {
            z = abstractC423170GboLIZIZ.LIZJ;
        } else {
            z = false;
        }
        AbstractC423170Gbo abstractC423170GboLIZIZ2 = C432830GrO.LIZIZ();
        if (abstractC423170GboLIZIZ2 != null) {
            z2 = abstractC423170GboLIZIZ2.LIZIZ;
        }
        if (this.a.size() - i <= 4 && z && !z2) {
            AbstractC423170Gbo abstractC423170GboLIZIZ3 = C432830GrO.LIZIZ();
            if (abstractC423170GboLIZIZ3 != null) {
                abstractC423170GboLIZIZ3.getClass();
            }
            AbstractC423170Gbo abstractC423170GboLIZIZ4 = C432830GrO.LIZIZ();
            if (abstractC423170GboLIZIZ4 != null) {
                abstractC423170GboLIZIZ4.LIZ();
            }
        }
        NewMvItem newMvItem = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(newMvItem, "get(...)");
        return C432600Gr1.LIZ(newMvItem, this.b, i, this.c, this.d, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C423210Gbs(ArrayList<NewMvItem> list, FragmentManager fragmentManager, Category category, String str, String str2) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.a = list;
        this.b = category;
        this.c = str;
        this.d = str2;
    }
}
