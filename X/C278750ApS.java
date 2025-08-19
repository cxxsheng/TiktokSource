package X;

import Y.AConsumerS94S0100000_6;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0ApS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C278750ApS {
    public static final int LIZJ;
    public static volatile C278750ApS LIZLLL;
    public boolean LIZ;
    public InterfaceC278760ApT LIZIZ;

    static {
        int i;
        if (LiveFlavorUtils.isDouyin) {
            i = 1;
        } else {
            i = -1;
        }
        LIZJ = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r3
      0x0037: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:12:0x0034, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LIZ(java.util.Map<java.lang.String, java.lang.String> r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L32
            java.lang.String r1 = "enter_from_merge"
            boolean r0 = r5.containsKey(r1)
            if (r0 == 0) goto L32
            java.lang.Object r3 = r5.get(r1)
            java.lang.String r3 = (java.lang.String) r3
        L10:
            java.lang.String r1 = "enter_method"
            boolean r0 = r5.containsKey(r1)
            if (r0 == 0) goto L37
            java.lang.Object r2 = r5.get(r1)
            java.lang.String r2 = (java.lang.String) r2
        L1e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "-"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L32:
            java.lang.String r3 = "live_merge"
            if (r5 == 0) goto L37
            goto L10
        L37:
            java.lang.String r2 = "live_cover"
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278750ApS.LIZ(java.util.Map):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a A[PHI: r2
      0x003a: PHI (r2v1 java.lang.Object) = (r2v0 java.lang.Object), (r2v3 java.lang.Object) binds: [B:18:0x0037, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LIZJ(java.util.Map r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L35
            java.lang.String r1 = "enter_from_merge"
            boolean r0 = r4.containsKey(r1)
            if (r0 == 0) goto L35
            java.lang.Object r2 = r4.get(r1)
        Le:
            java.lang.String r1 = "enter_method"
            boolean r0 = r4.containsKey(r1)
            if (r0 == 0) goto L3a
            java.lang.Object r1 = r4.get(r1)
        L1a:
            java.lang.String r0 = "discover_page"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            java.lang.String r0 = "draw_more"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L32
            java.lang.String r0 = "living_icon"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3d
        L32:
            java.lang.String r0 = "enter_auto_from_discover_refresh"
            return r0
        L35:
            java.lang.String r2 = "live_merge"
            if (r4 == 0) goto L3a
            goto Le
        L3a:
            java.lang.String r1 = "live_cover"
            goto L1a
        L3d:
            java.lang.String r0 = "visual_search_result"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L50
            java.lang.String r0 = "live_cell"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            java.lang.String r0 = "enter_auto_visual_search_result_live_cell_refresh"
            return r0
        L50:
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.isDouyin
            if (r0 == 0) goto L57
            java.lang.String r0 = "enter_auto_feed_draw_refresh"
            return r0
        L57:
            java.lang.String r0 = "enter_auto"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278750ApS.LIZJ(java.util.Map):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LIZIZ(java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            r7 = this;
            X.0ofQ r0 = X.C1606010rmm.LIZIZ
            java.lang.String r6 = "https://webcast.amemv.com/webcast/feed/?channel_id=21&style=3"
            r1 = 0
            r4 = 0
            if (r0 == 0) goto L9d
            X.0ofQ r0 = X.C1606010rmm.LIZIZ
            com.bytedance.android.livehostapi.business.IHostFeed r0 = r0.LJIJ()
            if (r0 == 0) goto L9d
            X.0ofQ r0 = X.C1606010rmm.LIZIZ
            com.bytedance.android.livehostapi.business.IHostFeed r5 = r0.LJIJ()
            int r0 = X.C278750ApS.LIZJ
            long r2 = (long) r0
            java.util.Map r3 = r5.getFeedTab(r2)
            if (r3 != 0) goto L20
            return r6
        L20:
            java.lang.String r2 = "feed_url"
            java.lang.Object r0 = r3.get(r2)
            boolean r0 = r0 instanceof java.lang.String
            if (r0 == 0) goto Laf
            java.lang.Object r5 = r3.get(r2)
            java.lang.String r5 = (java.lang.String) r5
        L30:
            java.lang.String r2 = "feed_style"
            java.lang.Object r0 = r3.get(r2)
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto L46
            java.lang.Object r0 = r3.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L46
            int r4 = r0.intValue()
        L46:
            if (r8 == 0) goto Lad
            java.lang.String r2 = "enter_from_merge"
            boolean r0 = r8.containsKey(r2)
            if (r0 == 0) goto Lab
            java.lang.Object r3 = r8.get(r2)
            java.lang.String r3 = (java.lang.String) r3
        L56:
            java.lang.String r2 = "enter_method"
            boolean r0 = r8.containsKey(r2)
            if (r0 == 0) goto L64
            java.lang.Object r1 = r8.get(r2)
            java.lang.String r1 = (java.lang.String) r1
        L64:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lad
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lad
            X.0AoR r0 = com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.live.model.LiveConvergeInnerUrl.Companion
            r0.getClass()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.live.model.LiveConvergeInnerUrl r1 = X.C278120AoR.LIZ(r3, r1)
            if (r1 == 0) goto Lad
            boolean r0 = r1.isValid()
            if (r0 == 0) goto Lad
            java.lang.String r1 = r1.getInnerUrl()
        L85:
            java.lang.String r2 = X.C277990AoE.LIZ(r1, r8)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)
            if (r0 != 0) goto L9d
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L9d:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto Laa
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.isDouyin
            if (r0 == 0) goto Lb1
            r0 = 3
            if (r4 == r0) goto Lb1
        Laa:
            return r6
        Lab:
            r3 = r1
            goto L56
        Lad:
            r1 = r5
            goto L85
        Laf:
            r5 = r1
            goto L30
        Lb1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278750ApS.LIZIZ(java.util.Map):java.lang.String");
    }

    public final boolean LIZLLL(Map<String, String> map, InterfaceC278760ApT interfaceC278760ApT) {
        this.LIZIZ = interfaceC278760ApT;
        if (this.LIZ) {
            return true;
        }
        final String strLIZIZ = LIZIZ(map);
        if (strLIZIZ == null) {
            return false;
        }
        String strLIZ = LIZ(map);
        String strLIZJ = LIZJ(map);
        if (this.LIZ) {
            return false;
        }
        this.LIZ = true;
        C1713006gX.LIZLLL().getClass();
        ((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(strLIZIZ, 0L, strLIZJ, 0L, -1L, GeckoXAdapter.INVALID_BUCKET_ID, strLIZ).map(new Function() { // from class: X.0ApZ
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                String str = strLIZIZ;
                C288390BBy c288390BBy = (C288390BBy) obj;
                ArrayList arrayList = new ArrayList(c288390BBy.LIZIZ);
                InterfaceC278830Apa liveMinimizeService = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).getLiveMinimizeService();
                if (liveMinimizeService != null && liveMinimizeService.LIZJ() != null) {
                    FeedItem feedItem = new FeedItem();
                    feedItem.setRoom(liveMinimizeService.LIZJ());
                    arrayList.add(0, feedItem);
                    liveMinimizeService.LJ();
                }
                if (!Lists.isEmpty(arrayList)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        FeedItem feedItem2 = (FeedItem) it.next();
                        if (feedItem2 != null) {
                            if (feedItem2.item == null) {
                                try {
                                    feedItem2.item = feedItem2.getRoom();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ent8.fee328", "lam74fee5", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            int i = feedItem2.type;
                            if (i == 1 || i == 2) {
                                C0B2E c0b2e = feedItem2.item;
                                if (c0b2e instanceof Room) {
                                    Room room = (Room) c0b2e;
                                    room.setLog_pb(feedItem2.logPb);
                                    if (room.getOwner() != null) {
                                        room.getOwner().setLogPb(feedItem2.logPb);
                                    }
                                    room.setRequestId(feedItem2.resId);
                                }
                            }
                            R r = c288390BBy.LIZJ;
                            if (r != 0 && ((FeedExtra) r).LIZ() != null) {
                                feedItem2.logPb = ((FeedExtra) c288390BBy.LIZJ).LIZ().toString();
                            }
                        }
                    }
                }
                return new C278780ApV(arrayList, (FeedExtra) c288390BBy.LIZJ, str);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 431), new AConsumerS94S0100000_6(this, 432));
        return true;
    }
}
