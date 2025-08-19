package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19UW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UW extends FragmentPagerAdapter {
    public final List<C942550aWg> a;
    public final VideoItemParams b;
    public final HashMap<Integer, Fragment> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.a.get(i).LIZ;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        Aweme aweme;
        String eventType;
        String searchParams;
        Aweme aweme2;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = this.b;
        if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        Disposable disposable = ChapterUtil.LIZ;
        VideoItemParams videoItemParams4 = this.b;
        if (videoItemParams4 != null) {
            aweme2 = videoItemParams4.getAweme();
        } else {
            aweme2 = null;
        }
        return C19V3.LIZ(aweme, new C21590619Uv(2, eventType, searchParams, ChapterUtil.LJII(aweme2), null, null, null, null, 1008), this.a.get(i).LIZJ, new C1679790thm(this.b), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        if (objInstantiateItem instanceof Fragment) {
            this.c.put(Integer.valueOf(i), objInstantiateItem);
        }
        return objInstantiateItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19UW(FragmentManager fragmentManager, List<C942550aWg> chapterListBeans, VideoItemParams videoItemParams) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(chapterListBeans, "chapterListBeans");
        this.a = chapterListBeans;
        this.b = videoItemParams;
        this.c = new HashMap<>();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, i, object);
        this.c.remove(Integer.valueOf(i));
    }
}
