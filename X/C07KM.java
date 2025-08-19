package X;

import android.net.Uri;
import android.util.LongSparseArray;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabSlardarMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTeaMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KM extends LiveTabsWidget {
    public final Fragment s;

    /* renamed from: t, reason: collision with root package name */
    public final Long f1248t;
    public final int u;
    public Disposable v;
    public CompositeDisposable w;
    public boolean x;

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3fb0;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final InterfaceC1886907Km Ah() {
        return C07KO.LIZ;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final Long th() {
        return this.f1248t;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final Fragment zh() {
        return this.s;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        boolean z;
        super.onUnload();
        Disposable disposable = this.v;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Disposable disposable2 = this.v;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.v = null;
        }
        CompositeDisposable compositeDisposable = this.w;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            CompositeDisposable compositeDisposable2 = this.w;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            this.w = null;
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final List<MultiTab.TabItem> Kg() {
        long roomId;
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        IRoom iRoomLJ2;
        IRoom iRoomLJ3;
        LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ3 = C1883907Ji.LJ(dataCenter)) != null) {
            roomId = iRoomLJ3.getRoomId();
        } else {
            roomId = 0;
        }
        C1886807Kl.LIZ(roomId, TabTraceMonitor.MultitabLinkEvent.MultitabLoadDataInit, null);
        ArrayList arrayList = new ArrayList();
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iRoomLJ = C1883907Ji.LJ(dataCenter2)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (multiTab = episodeExtraInfoLIZ.multiTab) != null && (validTabs = multiTab.getValidTabs()) != null) {
            for (MultiTab.TabItem tabItem : validTabs) {
                if (tabItem.getTabType() == 3) {
                    InterfaceC1876707Go interfaceC1876707GoLJI = C1704906fE.LJI();
                    DataCenter dataCenter3 = this.dataCenter;
                    if (dataCenter3 != null) {
                        iRoomLJ2 = C1883907Ji.LJ(dataCenter3);
                    } else {
                        iRoomLJ2 = null;
                    }
                    if (!interfaceC1876707GoLJI.LJIIIZ(iRoomLJ2, this.dataCenter).contains(Long.valueOf(tabItem.getTabId()))) {
                        arrayList.add(tabItem);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void Mh() {
        long jCurrentTimeMillis;
        Long l;
        uh(0);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (l = (Long) dataCenter.get("multi_horizontab_open_time", (String) Long.valueOf(System.currentTimeMillis()))) != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis2));
            C07KY c07ky = new C07KY(linkedHashMap);
            c07ky.LIZJ(TabTeaMonitor.Event.HorizonTabDialogDuration);
            c07ky.LIZIZ(TabSlardarMonitor.Event.HorizonTabDialogDuration);
            dataCenter2.lambda$put$1("multi_horizontab_open_time", 0L);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final void Ih(int i) {
        IRoom iRoomLJ;
        int iLIZIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        if (RoomKt.LIZ(iRoomLJ)) {
            iLIZIZ = (int) C1621630sBy.LIZIZ(88.0f);
        } else {
            iLIZIZ = 0;
        }
        Jh(i, iLIZIZ, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d9d));
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
    public final Uri.Builder Lh(String url) {
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MatchRoomInfo matchRoomInfo;
        String themeId;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri.Builder builderBuildUpon = Uri.parse(C1706406fT.LIZ().appendCommonParams(url)).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (matchRoomInfo = episodeExtraInfoLIZ.matchRoomInfo) != null && (themeId = matchRoomInfo.getThemeId()) != null) {
            builderBuildUpon.appendQueryParameter("theme_id", themeId);
        }
        return builderBuildUpon;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r13) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07KM.onLoad(java.lang.Object[]):void");
    }

    public C07KM(Fragment parentFragment, Long l) {
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        this.s = parentFragment;
        this.f1248t = l;
        this.u = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d96);
        this.w = new CompositeDisposable();
    }
}
