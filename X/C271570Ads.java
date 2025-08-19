package X;

import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.utils.LivePreLoadMoreStrategy;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* renamed from: X.0Ads, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271570Ads {
    public static int LIZJ() {
        boolean z;
        int iLIZ;
        int i = LivePreLoadMoreStrategy.LIZ;
        if (i > 0 && (i & 1) > 0 && (i & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = LivePreLoadMoreStrategy.LIZJ;
            if (i2 <= 0) {
                return 2;
            }
            return i2;
        }
        C939360aRX value = CoreSettingKeys.LIVE_FEED_PRELOAD.getValue();
        if (value == null || (iLIZ = value.LIZ()) <= 0) {
            return 2;
        }
        return iLIZ;
    }

    public static boolean LIZ(C271670Ae2 c271670Ae2, C1161304Zk c1161304Zk) {
        InterfaceC275220Ajl interfaceC275220AjlLJJII;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientPlayer;
        if (C272560AfT.LIZ.LIZIZ() != 1 || !C272560AfT.LIZIZ.LIZJ() || c1161304Zk.LJIILL != 0 || (interfaceC275220AjlLJJII = c271670Ae2.LJII.LJJII(0)) == null || (iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlLJJII.getRealAction().roomPlayerContext()) == null || (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) == null) {
            return true;
        }
        return Boolean.TRUE.equals(iLivePlayerClientPlayer.getEventHub().getFirstFrame().getValue());
    }

    public static void LIZLLL(C271890AeO c271890AeO, C271670Ae2 c271670Ae2, C1161304Zk c1161304Zk, boolean z, String str) {
        boolean zAl1;
        int currentItem;
        boolean zAl12;
        int personalizedUnreadCount;
        InterfaceC272740Afl interfaceC272740Afl = c271670Ae2.LIZJ;
        if (interfaceC272740Afl != null && (interfaceC272740Afl instanceof InterfaceC273300Agf)) {
            ((InterfaceC273300Agf) interfaceC272740Afl).LJIIL(z);
        }
        int currentItem2 = c271670Ae2.LJ.getCurrentItem();
        if (currentItem2 < 0) {
            return;
        }
        int personalizedUnreadCount2 = 0;
        if (C273540Ah3.LIZ.getValue().LJII()) {
            LiveVerticalViewPager liveVerticalViewPager = c271670Ae2.LJ;
            if (liveVerticalViewPager != null && (currentItem = liveVerticalViewPager.getCurrentItem()) >= 0) {
                int iLIZLLL = C275180Ajh.LIZLLL();
                C279790Ar8 c279790Ar8 = c271890AeO.LJIILL;
                if (LiveLandscapeSlideConfig.isSettingExtEnable() && c279790Ar8 != null) {
                    zAl12 = c279790Ar8.al1(iLIZLLL);
                } else {
                    zAl12 = false;
                }
                InterfaceC272740Afl interfaceC272740Afl2 = c271670Ae2.LIZJ;
                if (interfaceC272740Afl2 instanceof ILiveRoomPersonalizedBackup) {
                    personalizedUnreadCount = ((ILiveRoomPersonalizedBackup) interfaceC272740Afl2).getPersonalizedUnreadCount();
                } else {
                    personalizedUnreadCount = 0;
                }
                C277150Ams c277150Ams = c271670Ae2.LJII;
                if ((c277150Ams != null && (c277150Ams.getCount() - personalizedUnreadCount) - currentItem <= iLIZLLL) || zAl12) {
                    LIZIZ(c1161304Zk, c271670Ae2, c271890AeO.LJIILL, null, c271890AeO.LJIJI, currentItem);
                    ((InterfaceC272860Afx) c1161304Zk.LIZ(InterfaceC272860Afx.class)).WY();
                    HashMap map = new HashMap();
                    map.put("loadmore_type", "smart_loadmore");
                    map.put("status", ProfileManager.VERSION);
                    C2359291HGy.LIZLLL().sendLog("livesdk_inner_feed_loadmore", map, new C274780Aj3(), Room.class);
                    return;
                }
                return;
            }
            return;
        }
        C279790Ar8 c279790Ar82 = c271890AeO.LJIILL;
        int iLIZJ = LIZJ();
        if (LiveLandscapeSlideConfig.isSettingExtEnable() && c279790Ar82 != null) {
            zAl1 = c279790Ar82.al1(iLIZJ);
        } else {
            zAl1 = false;
        }
        InterfaceC272740Afl interfaceC272740Afl3 = c271670Ae2.LIZJ;
        if (interfaceC272740Afl3 instanceof ILiveRoomPersonalizedBackup) {
            personalizedUnreadCount2 = ((ILiveRoomPersonalizedBackup) interfaceC272740Afl3).getPersonalizedUnreadCount();
        }
        if (c271670Ae2.LJIJJLI.LIZ.LIZ()) {
            C277150Ams c277150Ams2 = c271670Ae2.LJII;
            if ((c277150Ams2 != null && c271670Ae2.LJIJJLI.LIZ((c277150Ams2.getCount() - personalizedUnreadCount2) - currentItem2, LIZJ(), str)) || zAl1) {
                LIZIZ(c1161304Zk, c271670Ae2, c271890AeO.LJIILL, null, c271890AeO.LJIJI, currentItem2);
                ((InterfaceC272860Afx) c1161304Zk.LIZ(InterfaceC272860Afx.class)).WY();
                return;
            }
            return;
        }
        C277150Ams c277150Ams3 = c271670Ae2.LJII;
        if ((c277150Ams3 == null || (c277150Ams3.getCount() - personalizedUnreadCount2) - currentItem2 > LIZJ()) && !zAl1) {
            return;
        }
        LIZIZ(c1161304Zk, c271670Ae2, c271890AeO.LJIILL, null, c271890AeO.LJIJI, currentItem2);
        ((InterfaceC272860Afx) c1161304Zk.LIZ(InterfaceC272860Afx.class)).WY();
    }

    public static void LIZIZ(C1161304Zk c1161304Zk, C271670Ae2 c271670Ae2, C279790Ar8 c279790Ar8, IOverScrollDecor iOverScrollDecor, boolean z, int i) {
        boolean z2;
        boolean z3;
        C273080AgJ c273080AgJ = C273080AgJ.LIZ;
        boolean z4 = false;
        if (c273080AgJ.getValue().LIZLLL() && c273080AgJ.getValue().LIZ()) {
            IOverScrollDecor iOverScrollDecor2 = c271670Ae2.LJIIIZ;
            if (C272560AfT.LIZJ(c1161304Zk.LJ, c1161304Zk.LJFF, false)) {
                InterfaceC272740Afl interfaceC272740Afl = c271670Ae2.LIZJ;
                if (interfaceC272740Afl instanceof ILoadMore) {
                    ((ILoadMore) interfaceC272740Afl).setLoadMoreCallback(new C271750AeA(c271670Ae2, iOverScrollDecor2, c1161304Zk));
                }
            }
        } else if (C272560AfT.LIZJ(c1161304Zk.LJ, c1161304Zk.LJFF, false)) {
            InterfaceC272740Afl interfaceC272740Afl2 = c271670Ae2.LIZJ;
            if (interfaceC272740Afl2 instanceof ILoadMore) {
                ((ILoadMore) interfaceC272740Afl2).setLoadMoreCallback(new C271750AeA(c271670Ae2, iOverScrollDecor, c1161304Zk));
            }
        }
        if (c279790Ar8 != null && c279790Ar8.el1().getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z5 = c271670Ae2.LIZJ instanceof InterfaceC272870Afy;
        if ((C279790Ar8.gl1() || z2) && z5) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C286110B3e.LIZ() && z && z5) {
            z4 = true;
        }
        if (!z3 && !z4) {
            if (c271670Ae2.LJIJJ.LIZIZ() && c271670Ae2.LJIJJ.LJFF(i, c271670Ae2.LIZJ)) {
                c271670Ae2.LJIJJ.LJII(i);
            } else {
                c271670Ae2.LIZJ.LJJIJ(i);
            }
        } else {
            ((InterfaceC272870Afy) c271670Ae2.LIZJ).LIZ(i);
        }
        c271670Ae2.LJIIJJI = 1;
    }
}
