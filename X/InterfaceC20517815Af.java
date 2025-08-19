package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* renamed from: X.15Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20517815Af {
    void addCustomView(View view);

    void bindEntrance(InterfaceC2254871D7i interfaceC2254871D7i);

    String getBadgeContent();

    ViewGroup getContentContainerView();

    ImageView getIconView();

    Integer getShowingBadgeStyle();

    int getShowingBadgeType();

    View getView();

    void hideCustomView(boolean z);

    void hideDotAndBadge();

    void init(InterfaceC2254871D7i interfaceC2254871D7i);

    boolean isAnyBadgeShowing();

    boolean isVisible();

    void onDestroy();

    void setContentSize(int i, int i2);

    void setIconViewAlpha(float f);

    void showCountBadge(int i);

    void showCustomView(boolean z);

    void showRedDot();

    void showTextBadge(String str);

    void updateBadgeStyle(int i);

    void updateEntranceSpace(int i, int i2, int i3, int i4, boolean z);
}
