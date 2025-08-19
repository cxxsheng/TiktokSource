package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.LinkedRoomPage;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraPage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1889607Ln extends PagerAdapter {
    public final DataCenter a;
    public final ITabView.Scene b;
    public final Function0<Unit> c;
    public final List<C1889807Lp> d;
    public final Map<Integer, ITabView> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.d).size();
    }

    public final boolean LJJI() {
        List<C1889807Lp> listLJJ = LJJ();
        if (Intrinsics.areEqual(this.d, listLJJ)) {
            return false;
        }
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(listLJJ);
        return true;
    }

    public final void LJJIFFI() {
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(LJJ());
    }

    public final List<C1889807Lp> LJJ() {
        String title;
        VSLinkedRoomInfo vSLinkedRoomInfo;
        String str;
        IRoom iRoomLJ = C1883907Ji.LJ(this.a);
        ArrayList arrayList = new ArrayList();
        if (RoomKt.LIZ(iRoomLJ)) {
            ITabView.TabType tabType = ITabView.TabType.TYPE_MULTI_CAMERA;
            EpisodeExtraInfo episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ);
            if (episodeExtraInfoLIZ == null || (str = episodeExtraInfoLIZ.cameraInfosTableTitle) == null) {
                str = "更多机位";
            }
            arrayList.add(new C1889807Lp(tabType, str));
        }
        if (C1883907Ji.LIZIZ(iRoomLJ)) {
            ITabView.TabType tabType2 = ITabView.TabType.TYPE_LINKED_ROOM;
            EpisodeExtraInfo episodeExtraInfoLIZ2 = C1883907Ji.LIZ(iRoomLJ);
            if (episodeExtraInfoLIZ2 == null || (vSLinkedRoomInfo = episodeExtraInfoLIZ2.vsLinkedRoomInfo) == null || (title = vSLinkedRoomInfo.getTitle()) == null) {
                title = "相关直播";
            }
            arrayList.add(new C1889807Lp(tabType2, title));
        }
        return arrayList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return ((C1889807Lp) ((ArrayList) this.d).get(i)).LIZIZ;
    }

    public final void onPageSelected(int i) {
        ITabView iTabView = (ITabView) ((LinkedHashMap) this.e).get(Integer.valueOf(i));
        if (iTabView != null) {
            iTabView.onVisible();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Intrinsics.areEqual(p0, p1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        ITabView linkedRoomPage;
        Intrinsics.checkNotNullParameter(container, "container");
        int i2 = C1889707Lo.LIZ[((C1889807Lp) ((ArrayList) this.d).get(i)).LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                linkedRoomPage = new MultiCameraPage(container, this.a, this.b, this.c);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            linkedRoomPage = new LinkedRoomPage(container, this.a, this.b, this.c);
        }
        OverScrollRecyclerView overScrollRecyclerViewView = linkedRoomPage.view();
        container.addView(overScrollRecyclerViewView);
        linkedRoomPage.LIZIZ();
        this.e.put(Integer.valueOf(i), linkedRoomPage);
        return overScrollRecyclerViewView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        ITabView iTabViewRemove = this.e.remove(Integer.valueOf(i));
        if (iTabViewRemove != null) {
            iTabViewRemove.onDestroy();
        }
    }

    public C1889607Ln(DataCenter dataCenter, ITabView.Scene scene, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.a = dataCenter;
        this.b = scene;
        this.c = dismissAction;
        this.d = new ArrayList();
        this.e = new LinkedHashMap();
    }
}
