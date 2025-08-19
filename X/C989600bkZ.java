package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card.CardContainerManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989600bkZ {
    public final NearbyFeedStyle LIZ;
    public final NearbyPageType LIZIZ;
    public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<InterfaceC989710bkk>> LIZJ;

    public final synchronized void LIZ(C980840bWR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC989710bkk> copyOnWriteArrayList = this.LIZJ.get(Integer.valueOf(listener.getSceneId()));
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList<InterfaceC989710bkk> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList2.add(listener);
            this.LIZJ.put(Integer.valueOf(listener.getSceneId()), copyOnWriteArrayList2);
        } else if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public final void LIZIZ(int i) {
        CopyOnWriteArrayList<InterfaceC989710bkk> copyOnWriteArrayList = this.LIZJ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC989710bkk> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    public final void LJFF(C989680bkh c989680bkh) {
        CopyOnWriteArrayList<InterfaceC989710bkk> copyOnWriteArrayList = this.LIZJ.get(Integer.valueOf(c989680bkh.LIZ));
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<InterfaceC989710bkk> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(c989680bkh);
            }
        }
    }

    public final synchronized void LJI(C980840bWR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC989710bkk> copyOnWriteArrayList = this.LIZJ.get(Integer.valueOf(listener.getSceneId()));
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.remove(listener);
        }
        boolean z = C994750bss.LIZ;
        C994750bss.LIZIZ.remove(this);
    }

    public C989600bkZ(NearbyFeedStyle feedStyle, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = feedStyle;
        this.LIZIZ = pageType;
        this.LIZJ = new ConcurrentHashMap<>();
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0bke
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC992870bpq c992330boy;
                InterfaceC992870bpq c992330boy2;
                boolean z = C994750bss.LIZ;
                C989600bkZ manager = this.a;
                Intrinsics.checkNotNullParameter(manager, "manager");
                C994750bss.LIZIZ.add(manager);
                final C989600bkZ c989600bkZ = this.a;
                c989600bkZ.getClass();
                C989690bki c989690bki = new C989690bki();
                final InterfaceC992870bpq interfaceC992870bpq = new InterfaceC992870bpq() { // from class: X.0bkc
                    @Override // X.InterfaceC992870bpq
                    public final String getName() {
                        return "diamondCardShouldRefresh";
                    }

                    @Override // X.InterfaceC992870bpq
                    public void onEvent(InterfaceC978770bT6 event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Object params = event.getParams();
                        if (!(params instanceof JSONObject)) {
                            params = null;
                        }
                        JSONObject jSONObject = (JSONObject) params;
                        if (jSONObject != null) {
                            C989600bkZ c989600bkZ2 = c989600bkZ;
                            int iOptInt = jSONObject.optInt("action");
                            int iOptInt2 = jSONObject.optInt(Scene.SCENE_SERVICE);
                            int iOptInt3 = jSONObject.optInt("type");
                            int iOptInt4 = jSONObject.optInt("card_type");
                            c989600bkZ2.LJFF(new C989680bkh(iOptInt2, jSONObject.optInt("source"), new C989620bkb(null, Integer.valueOf(iOptInt), Integer.valueOf(iOptInt3), null, Integer.valueOf(jSONObject.optInt("force_refresh")), Integer.valueOf(iOptInt4), jSONObject.optString("refresh_data"), Long.valueOf(jSONObject.optInt("expire_time")), null), false));
                        }
                    }
                };
                if (c989600bkZ.LIZ.isDual()) {
                    c992330boy = new C992330boy(interfaceC992870bpq, c989600bkZ.LIZIZ);
                } else {
                    c992330boy = new AbstractC992710bpa(interfaceC992870bpq) { // from class: X.0bp1
                        public final NearbyPageType LIZJ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(interfaceC992870bpq);
                            NearbyPageType pageType2 = NearbyPageType.TAB_NEARBY;
                            Intrinsics.checkNotNullParameter(interfaceC992870bpq, "subscriber");
                            Intrinsics.checkNotNullParameter(pageType2, "pageType");
                            this.LIZJ = pageType2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
                        @Override // X.AbstractC992710bpa, X.InterfaceC992870bpq
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void onEvent(X.InterfaceC978770bT6 r6) {
                            /*
                                r5 = this;
                                java.lang.String r0 = "event"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                java.lang.Object r1 = r6.getParams()
                                r4 = 0
                                r2 = -1
                                if (r1 == 0) goto L4f
                                boolean r0 = r1 instanceof org.json.JSONObject
                                if (r0 != 0) goto L12
                                r1 = r4
                            L12:
                                org.json.JSONObject r1 = (org.json.JSONObject) r1
                                if (r1 == 0) goto L4f
                                java.lang.String r0 = "nearby_request_mode"
                                int r3 = r1.optInt(r0, r2)
                            L1c:
                                java.lang.Object r1 = r6.getParams()
                                if (r1 == 0) goto L35
                                boolean r0 = r1 instanceof org.json.JSONObject
                                if (r0 != 0) goto L27
                                r1 = r4
                            L27:
                                org.json.JSONObject r1 = (org.json.JSONObject) r1
                                if (r1 == 0) goto L35
                                java.lang.String r0 = "page_type"
                                int r0 = r1.optInt(r0, r2)
                                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                            L35:
                                int r2 = X.C547560LSt.LIZIZ(r2, r4)
                                com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r1 = X.C992510bpG.LIZ(r3)
                                com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = com.ss.android.ugc.aweme.nearby.NearbyFeedStyle.FULL
                                if (r1 != r0) goto L4e
                                com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r5.LIZJ
                                int r0 = X.C979750bUg.LJI(r0)
                                if (r0 != r2) goto L4e
                                X.0bpq r0 = r5.LIZ
                                r0.onEvent(r6)
                            L4e:
                                return
                            L4f:
                                r3 = -1
                                goto L1c
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C992360bp1.onEvent(X.0bT6):void");
                        }
                    };
                }
                c989690bki.LIZ(c992330boy);
                final InterfaceC992870bpq interfaceC992870bpq2 = new InterfaceC992870bpq() { // from class: X.0bkd
                    @Override // X.InterfaceC992870bpq
                    public final String getName() {
                        return "onNearbyDiamondRefresh";
                    }

                    @Override // X.InterfaceC992870bpq
                    public void onEvent(InterfaceC978770bT6 event) throws JSONException {
                        List<Object> listLJIIIZ;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Object params = event.getParams();
                        if (!(params instanceof JSONObject)) {
                            params = null;
                        }
                        JSONObject jSONObject = (JSONObject) params;
                        if (jSONObject != null) {
                            C989600bkZ c989600bkZ2 = c989600bkZ;
                            int iOptInt = jSONObject.optInt("action");
                            int iOptInt2 = jSONObject.optInt("type");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scenes");
                            if (jSONArrayOptJSONArray != null) {
                                listLJIIIZ = C021S.LJIIIZ(jSONArrayOptJSONArray);
                            } else {
                                listLJIIIZ = null;
                            }
                            if (!(listLJIIIZ instanceof List)) {
                                listLJIIIZ = null;
                            }
                            c989600bkZ2.LIZLLL(new C989620bkb(null, Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), listLJIIIZ, Integer.valueOf(jSONObject.optInt("force_refresh")), Integer.valueOf(jSONObject.optInt("card_type")), jSONObject.optString("refresh_data"), null, null), 2);
                        }
                    }
                };
                if (c989600bkZ.LIZ.isDual()) {
                    c992330boy2 = new C992330boy(interfaceC992870bpq2, c989600bkZ.LIZIZ);
                } else {
                    c992330boy2 = new AbstractC992710bpa(interfaceC992870bpq2) { // from class: X.0bp1
                        public final NearbyPageType LIZJ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(interfaceC992870bpq2);
                            NearbyPageType pageType2 = NearbyPageType.TAB_NEARBY;
                            Intrinsics.checkNotNullParameter(interfaceC992870bpq2, "subscriber");
                            Intrinsics.checkNotNullParameter(pageType2, "pageType");
                            this.LIZJ = pageType2;
                        }

                        @Override // X.AbstractC992710bpa, X.InterfaceC992870bpq
                        public void onEvent(InterfaceC978770bT6 v) {
                            /*
                                this = this;
                                java.lang.String r0 = "event"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                java.lang.Object r1 = r6.getParams()
                                r4 = 0
                                r2 = -1
                                if (r1 == 0) goto L4f
                                boolean r0 = r1 instanceof org.json.JSONObject
                                if (r0 != 0) goto L12
                                r1 = r4
                            L12:
                                org.json.JSONObject r1 = (org.json.JSONObject) r1
                                if (r1 == 0) goto L4f
                                java.lang.String r0 = "nearby_request_mode"
                                int r3 = r1.optInt(r0, r2)
                            L1c:
                                java.lang.Object r1 = r6.getParams()
                                if (r1 == 0) goto L35
                                boolean r0 = r1 instanceof org.json.JSONObject
                                if (r0 != 0) goto L27
                                r1 = r4
                            L27:
                                org.json.JSONObject r1 = (org.json.JSONObject) r1
                                if (r1 == 0) goto L35
                                java.lang.String r0 = "page_type"
                                int r0 = r1.optInt(r0, r2)
                                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                            L35:
                                int r2 = X.C547560LSt.LIZIZ(r2, r4)
                                com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r1 = X.C992510bpG.LIZ(r3)
                                com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = com.ss.android.ugc.aweme.nearby.NearbyFeedStyle.FULL
                                if (r1 != r0) goto L4e
                                com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r5.LIZJ
                                int r0 = X.C979750bUg.LJI(r0)
                                if (r0 != r2) goto L4e
                                X.0bpq r0 = r5.LIZ
                                r0.onEvent(r6)
                            L4e:
                                return
                            L4f:
                                r3 = -1
                                goto L1c
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C992360bp1.onEvent(X.0bT6):void");
                        }
                    };
                }
                c989690bki.LIZ(c992330boy2);
            }
        });
    }

    public final void LJ(C989620bkb c989620bkb, int i) {
        List<Integer> listLJII = c989620bkb.LJII();
        if (listLJII != null) {
            Iterator<T> it = listLJII.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
                CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.LIZIZ);
                if (cardContainerManagerLIZ == null || cardContainerManagerLIZ.LIZ.get(Integer.valueOf(iIntValue)) != null) {
                    Integer numLIZJ = c989620bkb.LIZJ();
                    if (numLIZJ != null) {
                        numLIZJ.intValue();
                        LruCache<String, C989620bkb> lruCache = C988770bjE.LIZ;
                        String strLJFF = c989620bkb.LJFF();
                        if (strLJFF != null && strLJFF.length() != 0) {
                            C988770bjE.LIZ.put(strLJFF, c989620bkb);
                        }
                        LJFF(new C989680bkh(iIntValue, i, c989620bkb, false));
                    }
                }
            }
        }
    }

    public final void LIZJ(final C989620bkb c989620bkb, final int i) {
        boolean z;
        C990460blx lifecycleOwner;
        InterfaceC987320bgt interfaceC987320bgtLIZ;
        Pair<Boolean, C989620bkb> pairFc1;
        InterfaceC989700bkj interfaceC989700bkj;
        List<Integer> listLJII = c989620bkb.LJII();
        if (listLJII != null) {
            Iterator<T> it = listLJII.iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
                CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.LIZIZ);
                if (cardContainerManagerLIZ == null || cardContainerManagerLIZ.LIZ.get(Integer.valueOf(iIntValue)) != null) {
                    Integer numLIZJ = c989620bkb.LIZJ();
                    if (numLIZJ != null) {
                        int iIntValue2 = numLIZJ.intValue();
                        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
                        if (GrouponTopToolEntranceExp.LIZIZ(this.LIZIZ) && (iIntValue2 == 12 || iIntValue2 == 26)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        CardContainerManager cardContainerManagerLIZ2 = C989110bjm.LIZ(this.LIZIZ);
                        InterfaceC995530bu8<?> interfaceC995530bu8LIZJ = null;
                        if ((cardContainerManagerLIZ2 != null && (interfaceC989700bkj = cardContainerManagerLIZ2.LIZ.get(Integer.valueOf(iIntValue))) != null && (interfaceC995530bu8LIZJ = interfaceC989700bkj.LIZJ(iIntValue2)) != null) || z) {
                            String strLJI = c989620bkb.LJI();
                            if (strLJI != null && strLJI.length() != 0) {
                                if (z) {
                                    InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.LIZIZ);
                                    if (interfaceC983780bbBLIZ != null && (lifecycleOwner = interfaceC983780bbBLIZ.getLifecycleOwner()) != null && (interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(lifecycleOwner)) != null && (pairFc1 = interfaceC987320bgtLIZ.Fc1(c989620bkb, iIntValue, i)) != null && pairFc1.getFirst().booleanValue()) {
                                        C989620bkb second = pairFc1.getSecond();
                                        LJFF(new C989680bkh(iIntValue, i, new C989620bkb(null, second.LIZIZ(), second.LJIIIIZZ(), null, second.LJ(), second.LIZJ(), second.LJI(), second.LIZLLL(), null), false));
                                    }
                                } else if (interfaceC995530bu8LIZJ != null) {
                                    interfaceC995530bu8LIZJ.LJIIZILJ(new IEvent(c989620bkb, iIntValue, i) { // from class: X.0bkf
                                        public final JSONObject LIZ;

                                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                        public final String getName() {
                                            return "checkDiamondCardShouldRefresh";
                                        }

                                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                        public final Object getParams() {
                                            return this.LIZ;
                                        }

                                        {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("action", c989620bkb.LIZIZ());
                                            jSONObject.put(Scene.SCENE_SERVICE, iIntValue);
                                            jSONObject.put("card_type", c989620bkb.LIZJ());
                                            jSONObject.put("force_refresh", c989620bkb.LJ());
                                            jSONObject.put("refresh_data", c989620bkb.LJI());
                                            jSONObject.put("type", c989620bkb.LJIIIIZZ());
                                            jSONObject.put("source", i);
                                            jSONObject.put("expire_time", c989620bkb.LIZLLL());
                                            this.LIZ = jSONObject;
                                        }
                                    });
                                }
                            } else {
                                LJFF(new C989680bkh(iIntValue, i, c989620bkb, false));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LIZLLL(C989620bkb struct, int i) {
        boolean z;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        Integer numLIZIZ3;
        Integer numLIZIZ4;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            if (struct.LIZIZ() == null || ((((numLIZIZ = struct.LIZIZ()) == null || numLIZIZ.intValue() != 1) && (((numLIZIZ2 = struct.LIZIZ()) == null || numLIZIZ2.intValue() != 2) && ((numLIZIZ3 = struct.LIZIZ()) == null || numLIZIZ3.intValue() != 3))) || (((numLIZIZ4 = struct.LIZIZ()) != null && numLIZIZ4.intValue() == 2 && struct.LIZJ() == null) || struct.LJIIIIZZ() == null || struct.LJII() == null))) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
                RefreshMonitor refreshMonitorLIZ = C989120bjn.LIZ(this.LIZIZ);
                if (refreshMonitorLIZ != null) {
                    refreshMonitorLIZ.LJI(struct, i, 101, "");
                    return;
                }
                return;
            }
            C972830bJW<RefreshMonitor> c972830bJW2 = RefreshMonitor.LIZIZ;
            RefreshMonitor refreshMonitorLIZ2 = C989120bjn.LIZ(this.LIZIZ);
            if (refreshMonitorLIZ2 != null) {
                refreshMonitorLIZ2.LJI(struct, i, 100, "");
            }
            Integer numLIZIZ5 = struct.LIZIZ();
            if (numLIZIZ5 != null) {
                if (numLIZIZ5.intValue() == 1) {
                    List<Integer> listLJII = struct.LJII();
                    if (listLJII != null) {
                        Iterator<T> it = listLJII.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C972830bJW<CardContainerManager> c972830bJW3 = CardContainerManager.LIZIZ;
                            CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.LIZIZ);
                            if (cardContainerManagerLIZ == null || cardContainerManagerLIZ.LIZ.get(Integer.valueOf(iIntValue)) != null) {
                                LJFF(new C989680bkh(iIntValue, i, struct, false));
                            }
                        }
                        return;
                    }
                    return;
                }
                if (numLIZIZ5.intValue() == 2) {
                    LIZJ(struct, i);
                } else if (numLIZIZ5.intValue() == 3) {
                    LJ(struct, i);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.ref.nea83", "hrefstr5", "java/lang/Exception", ProfileManager.VERSION);
            C972830bJW<RefreshMonitor> c972830bJW4 = RefreshMonitor.LIZIZ;
            RefreshMonitor refreshMonitorLIZ3 = C989120bjn.LIZ(this.LIZIZ);
            if (refreshMonitorLIZ3 != null) {
                refreshMonitorLIZ3.LJI(struct, i, 101, e.toString());
            }
        }
    }
}
