package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005440cA7 implements InterfaceC1005820cAj {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static C1005470cAA LJ;
    public static NearbySyncData LJFF;
    public static LifeNoticeStruct LJI;
    public static PthreadTimer LJII;
    public static final C1005440cA7 LIZ = new C1005440cA7();
    public static final CopyOnWriteArrayList<InterfaceC999270c0A> LIZLLL = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<NearbySyncData> LJIIIIZZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC1005820cAj
    public final String getTag() {
        return "diamond";
    }

    public static void LIZIZ(int i, C1005470cAA c1005470cAA, NearbySyncData nearbySyncData) {
        if (c1005470cAA.LIZLLL == 2) {
            C998770bzM c998770bzM = C998760bzL.LIZ;
            C998770bzM c998770bzM2 = new C998770bzM(i, nearbySyncData.getServiceTimeStamp() + C998760bzL.LIZJ, 2);
            c998770bzM2.LJI(nearbySyncData.isInNearbyTabWhenReceived());
            C998760bzL.LIZLLL(c998770bzM2);
        }
        Iterator<InterfaceC999270c0A> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LJJJLL(i, c1005470cAA, nearbySyncData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    @Override // X.InterfaceC1005820cAj
    public final void LIZ(String str, NearbySyncData syncData, LifeNoticeStruct noticeStruct) {
        boolean z;
        String strLIZ;
        String strLIZIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        Intrinsics.checkNotNullParameter(noticeStruct, "noticeStruct");
        syncData.setInNearbyTabWhenReceived(NearbyServiceImpl.LIZIZ().LLJJJJ());
        int noticeType = noticeStruct.getNoticeType();
        String strLIZ3 = null;
        String strFromJson = ProfileManager.VERSION;
        if (noticeType != 1) {
            if (noticeType == 2) {
                String strLIZJ = C1005810cAi.LIZJ(noticeStruct.getCacheSource());
                if (str != null && str.length() != 0) {
                    try {
                        C1005470cAA c1005470cAA = (C1005470cAA) C09E0.LIZ().fromJson(str, C1005470cAA.class);
                        if (c1005470cAA == null) {
                            C1005460cA9.LIZIZ(syncData, 0, "data_invalid_deserialize_failed", strLIZJ);
                            return;
                        }
                        c1005470cAA.LIZLLL = noticeStruct.getNoticeType();
                        String strLIZIZ2 = c1005470cAA.LIZIZ();
                        if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
                            int iLIZ = C1005460cA9.LIZ(c1005470cAA.LIZ());
                            if (iLIZ == 0) {
                                C1005460cA9.LIZIZ(syncData, 0, "data_invalid_invalid_action", strLIZJ);
                                return;
                            }
                            C1005470cAA c1005470cAA2 = LJ;
                            if (c1005470cAA2 != null && c1005470cAA2.LIZLLL != 2 && Intrinsics.areEqual("leave", c1005470cAA.LIZ())) {
                                return;
                            }
                            Integer numValueOf = Integer.valueOf(iLIZ);
                            HashMap mapLIZ = C1005540cAH.LIZ(syncData, String.valueOf(syncData.getClientCallbackTimestamp() - syncData.getPublishTimestamp()), strLIZJ);
                            mapLIZ.put("position", ProfileManager.VERSION);
                            boolean zIsInNearbyTabWhenReceived = syncData.isInNearbyTabWhenReceived();
                            String str2 = ProfileManager.VERSION;
                            if (!zIsInNearbyTabWhenReceived) {
                                str2 = "0";
                            }
                            mapLIZ.put("in_nearby_tab", str2);
                            String strLIZIZ3 = c1005470cAA.LIZIZ();
                            if (strLIZIZ3 == null) {
                                strLIZIZ3 = "";
                            }
                            mapLIZ.put("poi_id", strLIZIZ3);
                            C1005540cAH.LIZIZ(1, numValueOf, "poi_shop_client_tcvd_result", null, mapLIZ);
                            LJ = c1005470cAA;
                            LJFF = syncData;
                            LIZJ = true;
                            LJI = noticeStruct;
                        } else {
                            C1005460cA9.LIZIZ(syncData, 0, "data_invalid_empty_poi_id", strLIZJ);
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.sky.nea55", "chanddes2sho1me", "java/lang/Throwable", ProfileManager.VERSION);
                        C1005460cA9.LIZIZ(syncData, 0, "data_invalid_deserialize_failed", strLIZJ);
                        return;
                    }
                } else {
                    C1005460cA9.LIZIZ(syncData, 0, "data_invalid_empty_data", strLIZJ);
                    return;
                }
            } else {
                return;
            }
        } else {
            C1005470cAA c1005470cAA3 = LJ;
            if (c1005470cAA3 != null && c1005470cAA3.LIZLLL == 2) {
                z = true;
            } else {
                z = false;
            }
            String str3 = "enter";
            if (z) {
                if (c1005470cAA3 != null) {
                    strLIZ2 = c1005470cAA3.LIZ();
                } else {
                    strLIZ2 = null;
                }
                if (Intrinsics.areEqual("enter", strLIZ2)) {
                    return;
                }
            }
            if (str != null && str.length() != 0) {
                try {
                    strFromJson = C09E0.LIZ().fromJson(str, LifeMallMessageStruct.class);
                    if (strFromJson != 0) {
                        LifeMallMessageStruct lifeMallMessageStruct = (LifeMallMessageStruct) strFromJson;
                        NearbyBubbleStruct nearbyTabBubble = lifeMallMessageStruct.getNearbyTabBubble();
                        if (nearbyTabBubble != null && nearbyTabBubble.getTypeSafety() == 4) {
                            return;
                        }
                        C1005470cAA c1005470cAA4 = new C1005470cAA();
                        c1005470cAA4.LJ(lifeMallMessageStruct.getPoiId());
                        int action = lifeMallMessageStruct.getAction();
                        if (action != 1) {
                            if (action == 2) {
                                str3 = "leave";
                            } else {
                                str3 = null;
                            }
                        }
                        c1005470cAA4.LIZLLL(str3);
                        c1005470cAA4.LIZLLL = noticeStruct.getNoticeType();
                        c1005470cAA4.LIZJ(noticeStruct.getTimeStamp());
                        String strLIZIZ4 = c1005470cAA4.LIZIZ();
                        if (strLIZIZ4 != null && strLIZIZ4.length() != 0 && (strLIZ = c1005470cAA4.LIZ()) != null && strLIZ.length() != 0) {
                            C1005470cAA c1005470cAA5 = LJ;
                            if (c1005470cAA5 != null && c1005470cAA5.LIZLLL == 1) {
                                String strLIZIZ5 = c1005470cAA4.LIZIZ();
                                C1005470cAA c1005470cAA6 = LJ;
                                if (c1005470cAA6 != null) {
                                    strLIZIZ = c1005470cAA6.LIZIZ();
                                } else {
                                    strLIZIZ = null;
                                }
                                if (Intrinsics.areEqual(strLIZIZ5, strLIZIZ)) {
                                    String strLIZ4 = c1005470cAA4.LIZ();
                                    C1005470cAA c1005470cAA7 = LJ;
                                    if (c1005470cAA7 != null) {
                                        strLIZ3 = c1005470cAA7.LIZ();
                                    }
                                    if (Intrinsics.areEqual(strLIZ4, strLIZ3)) {
                                        return;
                                    }
                                }
                            }
                            C1005470cAA c1005470cAA8 = LJ;
                            if ((c1005470cAA8 == null || c1005470cAA8.LIZLLL == 1 || !Intrinsics.areEqual("leave", c1005470cAA4.LIZ())) && C1005460cA9.LIZ(c1005470cAA4.LIZ()) != 0) {
                                LJ = c1005470cAA4;
                                LJFF = syncData;
                                LIZJ = true;
                                LJI = noticeStruct;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.fu.sky.nea55", "chanddes2malme", "java/lang/Throwable", strFromJson);
                    return;
                }
            } else {
                return;
            }
        }
        PthreadTimer pthreadTimer = LJII;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        final C1005470cAA c1005470cAA9 = LJ;
        final NearbySyncData nearbySyncData = LJFF;
        if (nearbySyncData != null) {
            final LifeNoticeStruct lifeNoticeStruct = LJI;
            if (c1005470cAA9 != null && c1005470cAA9.LIZLLL == 2) {
                LJIIIIZZ.add(nearbySyncData);
            }
            PthreadTimer pthreadTimer2 = new PthreadTimer("NearbyDiamondPoiCardStateManager");
            LJII = pthreadTimer2;
            pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.0cA8
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    String strLIZ5;
                    Integer cacheSource;
                    C1005440cA7.LJII = null;
                    C1005470cAA c1005470cAA10 = c1005470cAA9;
                    if (c1005470cAA10 != null) {
                        strLIZ5 = c1005470cAA10.LIZ();
                    } else {
                        strLIZ5 = null;
                    }
                    if (Intrinsics.areEqual(strLIZ5, "enter")) {
                        C1005440cA7 c1005440cA7 = C1005440cA7.LIZ;
                        C1005440cA7.LIZIZ(1, c1005470cAA9, nearbySyncData);
                    } else if (Intrinsics.areEqual(strLIZ5, "leave")) {
                        C1005440cA7 c1005440cA72 = C1005440cA7.LIZ;
                        C1005440cA7.LIZIZ(2, c1005470cAA9, nearbySyncData);
                    }
                    CopyOnWriteArrayList<NearbySyncData> copyOnWriteArrayList = C1005440cA7.LJIIIIZZ;
                    copyOnWriteArrayList.remove(nearbySyncData);
                    Iterator<NearbySyncData> it = copyOnWriteArrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        NearbySyncData next = it.next();
                        Intrinsics.checkNotNull(next);
                        LifeNoticeStruct lifeNoticeStruct2 = lifeNoticeStruct;
                        if (lifeNoticeStruct2 != null) {
                            cacheSource = lifeNoticeStruct2.getCacheSource();
                        } else {
                            cacheSource = null;
                        }
                        C1005460cA9.LIZIZ(next, 0, "frequency_disable", C1005810cAi.LIZJ(cacheSource));
                    }
                    C1005440cA7.LJIIIIZZ.clear();
                }
            }, 200L);
        }
    }
}
