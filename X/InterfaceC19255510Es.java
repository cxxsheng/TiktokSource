package X;

import android.app.Dialog;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.google.android.material.appbar.AppBarLayout;

/* renamed from: X.10Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC19255510Es {
    void close();

    AppBarLayout getAppBar();

    ImageView getBackIcon();

    BottomSheetBehavior<FrameLayout> getBehavior();

    C1EDE getBottomSheetBehaviorCallBack();

    LinearLayoutCompat getFeedContainer();

    View getGrabber();

    View getHeaderView();

    DuxBasicPanel getPanel();

    Dialog getPanelDialog();

    ImageView getShareIcon();

    View getTitleBarView();

    TextView getTitleView();

    boolean isActivityLightStatusBar();

    void onGetBackGroundColor(int i, int i2, int i3, int i4);

    void onPlayStatusChange(boolean z);

    void onResetTheme(int i);
}
