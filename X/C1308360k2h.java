package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.TeenFallbackFeedViewHolder;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenRecommendFallbackFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308360k2h extends AbsPagerAdapter {
    public final Fragment a;
    public final C1308390k2k b;
    public final ArrayList<Aweme> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.size();
    }

    public final Aweme getItem(int i) {
        if (i >= 0 && i < getCount()) {
            return this.c.get(i);
        }
        return null;
    }

    public final void setData(List<? extends Aweme> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.c.clear();
        this.c.addAll(newList);
        notifyDataSetChanged();
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final void unbindView(View view) {
        TeenFallbackFeedViewHolder teenFallbackFeedViewHolder;
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.z70);
        }
        if ((tag instanceof TeenFallbackFeedViewHolder) && (teenFallbackFeedViewHolder = (TeenFallbackFeedViewHolder) tag) != null) {
            teenFallbackFeedViewHolder.LIZJ();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Object tag;
        TeenFallbackFeedViewHolder teenFallbackFeedViewHolder;
        String aid;
        String aid2;
        View view;
        Intrinsics.checkNotNullParameter(any, "any");
        if ((any instanceof View) && (view = (View) any) != null) {
            tag = view.getTag(R.id.z70);
        } else {
            tag = null;
        }
        if (tag instanceof TeenFallbackFeedViewHolder) {
            teenFallbackFeedViewHolder = (TeenFallbackFeedViewHolder) tag;
        } else {
            teenFallbackFeedViewHolder = null;
        }
        int count = getCount();
        for (int i = 0; i < count; i++) {
            Aweme item = getItem(i);
            if (teenFallbackFeedViewHolder != null) {
                if (item != null) {
                    aid = item.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme = teenFallbackFeedViewHolder.r;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid, aid2)) {
                    return i;
                }
            }
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308360k2h(FragmentActivity context, TeenRecommendFallbackFragment fragment, C1308390k2k feedAdaptationHelper) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        this.a = fragment;
        this.b = feedAdaptationHelper;
        this.c = new ArrayList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0226  */
    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r11, android.view.View r12, android.view.ViewGroup r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1308360k2h.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
