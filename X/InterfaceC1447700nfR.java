package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IGameCPPreviewService;
import com.bytedance.android.live.broadcast.api.IXTBroadcastService;
import com.bytedance.android.live.broadcast.api.model.LiveToolbarMountType;
import com.bytedance.android.live.broadcast.api.model.MiniGame;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.0nfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1447700nfR {
    void LIZ(Room room, LiveMode liveMode, MiniGame miniGame);

    void LIZIZ(Fragment fragment, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2);

    C1445710ncE LIZJ(WidgetManager widgetManager, FastStartLiveConfig fastStartLiveConfig, PreviewWidgetContext previewWidgetContext);

    Observable<String> LIZLLL(ScheduledSettingInfo scheduledSettingInfo);

    void LJ(Context context);

    void checkAndRequestBroadcastPermission(FragmentActivity fragmentActivity, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2);

    C1451910nmE createCoverController(Fragment fragment, Room room);

    InterfaceC1453760npD createStartLiveFragment();

    void downloadRequirements(List<String> list);

    IGameCPPreviewService getGameCPPreviewService();

    IXTBroadcastService getXTBroadcastService();

    void mountToolbarComponent(int i, LiveToolbarMountType liveToolbarMountType);

    void openCategoryDialog(Context context, DataCenter dataCenter);

    void openForenoticeDialog(Context context, boolean z, boolean z2, ScheduledSettingInfo scheduledSettingInfo, InterfaceC1448630ngw interfaceC1448630ngw, int i, String str);

    void openPreviewSettingDialog(Context context);

    void openVideoCategoryDialog(Context context, String str);

    void removeToolbarComponent(int i);

    C639520Ovz startLiveManager();

    Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm c1445430nbm);
}
