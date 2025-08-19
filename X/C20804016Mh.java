package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20804016Mh extends C1627510sLS {
    public static final /* synthetic */ int l = 0;
    public String b;
    public String c;
    public String d;
    public LiveVerticalViewPager e;
    public C20538015Hz f;
    public C15C1 g;
    public FeedItem h;
    public boolean i;
    public InterfaceC1117404In j;
    public final C20804116Mi k = new InterfaceC1318170kIW() { // from class: X.16Mi
        @Override // X.InterfaceC1318170kIW
        public final void LIZ(C20538015Hz c20538015Hz) throws NumberFormatException {
            String str;
            String str2;
            String str3;
            long j;
            long id;
            Room room;
            long j2;
            String str4;
            String str5;
            FeedItem feedItem;
            Map<String, String> map;
            Map<String, String> map2;
            Map<String, String> map3;
            if (c20538015Hz != null) {
                C20804016Mh c20804016Mh = this.LIZ;
                LiveVerticalViewPager liveVerticalViewPager = c20804016Mh.e;
                if (liveVerticalViewPager != null && liveVerticalViewPager.getScrollState() == 1) {
                    return;
                }
                LiveVerticalViewPager liveVerticalViewPager2 = c20804016Mh.e;
                if (liveVerticalViewPager2 != null && liveVerticalViewPager2.getScrollState() == 2) {
                    return;
                }
                if (LiveLandscapeSlideConfig.isSettingExtEnable() && OrientationUtils.LJIIL()) {
                    ALogger.i("LiveLandScapeSlideExtUtil", "onInterceptShow is called. skip");
                    return;
                }
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                Room room2 = null;
                if (filter != null && (map3 = filter.getMap()) != null) {
                    str = map3.get("action_type");
                } else {
                    str = null;
                }
                c20804016Mh.d = str;
                if (filter != null && (map2 = filter.getMap()) != null) {
                    str2 = map2.get("enter_from_merge");
                } else {
                    str2 = null;
                }
                c20804016Mh.b = str2;
                if (filter != null && (map = filter.getMap()) != null) {
                    str3 = map.get("enter_method");
                } else {
                    str3 = null;
                }
                c20804016Mh.c = str3;
                if (c20804016Mh.f != null && c20804016Mh.g != null && (feedItem = c20804016Mh.h) != null && !c20804016Mh.i) {
                    c20804016Mh.al1(feedItem);
                }
                c20804016Mh.f = c20538015Hz;
                C15C1 reminderStyle = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getReminderStyle(c20538015Hz);
                if (reminderStyle == null) {
                    return;
                }
                c20804016Mh.g = reminderStyle;
                Room room3 = new Room();
                C20804516Mm c20804516Mm = reminderStyle.LJ;
                if (c20804516Mm != null && (str5 = c20804516Mm.LIZ) != null) {
                    j = Long.parseLong(str5);
                } else {
                    j = 0;
                }
                room3.setId(j);
                FeedItem feedItemCreate = FeedItem.create(22, room3);
                c20804016Mh.h = feedItemCreate;
                if (feedItemCreate != null) {
                    Room room4 = new Room();
                    C20804516Mm c20804516Mm2 = reminderStyle.LJ;
                    if (c20804516Mm2 != null && (str4 = c20804516Mm2.LIZ) != null) {
                        j2 = Long.parseLong(str4);
                    } else {
                        j2 = 0;
                    }
                    room4.setId(j2);
                    feedItemCreate.setRoom(room4);
                }
                FeedItem feedItem2 = c20804016Mh.h;
                InterfaceC1117404In interfaceC1117404In = c20804016Mh.j;
                if (interfaceC1117404In == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveRoomListener");
                    interfaceC1117404In = null;
                }
                if (feedItem2 != null) {
                    room2 = feedItem2.getRoom();
                }
                Bundle bundle = new Bundle();
                if (feedItem2 != null && (room = feedItem2.getRoom()) != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                bundle.putLong("live.intent.extra.ROOM_ID", id);
                interfaceC1117404In.JM(feedItem2, room2, bundle, 0L);
            }
        }
    };

    public final void al1(FeedItem feedItem) {
        if (feedItem == null) {
            return;
        }
        LiveVerticalViewPager liveVerticalViewPager = this.e;
        if (liveVerticalViewPager != null) {
            liveVerticalViewPager.setCanScroll(true);
        }
        InterfaceC1117404In interfaceC1117404In = this.j;
        if (interfaceC1117404In == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveRoomListener");
            interfaceC1117404In = null;
        }
        interfaceC1117404In.Bi(feedItem);
    }

    public final void bl1(LifecycleOwner owner) {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!LiveFlavorUtils.isDouyin || !new SSettingKey<Boolean>() { // from class: X.0OmC
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
            enterFromMerge = liveOntologyRecord.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        if (!Intrinsics.areEqual("homepage_hot", enterFromMerge)) {
            return;
        }
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).registerAntiAddictionObserver(owner, this.k);
    }

    public static void Zk1(boolean z, boolean z2) {
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).changeAntiAddictionStatus(Boolean.valueOf(z), Boolean.valueOf(z2));
    }
}
