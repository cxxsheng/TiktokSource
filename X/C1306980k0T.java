package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306980k0T extends C1306990k0U {
    public List<Channel> e;

    @Override // X.C1306990k0U, com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.e.get(i).getChannelName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306980k0T(FragmentManager fm, List<Channel> channels, List<TeenAmeBaseFragment> mFragments) {
        super(fm, mFragments);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(mFragments, "mFragments");
        this.e = channels;
    }

    @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (C1295300jhd.LIZ()) {
            super.destroyItem(container, i, object);
        }
    }
}
