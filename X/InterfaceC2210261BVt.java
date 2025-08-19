package X;

import android.content.res.Configuration;
import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* renamed from: X.1BVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2210261BVt extends InterfaceC2209031BRa, InterfaceC2210271BVu, C1BW4, C1BUU, C1BUV, C1BWW, C1BW5 {
    void LJIILLIIL();

    void LJIIZILJ(Animation animation);

    void LJIJ(String str, boolean z, boolean z2);

    void LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL();

    void LJJIIZ();

    void LJJIJIL();

    void LJJIJLIJ();

    RelativeLayout getContentLayout();

    int getNowImageRes();

    View getRefreshTab();

    TextView getTabCountDot();

    String getTabDesc();

    View getTabDot();

    TextView getTabTitle();

    View getView();

    void onConfigurationChanged(Configuration configuration);

    void setNowImageRes(int i);

    void setTabDesc(String str);

    void setTabMaxAlpha(float f);

    void setTabText(String str);
}
