package X;

import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;

/* renamed from: X.0tmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1682730tmW extends IAbility {
    IFeedViewHolder HK();

    int Hh1();

    int Ie1();

    int LLLLZLLIL();

    C083V Q7(DeleteParams deleteParams);

    void Yr(C569090MDo c569090MDo);

    Aweme getCurrentItem();

    int getCurrentPosition();

    float getCurrentSpeed();

    VideoItemParams getVideoItemParams();

    VerticalViewPager la1();

    boolean p71(Aweme aweme);

    int q11(Aweme aweme);

    int qP(Aweme aweme);

    List<Aweme> v3();
}
