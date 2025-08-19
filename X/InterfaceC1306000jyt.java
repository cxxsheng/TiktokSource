package X;

import android.view.View;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0jyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1306000jyt {
    void LIZ(View.OnTouchListener onTouchListener);

    void LIZIZ();

    void LIZJ();

    void LIZLLL();

    WeakHandler LJ();

    void LJFF();

    void LJI(View.OnTouchListener onTouchListener);

    boolean LJII();

    void bind(Aweme aweme, int i);

    Aweme getAweme();

    View getCoverView();

    C1318760kJT getDataCenter();

    View getRootView();

    View getVideoView();

    void handlePageResume();

    boolean isLandscape();

    void onViewHolderSelected(int i);

    void onViewHolderUnSelected();

    void unBind();
}
