package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.viewpager.PagerItemWidget;

/* renamed from: X.11pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19660811pL extends C0PEI {
    void bindState(Fragment fragment);

    void clearStrategyMonitor(String str);

    GameDetailComponent<? extends DetailPageViewItemProps> getAudienceStrategyComponent();

    GameDetailComponent<? extends DetailPageViewItemProps> getAudienceStrategyComponentV3();

    PagerItemWidget<?> getAudienceStrategyTabWidget(String str, String str2);

    PagerItemWidget<?> getAudienceStrategyTabWidgetV4(String str, String str2);

    void setStrategyPhotoConfig();
}
