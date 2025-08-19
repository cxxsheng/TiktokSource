package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanelType;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;

/* renamed from: X.0oPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1476330oPc extends C02OW<InterfaceC1466620o9x> {
    void addTopMessageView(View view);

    void addTopRightBtnView(View view);

    void dismiss();

    ViewGroup getContentView();

    Window getContentWindow();

    Context getCurContext();

    OpenPanelType getOpenPanelType();

    PanelType getPanelType();

    ViewGroup getTopRightBtnContainer();

    void handleRoundedCorner(boolean z);

    void hide();

    void hideDoubleBallLoading();

    void init();

    boolean isShowing();

    void onEnterSingleLiveCast(Bitmap bitmap);

    void onExitSingleLiveCast();

    void setOnReloadClick(View.OnClickListener onClickListener);

    void setPanelType(PanelType panelType);

    void setTopMessageViewVisibility(int i);

    void setTopRightBtnVisibility(int i);

    void setTopRightTheme(boolean z);

    void show();

    void showDoubleBallLoading();

    void showLoadFail();

    void updateDialogBackground(boolean z);
}
