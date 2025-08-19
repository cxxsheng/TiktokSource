package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;

/* renamed from: X.0LMD, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0LMD {
    void LIZ(boolean z);

    AbstractFeedAdapter LIZIZ(Context context, LayoutInflater layoutInflater, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, InterfaceC1659530tB6 interfaceC1659530tB6, Fragment fragment, View.OnTouchListener onTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB interfaceC928600aAB);

    void LIZLLL(boolean z);

    boolean LJI();

    void LJIIIZ(Aweme aweme, Aweme aweme2);

    void LJIIZILJ(boolean z);

    boolean LJIJ();

    Boolean LJIL();

    boolean LJJ();

    Integer LJJIFFI();

    boolean LJJII(boolean z);

    void LJJIIJ(View view, Bundle bundle);

    void LJJIIJZLJL(boolean z);

    boolean LJJIJIIJI();

    Integer LJJIJIIJIL();

    Boolean LJJIJIL();

    boolean LJJIJLIJ();

    Boolean LJJIL();

    Boolean LJJIZ();

    Boolean LJJJIL();

    Boolean LJJJJI();

    String LJJJJIZL();

    void LJJJJJ();

    boolean LJJJJL();

    String LJJJJLI();

    Boolean LJJJJZI();

    Float LJJJZ();

    void initStatusView(DmtStatusView dmtStatusView);

    void onDislikeAwemeEvent(C1351460lAD c1351460lAD);

    Boolean showProfile();
}
