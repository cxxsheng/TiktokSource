package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;

/* renamed from: X.0dHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1048380dHN extends InterfaceC829830WaA {
    public static final C1048390dHO j2 = C1048390dHO.LIZ;

    Fragment Cd(int i);

    int GS0();

    int Gf0();

    void IC(Boolean bool);

    void KA(VideoCommentPageParam videoCommentPageParam, boolean z);

    int LB0(InterfaceC1057810dWa interfaceC1057810dWa);

    View LJJI();

    int YJ0(int i);

    Fragment getCommentListFragment();

    ViewPager getViewPager();

    void jM();

    DmtTabLayout o6();

    int oM(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot);

    void onShow();
}
