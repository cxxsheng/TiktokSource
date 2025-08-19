package X;

import android.content.Context;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0oFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1470050oFU extends InterfaceC1469390oEQ {
    void LJFF(Context context, DataCenter dataCenter);

    void LJII();

    C06K7 getAudienceMiniAppWidgetDescriptor();

    C1473710oLO getShelfInfoBackendHandler();

    void hideMiniAppExplainCard();

    boolean isMiniAppExplainCardShowing();

    void onDestroy();

    void onSei(String str);

    void onSnowFlakeShow(C1888507Lc c1888507Lc);

    void openMountedMiniApp(MountedMiniAppSource mountedMiniAppSource);

    void openMountedMiniApp(String str);

    void openSnowFlake();

    void reportAudienceLiveProjectionWatch(boolean z);

    void reportAudienceLiveProjectionWatchDuration(long j, boolean z);

    void reportMpLiveLinkClick();

    void reportMpLiveLinkShow();

    void reportSnowFlakeAnimShow();

    void showMiniAppExplainCard();
}
