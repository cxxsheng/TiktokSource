package X;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677530Qb6 extends PagerAdapter {
    public final Context a;
    public final List<String> b;
    public final ArrayList<C0SDQ> c;
    public final SparseArray<SimpleDraweeView> d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<String> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    public C677530Qb6(Context context, List<String> importlistView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(importlistView, "importlistView");
        this.a = context;
        this.b = importlistView;
        this.c = new ArrayList<>();
        this.d = new SparseArray<>();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.d.get(i);
        if (view != null && view.getParent() == null) {
            container.addView(view);
            return view;
        }
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(this.a);
        simpleDraweeView.setContentDescription(this.a.getString(R.string.__res_0x7f114db0));
        simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        if (i < this.c.size()) {
            if (FileUtils.LIZJ(this.c.get(i).LIZ)) {
                AVFrescoHelper.bindImage(simpleDraweeView, Uri.fromFile(new File(this.c.get(i).LIZ)).toString());
            }
        } else {
            simpleDraweeView.setBackgroundResource(R.color.__res_0x7f0603d9);
        }
        this.d.put(i, simpleDraweeView);
        container.addView(simpleDraweeView);
        return simpleDraweeView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object view) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) view);
    }
}
