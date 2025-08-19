package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveXTabDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KX {
    @JvmStatic
    public static LiveXTabDialog LIZ(Context context, DataCenter dataCenter, Long l) {
        List<MultiTab.TabItem> listEmptyList;
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        if (dataCenter == null || (iRoomLJ = C1883907Ji.LJ(dataCenter)) == null || (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) == null || (multiTab = episodeExtraInfoLIZ.multiTab) == null || (listEmptyList = multiTab.getValidTabs()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            ToastUtil.centerToast("暂无数据");
            return null;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("LiveXTabDialog") instanceof LiveXTabDialog) {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("LiveXTabDialog");
            Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveXTabDialog");
            LiveXTabDialog liveXTabDialog = (LiveXTabDialog) fragmentFindFragmentByTag;
            liveXTabDialog.setAnimationType("right");
            liveXTabDialog.dataCenter = dataCenter;
            liveXTabDialog.selectedTabId = l;
            liveXTabDialog.showNow(supportFragmentManager, "LiveXTabDialog");
            return liveXTabDialog;
        }
        LiveXTabDialog liveXTabDialog2 = new LiveXTabDialog();
        liveXTabDialog2.dataCenter = dataCenter;
        liveXTabDialog2.selectedTabId = l;
        liveXTabDialog2.showNow(supportFragmentManager, "LiveXTabDialog");
        return liveXTabDialog2;
    }
}
