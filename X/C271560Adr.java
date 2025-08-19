package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.utils.DrawToNextReason;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Adr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271560Adr implements InterfaceC272500AfN {
    public final C271670Ae2 a;
    public final C1161304Zk b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC272500AfN
    public final AbstractC272200Aet IK0() {
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null) {
            return c271670Ae2.LIZJ;
        }
        return null;
    }

    @Override // X.InterfaceC272500AfN
    public final int getCurrentItem() {
        LiveVerticalViewPager liveVerticalViewPager;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && (liveVerticalViewPager = c271670Ae2.LJ) != null) {
            return liveVerticalViewPager.getCurrentItem();
        }
        return -1;
    }

    @Override // X.InterfaceC272500AfN
    public final void jT0() {
        AbstractC272200Aet abstractC272200Aet;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null) {
            abstractC272200Aet.LJJ();
        }
    }

    @Override // X.InterfaceC272500AfN
    public final InterfaceC275220Ajl Wj1() {
        C277150Ams c277150Ams;
        LiveVerticalViewPager liveVerticalViewPager;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && c271670Ae2.LJII != null && (((c277150Ams = c271670Ae2.LJII) == null || c277150Ams.getCount() != 0) && (liveVerticalViewPager = this.a.LJ) != null)) {
            Intrinsics.checkNotNull(liveVerticalViewPager);
            int currentItem = liveVerticalViewPager.getCurrentItem() + 1;
            if (currentItem >= 0) {
                C277150Ams c277150Ams2 = this.a.LJII;
                Intrinsics.checkNotNull(c277150Ams2);
                if (currentItem < c277150Ams2.getCount()) {
                    C277150Ams c277150Ams3 = this.a.LJII;
                    Intrinsics.checkNotNull(c277150Ams3);
                    return c277150Ams3.LJJII(currentItem);
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC272500AfN
    public final InterfaceC275220Ajl fL() {
        C277150Ams c277150Ams;
        LiveVerticalViewPager liveVerticalViewPager;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && c271670Ae2.LJII != null && (((c277150Ams = c271670Ae2.LJII) == null || c277150Ams.getCount() != 0) && (liveVerticalViewPager = this.a.LJ) != null)) {
            Intrinsics.checkNotNull(liveVerticalViewPager);
            int currentItem = liveVerticalViewPager.getCurrentItem() - 1;
            if (currentItem >= 0) {
                C277150Ams c277150Ams2 = this.a.LJII;
                Intrinsics.checkNotNull(c277150Ams2);
                if (currentItem < c277150Ams2.getCount()) {
                    C277150Ams c277150Ams3 = this.a.LJII;
                    Intrinsics.checkNotNull(c277150Ams3);
                    return c277150Ams3.LJJII(currentItem);
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC272500AfN
    public final InterfaceC275220Ajl getCurrentFragment() {
        C277150Ams c277150Ams;
        C271670Ae2 c271670Ae2;
        LiveVerticalViewPager liveVerticalViewPager;
        C277150Ams c277150Ams2;
        C271670Ae2 c271670Ae22 = this.a;
        if (c271670Ae22 == null || c271670Ae22.LJII == null || (((c277150Ams = c271670Ae22.LJII) != null && c277150Ams.getCount() == 0) || (liveVerticalViewPager = (c271670Ae2 = this.a).LJ) == null || (c277150Ams2 = c271670Ae2.LJII) == null)) {
            return null;
        }
        Intrinsics.checkNotNull(liveVerticalViewPager);
        return c277150Ams2.LJJII(liveVerticalViewPager.getCurrentItem());
    }

    @Override // X.InterfaceC272500AfN
    public final void nb1() {
        LiveVerticalViewPager liveVerticalViewPager;
        int currentItem;
        AbstractC272200Aet abstractC272200Aet;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && (liveVerticalViewPager = c271670Ae2.LJ) != null && (currentItem = liveVerticalViewPager.getCurrentItem()) >= 0) {
            C271670Ae2 c271670Ae22 = this.a;
            if (c271670Ae22 != null) {
                abstractC272200Aet = c271670Ae22.LIZJ;
            } else {
                abstractC272200Aet = null;
            }
            if (abstractC272200Aet instanceof InterfaceC1128504Mu) {
                InterfaceC272740Afl interfaceC272740Afl = c271670Ae22.LIZJ;
                Intrinsics.checkNotNull(interfaceC272740Afl, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.feed.IAutoPull");
                ((InterfaceC1128504Mu) interfaceC272740Afl).LJIIJ(currentItem, 1);
            }
        }
    }

    @Override // X.InterfaceC272500AfN
    public final void updateEnterRoomMonitor() {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        C04MS c04ms;
        InterfaceC1116404Id interfaceC1116404IdU3;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null) {
            interfaceC275220Ajl = c271670Ae2.LJJIIZ;
        } else {
            interfaceC275220Ajl = null;
        }
        if (interfaceC275220Ajl instanceof C04MS) {
            if (C273490Agy.LIZ.getValue().booleanValue() && (c04ms = (C04MS) this.a.LJJIIZ) != null && (interfaceC1116404IdU3 = c04ms.U3()) != null) {
                interfaceC1116404IdU3.notifyEndRoomByScroll();
            }
            InterfaceC275220Ajl interfaceC275220Ajl2 = this.a.LJJIIZ;
            if (interfaceC275220Ajl2 != null && (realAction = interfaceC275220Ajl2.getRealAction()) != null) {
                realAction.updateEnterRoomMonitor();
            }
        }
    }

    @Override // X.InterfaceC272500AfN
    public final List<FeedItem> B2() {
        List<FeedItem> listB2;
        AbstractC272200Aet abstractC272200Aet;
        List<FeedItem> listLJJII;
        AbstractC272200Aet abstractC272200Aet2;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 == null || c271670Ae2.LIZJ == null) {
            return null;
        }
        if (c271670Ae2 != null && (abstractC272200Aet2 = c271670Ae2.LIZJ) != null) {
            listB2 = abstractC272200Aet2.B2();
        } else {
            listB2 = null;
        }
        C271670Ae2 c271670Ae22 = this.a;
        if (c271670Ae22 != null && (abstractC272200Aet = c271670Ae22.LIZJ) != null && (listLJJII = abstractC272200Aet.LJJII()) != null && (!listLJJII.isEmpty()) && listB2 != null) {
            ArrayList arrayList = new ArrayList(listB2);
            arrayList.addAll(listLJJII);
            return arrayList;
        }
        AbstractC272200Aet abstractC272200Aet3 = this.a.LIZJ;
        if (abstractC272200Aet3 == null) {
            return null;
        }
        return abstractC272200Aet3.B2();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    @Override // X.InterfaceC272500AfN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IR0() {
        /*
            r5 = this;
            X.04Zk r1 = r5.b
            if (r1 == 0) goto L9c
            java.lang.String r0 = "RoomSessionTaskConst_live_room_container_data"
            com.bytedance.android.livesdk.room.data.LiveContext r1 = r1.LIZIZ(r0)
            X.0AeO r1 = (X.C271890AeO) r1
        Lc:
            X.0Ae2 r0 = r5.a
            if (r0 == 0) goto L72
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager r4 = r0.LJ
            if (r4 == 0) goto L72
            boolean r0 = r1.LJIJI
            r3 = 0
            if (r0 == 0) goto L8d
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 == 0) goto L8d
            X.0Ah6 r0 = X.C273570Ah6.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8d
        L2d:
            X.0Ae2 r0 = r5.a
            boolean r0 = r0.LJIILIIL
            if (r0 != 0) goto L6f
            boolean r0 = r1.LJIIJJI
            r0 = r0 ^ 1
            if (r0 == 0) goto L6f
            com.bytedance.android.livesdk.config.FASTMATCH_OPTIMIZE_V2_ENABLE r0 = com.bytedance.android.livesdk.config.FASTMATCH_OPTIMIZE_V2_ENABLE.INSTANCE
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.LiveFastMatchOptV2Config r0 = (com.bytedance.android.livesdk.config.LiveFastMatchOptV2Config) r0
            boolean r0 = r0.slideOptEnable()
            if (r0 != 0) goto L6b
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto L6b
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            boolean r0 = r2 instanceof X.C274770Aj2
            if (r0 == 0) goto L7e
            X.0Aj2 r2 = (X.C274770Aj2) r2
            java.lang.String r0 = r2.LIZJ
            java.lang.String r1 = "true"
            if (r0 == 0) goto L73
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L73
        L6b:
            com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            r3 = 1
        L6f:
            r4.setEnabled(r3)
        L72:
            return
        L73:
            java.lang.String r0 = r2.LJIIIZ
            if (r0 == 0) goto L7e
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L7e
            goto L6b
        L7e:
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            boolean r0 = r0.isInteracting()
            if (r0 != 0) goto L6f
            goto L6b
        L8d:
            boolean r0 = r1.LJIJI
            if (r0 == 0) goto L2d
            boolean r0 = r1.LJIIL
            if (r0 != 0) goto L6f
            boolean r0 = X.C279790Ar8.gl1()
            if (r0 == 0) goto L6f
            goto L2d
        L9c:
            r1 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271560Adr.IR0():void");
    }

    @Override // X.InterfaceC272500AfN
    public final void EK0(boolean z) {
        LiveVerticalViewPager liveVerticalViewPager;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && c271670Ae2.LJ != null && (liveVerticalViewPager = c271670Ae2.LJ) != null) {
            liveVerticalViewPager.setCanScrollByRecord(z);
        }
    }

    @Override // X.InterfaceC272500AfN
    public final void Bi(FeedItem feedItem) {
        AbstractC272200Aet abstractC272200Aet;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null && !c271670Ae2.LJJIFFI && abstractC272200Aet.size() > 1) {
            if (feedItem != null) {
                if (feedItem.type == 22) {
                    abstractC272200Aet.LJJIJLIJ(feedItem);
                    return;
                }
                if (feedItem.needLogWhenRemove && !TextUtils.isEmpty(feedItem.getFeedbackId())) {
                    C271670Ae2 c271670Ae22 = this.a;
                    DrawToNextReason drawToNextReason = DrawToNextReason.FEEDBACK;
                    c271670Ae22.getClass();
                    Intrinsics.checkNotNullParameter(drawToNextReason, "<set-?>");
                    c271670Ae22.LJJIL = drawToNextReason;
                    C271670Ae2 c271670Ae23 = this.a;
                    String feedbackId = feedItem.getFeedbackId();
                    Intrinsics.checkNotNullExpressionValue(feedbackId, "getFeedbackId(...)");
                    c271670Ae23.getClass();
                    c271670Ae23.LJJIZ = feedbackId;
                    feedItem.needLogWhenRemove = false;
                }
            }
            abstractC272200Aet.LJJIL(feedItem);
        }
    }

    @Override // X.InterfaceC272500AfN
    public final void V41(boolean z) {
        LiveVerticalViewPager liveVerticalViewPager;
        IOverScrollDecor iOverScrollDecor;
        boolean z2;
        LiveVerticalViewPager liveVerticalViewPager2;
        C271670Ae2 c271670Ae2 = this.a;
        boolean z3 = true;
        if (c271670Ae2 != null && (iOverScrollDecor = c271670Ae2.LJIIIZ) != null) {
            if (z) {
                iOverScrollDecor.setRefreshEnable(false);
            } else {
                if (c271670Ae2.LJIILL && (liveVerticalViewPager2 = c271670Ae2.LJ) != null && liveVerticalViewPager2.getCurrentItem() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iOverScrollDecor.setRefreshEnable(z2);
            }
        }
        C271670Ae2 c271670Ae22 = this.a;
        if (c271670Ae22 != null) {
            if (z) {
                LiveSwipeRefreshLayout liveSwipeRefreshLayout = c271670Ae22.LJI;
                if (liveSwipeRefreshLayout != null) {
                    liveSwipeRefreshLayout.setEnabled(false);
                    return;
                }
                return;
            }
            LiveSwipeRefreshLayout liveSwipeRefreshLayout2 = c271670Ae22.LJI;
            if (liveSwipeRefreshLayout2 == null) {
                return;
            }
            if (!c271670Ae22.LJIILLIIL || (liveVerticalViewPager = c271670Ae22.LJ) == null || liveVerticalViewPager.getCurrentItem() != 0) {
                z3 = false;
            }
            liveSwipeRefreshLayout2.setEnabled(z3);
        }
    }

    public C271560Adr(C271670Ae2 c271670Ae2, C1161304Zk c1161304Zk) {
        this.a = c271670Ae2;
        this.b = c1161304Zk;
    }

    @Override // X.InterfaceC272500AfN
    public final void H8(long j, ExternalRoomExitReason externalRoomExitReason) {
        AbstractC272200Aet abstractC272200Aet;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null && abstractC272200Aet.size() > 1) {
            abstractC272200Aet.LJJIZ(j);
        }
        if (externalRoomExitReason == ExternalRoomExitReason.USER_PROACTIVE_LEAVE) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                iHostBusiness.onDislikeRoom(j);
            }
            C271670Ae2 c271670Ae22 = this.a;
            if (c271670Ae22 != null) {
                DrawToNextReason drawToNextReason = DrawToNextReason.DISLIKE;
                Intrinsics.checkNotNullParameter(drawToNextReason, "<set-?>");
                c271670Ae22.LJJIL = drawToNextReason;
            }
        }
    }

    @Override // X.InterfaceC272500AfN
    public final void pf1(FeedItem feedItem, Room room, Bundle bundle, long j) {
        C275840Akl c275840Akl;
        C1161304Zk c1161304Zk;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && !c271670Ae2.LJJIFFI && c271670Ae2.LIZJ != null && (c275840Akl = c271670Ae2.LIZLLL) != null && !c275840Akl.Zk1(j) && (c1161304Zk = this.b) != null) {
            if (feedItem != null && feedItem.type == 22) {
                int i = c1161304Zk.LJIILL + 1;
                AbstractC272200Aet abstractC272200Aet = this.a.LIZJ;
                if (abstractC272200Aet != null) {
                    abstractC272200Aet.LJJIIJZLJL(feedItem, room, bundle, i);
                    return;
                }
                return;
            }
            AbstractC272200Aet abstractC272200Aet2 = this.a.LIZJ;
            if (abstractC272200Aet2 == null) {
                return;
            }
            abstractC272200Aet2.LJJIIZ(feedItem, room, bundle, Long.valueOf(j));
        }
    }

    @Override // X.InterfaceC272500AfN
    public final void replaceFeedItems(int i, List<? extends FeedItem> list, List<? extends FeedItem> list2, final InterfaceC272720Afj callback) {
        final C1161304Zk c1161304Zk;
        AbstractC272200Aet abstractC272200Aet;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && c271670Ae2.LIZJ != null && (c1161304Zk = this.b) != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null) {
            abstractC272200Aet.LJJJ(c1161304Zk.LJIILL, i, list, list2, new InterfaceC279390AqU() { // from class: X.0Aen
                @Override // X.InterfaceC279390AqU
                public final void LIZIZ() {
                    InterfaceC275220Ajl interfaceC275220AjlLJJII;
                    C277150Ams c277150Ams = this.a.LJII;
                    if (c277150Ams != null) {
                        int count = c277150Ams.getCount();
                        int i2 = c1161304Zk.LJIILL;
                        if (i2 + 1 < count) {
                            C271670Ae2 c271670Ae22 = this.a;
                            c271670Ae22.LJJI = i2 + 1;
                            C277150Ams c277150Ams2 = c271670Ae22.LJII;
                            if (c277150Ams2 != null && (interfaceC275220AjlLJJII = c277150Ams2.LJJII(i2 + 1)) != null) {
                                this.a.LJJI = -1;
                                interfaceC275220AjlLJJII.getRealAction().preFetchRoomInfo(false);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC279390AqU
                public final void LIZ(String itemIds) {
                    Intrinsics.checkNotNullParameter(itemIds, "itemIds");
                    callback.LIZ(itemIds);
                }

                @Override // X.InterfaceC279390AqU
                public final void onFail(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    callback.onFail(msg);
                }

                @Override // X.InterfaceC279390AqU
                public final void onSuccess(List<? extends FeedItem> currentItemList) {
                    Intrinsics.checkNotNullParameter(currentItemList, "currentItemList");
                    callback.onSuccess(currentItemList);
                }
            });
        }
    }

    @Override // X.InterfaceC272500AfN
    public final void H5(FeedItem feedItem, Room room, Bundle bundle, Long l, int i, Function1<? super Boolean, Unit> function1) {
        Boolean boolValueOf;
        int i2;
        AbstractC272200Aet abstractC272200Aet;
        C271670Ae2 c271670Ae2 = this.a;
        if (c271670Ae2 != null && !c271670Ae2.LJJIFFI) {
            C271890AeO c271890AeO = null;
            if (c271670Ae2 != null && c271670Ae2.LIZJ != null && l != null) {
                long jLongValue = l.longValue();
                C275840Akl c275840Akl = this.a.LIZLLL;
                if (c275840Akl != null) {
                    boolValueOf = Boolean.valueOf(c275840Akl.Zk1(jLongValue));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    C1161304Zk c1161304Zk = this.b;
                    if (c1161304Zk != null) {
                        c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
                    }
                    if (feedItem != null && feedItem.type == 100001) {
                        if (c271890AeO == null || c271890AeO.LJIILL == null) {
                            C1161304Zk c1161304Zk2 = this.b;
                            if (c1161304Zk2 != null) {
                                i2 = c1161304Zk2.LJIILL;
                            } else {
                                i2 = -1;
                            }
                            if (i2 < i) {
                                AbstractC272200Aet abstractC272200Aet2 = this.a.LIZJ;
                                Intrinsics.checkNotNull(abstractC272200Aet2);
                                if (i <= abstractC272200Aet2.size() && (abstractC272200Aet = this.a.LIZJ) != null) {
                                    abstractC272200Aet.LJJIIZI(feedItem, room, bundle, i, function1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
