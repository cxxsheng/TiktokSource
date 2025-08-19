package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.12lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC19891312lQ {
    Context getContext();

    Fragment getFragment();

    Aweme getNextAweme(Aweme aweme);

    Aweme getPrevAweme(Aweme aweme);

    boolean getUserVisibleHint();

    void handlePlay(Aweme aweme);

    boolean hasSlideOperation();

    boolean isAdHasClickRefresh();

    boolean isDetail();

    boolean isFirstPosition();

    boolean isResumed();

    boolean isScrollDragging();

    void setPageResumed(boolean z);

    void setVideoAppLogDuration(long j);
}
