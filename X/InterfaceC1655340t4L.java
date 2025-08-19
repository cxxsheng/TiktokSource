package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0t4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1655340t4L {
    Fragment LLILII();

    Aweme LLILIL();

    View LLILL();

    void LLILLIZIL(boolean z);

    void LLILLJJLI(int i);

    void LLILLL();

    void LLILZ(int i);

    boolean LLILZIL(int i, boolean z);

    void LLILZLL(int i);

    void LLIZ(int i, int i2, boolean z);

    void LLIZLLLIL(List<? extends Aweme> list);

    InterfaceC1384330m1E LLJ();

    FragmentActivity getActivity();

    FamiliarStoryListAdapter getAdapter();

    int getCurrentPosition();

    IFeedViewHolder getCurrentViewHolderP();

    String getEventType();

    Fragment getFragment();

    IFeedViewHolder getLastSelectedViewHolder();

    View getRootView();

    InterfaceC1655640t4p getViewPager();
}
