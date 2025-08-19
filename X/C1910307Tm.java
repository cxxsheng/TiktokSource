package X;

import android.widget.TextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidInRoomLiveMessageAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay.PaidReplayPrivilegeClarityPlayerTipView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeClarityScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeMultiCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.SubscribeRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeClarityScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeMultiCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.SubscribeReplayScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.07Tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1910307Tm implements C07PA, C07VH {
    public final IPaidScope a;
    public final String b;
    public final Map<Class<? extends InterfaceC16035069m>, InterfaceC16035069m> c;
    public Map<PaidSceneEnum, InterfaceC1910407Tn> d;
    public boolean e;

    @Override // X.C07PA
    public final boolean isDefault() {
        return false;
    }

    @Override // X.C07PA
    public final C07P7 LIZJ() {
        return NewPaidLiveUtils.LIZ;
    }

    @Override // X.C07PA
    public final Map<PaidSceneEnum, InterfaceC1910407Tn> Og() {
        return this.d;
    }

    @Override // X.C07PA
    public final Map<PaidSceneEnum, InterfaceC1910407Tn> Bg() {
        return LJFF();
    }

    @Override // X.C07PA
    public final PaidSceneViewEntry getPaidSceneViewEntry() {
        return this.a.getPaidSceneViewEntry();
    }

    @Override // X.C07PA
    public final boolean isPaidCamera() {
        return Gg(PaidSceneEnum.PAID_CAMERA);
    }

    @Override // X.C07PA
    public final C07PH Rg() {
        return (C07PH) Kg(C07PH.class);
    }

    @Override // X.C07PA
    public final boolean ch() {
        if (!Gg(PaidSceneEnum.PAID_ROOM) && !Gg(PaidSceneEnum.PAID_ANCHOR_ROOM)) {
            return false;
        }
        return true;
    }

    @Override // X.C07PA
    public final C1876507Gm lg() {
        return this.a.getPaidScopeDataProvider().LIZIZ().getFirst();
    }

    @Override // X.C07PA
    public final void logTempMaskShow() {
        C07PL c07pl;
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(PaidSceneEnum.PAID_ROOM);
        if (interfaceC1910407Tn != null && (c07pl = (C07PL) interfaceC1910407Tn.getAbility(C07PL.class)) != null) {
            c07pl.logTempMaskShow();
        }
    }

    @Override // X.C07PA
    public final boolean ug() {
        InterfaceC1912107Ue interfaceC1912107Ue = (InterfaceC1912107Ue) Kg(InterfaceC1912107Ue.class);
        if (interfaceC1912107Ue != null) {
            return interfaceC1912107Ue.La(PaidSceneEnum.ALL);
        }
        return false;
    }

    @Override // X.C07PA
    public final boolean Ag() {
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(PaidSceneEnum.PAID_ROOM);
        if (interfaceC1910407Tn != null && Intrinsics.areEqual(interfaceC1910407Tn.NV(), Boolean.TRUE) && !interfaceC1910407Tn.pn0().hasFullRight()) {
            return true;
        }
        return false;
    }

    @Override // X.C07PA
    public final boolean isPaidReplay() {
        if (!Gg(PaidSceneEnum.PAID_REPLAY_ROOM) && !Gg(PaidSceneEnum.PAID_REPLAY_CAMERA) && !Gg(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA) && !Gg(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY) && !Gg(PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM)) {
            return false;
        }
        return true;
    }

    @Override // X.C07PA
    public final boolean sg() {
        boolean zC7;
        InterfaceC1893807Nd interfaceC1893807Nd = (InterfaceC1893807Nd) Kg(InterfaceC1893807Nd.class);
        if (interfaceC1893807Nd != null) {
            zC7 = interfaceC1893807Nd.c7();
        } else {
            zC7 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCardContainerVisibility: container:");
        sb.append(interfaceC1893807Nd);
        sb.append(", visibility = ");
        sb.append(zC7);
        LJIIIIZZ(StringBuilderCache.release(sb));
        return zC7;
    }

    @Override // X.C07PA
    public final void Eg() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        InterfaceC1530005s7 interfaceC1530005s7;
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY;
        Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(iPaidScope);
        String str = null;
        if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(paidSceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, PaidReplayPrivilegeClarityPlayerTipView.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidReplayPrivilegeClarityPlayerTipView paidReplayPrivilegeClarityPlayerTipView = (PaidReplayPrivilegeClarityPlayerTipView) interfaceC1893907Ne;
        if (paidReplayPrivilegeClarityPlayerTipView != null && paidReplayPrivilegeClarityPlayerTipView.g) {
            if (paidReplayPrivilegeClarityPlayerTipView.d == null || paidReplayPrivilegeClarityPlayerTipView.e == null) {
                paidReplayPrivilegeClarityPlayerTipView.LIZIZ();
            }
            TextView textView = paidReplayPrivilegeClarityPlayerTipView.f;
            if (textView != null) {
                C1912407Uh c1912407Uh = paidReplayPrivilegeClarityPlayerTipView.h;
                if (c1912407Uh != null) {
                    str = c1912407Uh.LIZIZ;
                }
                textView.setText(str);
            }
            InterfaceC1910707Tq interfaceC1910707TqLIZ = paidReplayPrivilegeClarityPlayerTipView.LIZ();
            if (interfaceC1910707TqLIZ != null) {
                interfaceC1910707TqLIZ.Xb(paidReplayPrivilegeClarityPlayerTipView);
            }
            InterfaceC1910707Tq interfaceC1910707TqLIZ2 = paidReplayPrivilegeClarityPlayerTipView.LIZ();
            if (interfaceC1910707TqLIZ2 != null) {
                interfaceC1910707TqLIZ2.S5(true);
            }
        }
    }

    public final Map<PaidSceneEnum, InterfaceC1910407Tn> LJFF() {
        Map<PaidSceneEnum, InterfaceC1910407Tn> map = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<PaidSceneEnum, InterfaceC1910407Tn> entry : map.entrySet()) {
            if (entry.getValue().pn0().isActive() || entry.getValue().O00()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // X.C07VH
    public final void onStart() {
        PaidInRoomLiveMessageAbility paidInRoomLiveMessageAbility;
        InterfaceC16035069m interfaceC16035069m;
        InterfaceC16035069m interfaceC16035069m2;
        this.d.clear();
        this.e = false;
        IPaidScope iPaidScope = this.a;
        ScopeManager.LIZ.getClass();
        InterfaceC16035069m interfaceC16035069m3 = (InterfaceC16035069m) ScopeManager.LJFF(iPaidScope, InterfaceC1913207Up.class);
        if (interfaceC16035069m3 != null) {
            Lg(InterfaceC1913207Up.class, interfaceC16035069m3);
        }
        InterfaceC16035069m interfaceC16035069m4 = (InterfaceC16035069m) ScopeManager.LJFF(this.a, C07PH.class);
        if (interfaceC16035069m4 != null) {
            Lg(C07PH.class, interfaceC16035069m4);
        }
        InterfaceC16035069m interfaceC16035069m5 = (InterfaceC16035069m) ScopeManager.LJFF(this.a, C07UY.class);
        if (interfaceC16035069m5 != null) {
            Lg(C07UY.class, interfaceC16035069m5);
        }
        InterfaceC16035069m interfaceC16035069m6 = (InterfaceC16035069m) ScopeManager.LJFF(this.a, C07O1.class);
        if (interfaceC16035069m6 != null) {
            Lg(C07O1.class, interfaceC16035069m6);
        }
        if ((this.a.getPaidSceneViewEntry().isReplay() || !this.a.getPaidSceneViewEntry().isPreview()) && (paidInRoomLiveMessageAbility = (PaidInRoomLiveMessageAbility) ScopeManager.LJFF(this.a, PaidInRoomLiveMessageAbility.class)) != null) {
            Lg(C07V4.class, paidInRoomLiveMessageAbility);
        }
        if (this.a.getPaidSceneViewEntry() != PaidSceneViewEntry.FEED_PREVIEW && (interfaceC16035069m2 = (InterfaceC16035069m) ScopeManager.LJFF(this.a, C07V3.class)) != null) {
            Lg(C07V3.class, interfaceC16035069m2);
        }
        if (this.a.getPaidSceneViewEntry().isInRoom() && (interfaceC16035069m = (InterfaceC16035069m) ScopeManager.LJFF(this.a, InterfaceC1916207Vt.class)) != null) {
            Lg(InterfaceC1916207Vt.class, interfaceC16035069m);
        }
        if (!this.a.getPaidSceneViewEntry().isPreview()) {
            LJII();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        C07OB roomContext;
        this.a.getPaidScopeDataProvider().LIZIZ().getSecond().dispose();
        if (this.a.getPaidSceneViewEntry() == PaidSceneViewEntry.FEED_PREVIEW && (roomContext = this.a.getPaidScopeDataProvider().getRoomContext()) != null) {
            roomContext.stop();
        }
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onDestroy();
        }
        this.d.clear();
        this.e = false;
        ((LinkedHashMap) this.c).clear();
        Map<IPaidScope, Map<PaidSceneEnum, IPaidSceneScope>> map = C07PG.LIZ;
        map.remove(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop, allMap remove scope ");
        sb.append(this.a);
        sb.append(", currentAllMapSize:");
        sb.append(Integer.valueOf(map.size()));
        LJIIIIZZ(StringBuilderCache.release(sb));
    }

    public final void LJII() {
        if (this.e) {
            LJIIIIZZ("initPaidScenes, already init, skip");
            return;
        }
        LJIIIIZZ("initPaidScenes, start init scene");
        Map<PaidSceneEnum, InterfaceC1910407Tn> map = this.d;
        if (this.a.getPaidSceneViewEntry().isReplay()) {
            if (C07PE.LIZ.getValue().booleanValue()) {
                IPaidScope iPaidScope = this.a;
                ScopeManager.LIZ.getClass();
                BasePaidScene basePaidScene = (BasePaidScene) ScopeManager.LJFF(iPaidScope, PaidReplayRoomScene.class);
                if (basePaidScene != null) {
                    PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_ROOM;
                    basePaidScene.onInit();
                    map.put(paidSceneEnum, basePaidScene);
                }
                BasePaidScene basePaidScene2 = (BasePaidScene) ScopeManager.LJFF(this.a, PaidReplayCameraScene.class);
                if (basePaidScene2 != null) {
                    PaidSceneEnum paidSceneEnum2 = PaidSceneEnum.PAID_REPLAY_CAMERA;
                    basePaidScene2.onInit();
                    map.put(paidSceneEnum2, basePaidScene2);
                }
                BasePaidScene basePaidScene3 = (BasePaidScene) ScopeManager.LJFF(this.a, PaidReplayPrivilegeMultiCameraScene.class);
                if (basePaidScene3 != null) {
                    PaidSceneEnum paidSceneEnum3 = PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA;
                    basePaidScene3.onInit();
                    map.put(paidSceneEnum3, basePaidScene3);
                }
                BasePaidScene basePaidScene4 = (BasePaidScene) ScopeManager.LJFF(this.a, PaidReplayPrivilegeClarityScene.class);
                if (basePaidScene4 != null) {
                    PaidSceneEnum paidSceneEnum4 = PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY;
                    basePaidScene4.onInit();
                    map.put(paidSceneEnum4, basePaidScene4);
                }
            }
            IPaidScope iPaidScope2 = this.a;
            ScopeManager.LIZ.getClass();
            BasePaidScene basePaidScene5 = (BasePaidScene) ScopeManager.LJFF(iPaidScope2, SubscribeReplayScene.class);
            if (basePaidScene5 != null) {
                PaidSceneEnum paidSceneEnum5 = PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM;
                basePaidScene5.onInit();
                map.put(paidSceneEnum5, basePaidScene5);
            }
        } else {
            if (this.a.getPaidSceneViewEntry().isAnchor()) {
                IPaidScope iPaidScope3 = this.a;
                ScopeManager.LIZ.getClass();
                BasePaidScene basePaidScene6 = (BasePaidScene) ScopeManager.LJFF(iPaidScope3, C07UM.class);
                if (basePaidScene6 != null) {
                    PaidSceneEnum paidSceneEnum6 = PaidSceneEnum.PAID_ANCHOR_ROOM;
                    basePaidScene6.onInit();
                    map.put(paidSceneEnum6, basePaidScene6);
                    return;
                }
                return;
            }
            IPaidScope iPaidScope4 = this.a;
            ScopeManager.LIZ.getClass();
            BasePaidScene basePaidScene7 = (BasePaidScene) ScopeManager.LJFF(iPaidScope4, PaidRoomScene.class);
            if (basePaidScene7 != null) {
                PaidSceneEnum paidSceneEnum7 = PaidSceneEnum.PAID_ROOM;
                basePaidScene7.onInit();
                map.put(paidSceneEnum7, basePaidScene7);
            }
            BasePaidScene basePaidScene8 = (BasePaidScene) ScopeManager.LJFF(this.a, PaidCameraScene.class);
            if (basePaidScene8 != null) {
                PaidSceneEnum paidSceneEnum8 = PaidSceneEnum.PAID_CAMERA;
                basePaidScene8.onInit();
                map.put(paidSceneEnum8, basePaidScene8);
            }
            BasePaidScene basePaidScene9 = (BasePaidScene) ScopeManager.LJFF(this.a, PrivilegeMultiCameraScene.class);
            if (basePaidScene9 != null) {
                PaidSceneEnum paidSceneEnum9 = PaidSceneEnum.PAID_PRIVILEGE_CAMERA;
                basePaidScene9.onInit();
                map.put(paidSceneEnum9, basePaidScene9);
            }
            BasePaidScene basePaidScene10 = (BasePaidScene) ScopeManager.LJFF(this.a, PrivilegeClarityScene.class);
            if (basePaidScene10 != null) {
                PaidSceneEnum paidSceneEnum10 = PaidSceneEnum.PAID_PRIVILEGE_CLARITY;
                basePaidScene10.onInit();
                map.put(paidSceneEnum10, basePaidScene10);
            }
            BasePaidScene basePaidScene11 = (BasePaidScene) ScopeManager.LJFF(this.a, C07UL.class);
            if (basePaidScene11 != null) {
                PaidSceneEnum paidSceneEnum11 = PaidSceneEnum.PAID_PRIVILEGE_MSG_BOARD;
                basePaidScene11.onInit();
                map.put(paidSceneEnum11, basePaidScene11);
            }
            BasePaidScene basePaidScene12 = (BasePaidScene) ScopeManager.LJFF(this.a, SubscribeRoomScene.class);
            if (basePaidScene12 != null) {
                PaidSceneEnum paidSceneEnum12 = PaidSceneEnum.SUBSCRIBE_ROOM;
                basePaidScene12.onInit();
                map.put(paidSceneEnum12, basePaidScene12);
            }
        }
        List<Map.Entry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.d.entrySet(), new Comparator() { // from class: X.02CP
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((Map.Entry) t3).getValue(), (Comparable) ((Map.Entry) t2).getValue());
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
        for (Map.Entry entry : listSortedWith) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        this.d = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        this.e = true;
    }

    public final void LJIIIIZZ(String str) {
        ALogger.i(this.b, str);
    }

    @Override // X.C07PA
    public final <T extends InterfaceC16035069m> T Kg(Class<? extends InterfaceC16035069m> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ((LinkedHashMap) this.c).get(clazz);
    }

    @Override // X.C07PA
    public final <T extends InterfaceC1910407Tn> T Pg(PaidSceneEnum scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return (T) this.d.get(scene);
    }

    @Override // X.C07PA
    public final void zg(boolean z) {
        if (z) {
            this.e = false;
        }
        LJII();
    }

    @Override // X.C07PA
    public final String Jg(PaidSceneEnum scene) {
        InterfaceC1910507To interfaceC1910507ToLJII;
        String strEi0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn == null || (interfaceC1910507ToLJII = C1915807Vp.LJII(interfaceC1910407Tn)) == null || (strEi0 = interfaceC1910507ToLJII.Ei0()) == null) {
            return "";
        }
        return strEi0;
    }

    @Override // X.C07PA
    public final int jg(PaidSceneEnum sceneEnum) {
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        InterfaceC1910407Tn interfaceC1910407TnPg = Pg(sceneEnum);
        if (interfaceC1910407TnPg != null) {
            return interfaceC1910407TnPg.k81();
        }
        return -1;
    }

    @Override // X.C07PA
    public final String pg(PaidSceneEnum scene) {
        C07U1 c07u1;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn != null && (c07u1 = (C07U1) interfaceC1910407Tn.getAbility(C07U1.class)) != null) {
            return c07u1.Ma();
        }
        return null;
    }

    @Override // X.C07PA
    public final void vg(Function0 onSuccess) {
        PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY);
        if ((interfaceC1910407Tn instanceof PaidReplayPrivilegeClarityScene) && (paidReplayPrivilegeClarityScene = (PaidReplayPrivilegeClarityScene) interfaceC1910407Tn) != null) {
            paidReplayPrivilegeClarityScene.LJLZ("clarity_panel", onSuccess);
        }
    }

    @Override // X.C07PA
    public final boolean wg(long j) {
        InterfaceC1910807Tr interfaceC1910807Tr = (InterfaceC1910807Tr) Pg(PaidSceneEnum.PAID_CAMERA);
        if (interfaceC1910807Tr != null) {
            return interfaceC1910807Tr.jU0(j);
        }
        return true;
    }

    @Override // X.C07PA
    public final String xg(PaidSceneEnum scene) {
        C07U1 c07u1;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn != null && (c07u1 = (C07U1) interfaceC1910407Tn.getAbility(C07U1.class)) != null) {
            return c07u1.AX0();
        }
        return null;
    }

    @Override // X.C07PA
    public final void Ig(Map<String, String> map) {
        if (map != null) {
            Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(it.next().getValue());
                if (interfaceC1910507ToLJII != null) {
                    interfaceC1910507ToLJII.NU(map);
                }
            }
        }
    }

    @Override // X.C07PA
    public final void LLIFFJFJJ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(it.next().getValue());
            if (interfaceC1910507ToLJII != null) {
                interfaceC1910507ToLJII.LLIFFJFJJ(action);
            }
        }
    }

    @Override // X.C07PA
    public final Map<String, String> Ng(PaidSceneEnum scene) {
        InterfaceC1910507To interfaceC1910507To;
        Map<String, String> mapAI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn == null || (interfaceC1910507To = (InterfaceC1910507To) interfaceC1910407Tn.getAbility(InterfaceC1910507To.class)) == null || (mapAI = interfaceC1910507To.aI()) == null) {
            return new LinkedHashMap();
        }
        return mapAI;
    }

    @Override // X.C07PA
    public final Map<String, String> Qg(PaidSceneEnum scene) {
        InterfaceC1910607Tp interfaceC1910607Tp;
        Map<String, String> mapR21;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn == null || (interfaceC1910607Tp = (InterfaceC1910607Tp) interfaceC1910407Tn.getAbility(InterfaceC1910607Tp.class)) == null || (mapR21 = interfaceC1910607Tp.r21()) == null) {
            return new LinkedHashMap();
        }
        return mapR21;
    }

    @Override // X.C07PA
    public final void Ze(long j) {
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().Ze(j);
        }
    }

    @Override // X.C07PA
    public final boolean mg(PaidSceneEnum scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PaidSceneEnum.ALL) {
            Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().O00()) {
                    return true;
                }
            }
            return false;
        }
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn == null) {
            return false;
        }
        return interfaceC1910407Tn.O00();
    }

    @Override // X.C07PA
    public final InterfaceC1162204Zt<PaidSceneState> ng(PaidSceneEnum scene) {
        C07U5 c07u5RL0;
        InterfaceC1910407Tn interfaceC1910407Tn;
        C07U5 c07u5RL02;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PaidSceneEnum.ALL) {
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(LJFF());
            if (entryLIZIZ == null || (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ.getValue()) == null || (c07u5RL02 = interfaceC1910407Tn.RL0()) == null) {
                return null;
            }
            return c07u5RL02.al1();
        }
        InterfaceC1910407Tn interfaceC1910407TnPg = Pg(scene);
        if (interfaceC1910407TnPg == null || (c07u5RL0 = interfaceC1910407TnPg.RL0()) == null) {
            return null;
        }
        return c07u5RL0.al1();
    }

    @Override // X.C07PA
    public final void og(boolean z) {
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().RL0().r = z;
        }
    }

    @Override // X.C07PA
    public final void qg(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(it.next().getValue());
            if (interfaceC1910507ToLJII != null) {
                interfaceC1910507ToLJII.wq0(extra);
            }
        }
    }

    public C1910307Tm(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidManagerService[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry().getDesc());
        sb.append("][");
        sb.append(scope.getFragmentHashCode());
        sb.append("][room:");
        sb.append(scope.getId());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @Override // X.C07PA
    public final boolean Gg(PaidSceneEnum scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PaidSceneEnum.ALL) {
            Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().pn0().isActive()) {
                    return true;
                }
            }
            return false;
        }
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn == null) {
            return false;
        }
        return interfaceC1910407Tn.pn0().isActive();
    }

    @Override // X.C07PA
    public final C07U5 rg(PaidSceneEnum scene) {
        Object key;
        InterfaceC1910407Tn interfaceC1910407Tn;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PaidSceneEnum.ALL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPaidSceneContext for ALL handleBy ");
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(LJFF());
            if (entryLIZIZ != null) {
                key = entryLIZIZ.getKey();
            } else {
                key = null;
            }
            sb.append(key);
            LJIIIIZZ(StringBuilderCache.release(sb));
            Map.Entry entryLIZIZ2 = KotlinUtilsKt.LIZIZ(LJFF());
            if (entryLIZIZ2 == null || (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ2.getValue()) == null) {
                return null;
            }
            return interfaceC1910407Tn.RL0();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getPaidSceneContext for ");
        sb2.append(scene);
        LJIIIIZZ(StringBuilderCache.release(sb2));
        InterfaceC1910407Tn interfaceC1910407TnPg = Pg(scene);
        if (interfaceC1910407TnPg == null) {
            return null;
        }
        return interfaceC1910407TnPg.RL0();
    }

    @Override // X.C07PA
    public final boolean Hg(PaidSceneEnum scene) {
        PaidSceneState paidSceneStatePn0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean z = false;
        boolean zHasBuyTicket = true;
        if (scene == PaidSceneEnum.ALL) {
            for (Map.Entry entry : ((LinkedHashMap) LJFF()).entrySet()) {
                if (!((InterfaceC1910407Tn) entry.getValue()).pn0().hasBuyTicket()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sceneViewRight for ALL handleBy ");
                    sb.append(entry.getKey());
                    sb.append(", result false");
                    LJIIIIZZ(StringBuilderCache.release(sb));
                    return false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sceneViewRight for ALL handleBy ");
                sb2.append(entry.getKey());
                sb2.append(", result true");
                LJIIIIZZ(StringBuilderCache.release(sb2));
            }
            LJIIIIZZ("sceneViewRight for ALL handleBy last, result true");
            return true;
        }
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn != null && !interfaceC1910407Tn.O00()) {
            z = true;
        }
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sceneViewRight for ");
            sb3.append(scene);
            sb3.append(" not active, default true");
            LJIIIIZZ(StringBuilderCache.release(sb3));
            return true;
        }
        InterfaceC1910407Tn interfaceC1910407Tn2 = this.d.get(scene);
        if (interfaceC1910407Tn2 != null && (paidSceneStatePn0 = interfaceC1910407Tn2.pn0()) != null) {
            zHasBuyTicket = paidSceneStatePn0.hasBuyTicket();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("sceneViewRight for ");
        sb4.append(scene);
        sb4.append(" result:");
        sb4.append(zHasBuyTicket);
        LJIIIIZZ(StringBuilderCache.release(sb4));
        return zHasBuyTicket;
    }

    @Override // X.C07PA
    public final boolean hg(PaidInteractEntry entry) {
        Boolean boolHg;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Iterator it = ((LinkedHashMap) LJFF()).entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1910407Tn interfaceC1910407Tn = (InterfaceC1910407Tn) ((Map.Entry) it.next()).getValue();
            PaidSceneState paidSceneStatePn0 = interfaceC1910407Tn.pn0();
            paidSceneStatePn0.getClass();
            if (!(paidSceneStatePn0 instanceof C1IM8)) {
                InterfaceC1910607Tp interfaceC1910607Tp = (InterfaceC1910607Tp) interfaceC1910407Tn.getAbility(InterfaceC1910607Tp.class);
                if (interfaceC1910607Tp != null && (boolHg = interfaceC1910607Tp.hg(entry)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPaidClickCheck for ");
                    sb.append(entry.name());
                    sb.append(", handle witch ");
                    sb.append(boolHg);
                    sb.append(" by ");
                    sb.append(interfaceC1910407Tn.getSceneEnum().getDesc());
                    LJIIIIZZ(StringBuilderCache.release(sb));
                    return boolHg.booleanValue();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPaidClickCheck for ");
                sb2.append(entry.name());
                sb2.append(", handle witch null by ");
                sb2.append(interfaceC1910407Tn.getSceneEnum().getDesc());
                LJIIIIZZ(StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPaidClickCheck for ");
                sb3.append(entry.name());
                sb3.append(", skip by pause ");
                sb3.append(interfaceC1910407Tn.getSceneEnum().getDesc());
                LJIIIIZZ(StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onPaidClickCheck for ");
        sb4.append(entry.name());
        sb4.append(", handle witch default true");
        LJIIIIZZ(StringBuilderCache.release(sb4));
        return true;
    }

    @Override // X.C07PA
    public final void Lg(Class<? extends InterfaceC16035069m> clazz, InterfaceC16035069m interfaceC16035069m) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.c.put(clazz, interfaceC16035069m);
    }

    @Override // X.C07PA
    public final void LIZ(String str, Function0<Unit> onSuccess) {
        PrivilegeClarityScene privilegeClarityScene;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(PaidSceneEnum.PAID_PRIVILEGE_CLARITY);
        if ((interfaceC1910407Tn instanceof PrivilegeClarityScene) && (privilegeClarityScene = (PrivilegeClarityScene) interfaceC1910407Tn) != null) {
            privilegeClarityScene.LJLIIL("clarity_panel", onSuccess);
        }
    }

    @Override // X.C07PA
    public final void Cg(IRoom iRoom, InterfaceC1732806jj error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJZL();
        }
    }

    @Override // X.C07PA
    public final void LIZIZ(IRoom iRoom, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJL(iRoom);
        }
    }

    @Override // X.C07PA
    public final void LIZLLL(PaidSceneViewEntry scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        for (Map.Entry<PaidSceneEnum, InterfaceC1910407Tn> entry : this.d.entrySet()) {
            if (scene == entry.getValue().Pv0()) {
                entry.getValue().RL0().x = z;
            }
        }
    }

    @Override // X.C07PA
    public final void kg(C1912007Ud listener, Room room) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (Map.Entry<PaidSceneEnum, InterfaceC1910407Tn> entry : this.d.entrySet()) {
            entry.getValue().ZI(listener);
            entry.getValue().nE0(room);
        }
    }

    @Override // X.C07PA
    public final long Fg(long j, boolean z) {
        long jLongValue = 0;
        for (Map.Entry<PaidSceneEnum, InterfaceC1910407Tn> entry : this.d.entrySet()) {
            C07U5 c07u5RL0 = entry.getValue().RL0();
            if (c07u5RL0.el1().getValue().longValue() > 0) {
                InterfaceC1162204Zt<Long> interfaceC1162204ZtKl1 = c07u5RL0.kl1();
                interfaceC1162204ZtKl1.setValue(Long.valueOf(interfaceC1162204ZtKl1.getValue().longValue() + (System.currentTimeMillis() - c07u5RL0.el1().getValue().longValue())));
            }
            InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(entry.getValue());
            if (interfaceC1910507ToLJII != null) {
                interfaceC1910507ToLJII.CH0(c07u5RL0.kl1().getValue().longValue(), MapsKt__MapsKt.emptyMap());
            }
            if (c07u5RL0.kl1().getValue().longValue() > 0) {
                jLongValue += c07u5RL0.kl1().getValue().longValue();
            }
            if (z) {
                C07PL c07pl = (C07PL) entry.getValue().getAbility(C07PL.class);
                if (c07pl != null) {
                    c07pl.bo0();
                }
                c07u5RL0.kl1().setValue(0L);
                c07u5RL0.el1().setValue(-1L);
            }
        }
        if (j > 0) {
            jLongValue -= j;
            if (jLongValue <= 0) {
                return 0L;
            }
        }
        return jLongValue;
    }

    @Override // X.C07PA
    public final boolean Dg(PaidSceneEnum scene, List<? extends PaidSceneEnum> list) {
        PaidSceneState paidSceneStatePn0;
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean z2 = false;
        boolean zHasFullRight = true;
        if (scene == PaidSceneEnum.ALL) {
            for (Map.Entry entry : ((LinkedHashMap) LJFF()).entrySet()) {
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && list.contains(entry.getKey())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sceneFullRight for ALL skip ");
                    sb.append(entry.getKey());
                    LJIIIIZZ(StringBuilderCache.release(sb));
                } else if (!((InterfaceC1910407Tn) entry.getValue()).pn0().hasFullRight() && ((InterfaceC1910407Tn) entry.getValue()).O00()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sceneFullRight for ALL handleBy ");
                    sb2.append(entry.getKey());
                    sb2.append(", result false");
                    LJIIIIZZ(StringBuilderCache.release(sb2));
                    return false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sceneFullRight for ALL handleBy ");
                sb3.append(entry.getKey());
                sb3.append(", result true");
                LJIIIIZZ(StringBuilderCache.release(sb3));
            }
            LJIIIIZZ("sceneFullRight for ALL handleBy last, result true");
            return true;
        }
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn != null && !interfaceC1910407Tn.O00()) {
            z2 = true;
        }
        if (z2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sceneFullRight for ");
            sb4.append(scene);
            sb4.append(" not active, default true");
            LJIIIIZZ(StringBuilderCache.release(sb4));
            return true;
        }
        InterfaceC1910407Tn interfaceC1910407Tn2 = this.d.get(scene);
        if (interfaceC1910407Tn2 != null && (paidSceneStatePn0 = interfaceC1910407Tn2.pn0()) != null) {
            zHasFullRight = paidSceneStatePn0.hasFullRight();
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("sceneFullRight for ");
        sb5.append(scene);
        sb5.append(" result:");
        sb5.append(zHasFullRight);
        LJIIIIZZ(StringBuilderCache.release(sb5));
        return zHasFullRight;
    }

    @Override // X.C07PA
    public final void yg(PaidSceneEnum scene, Map<String, String> map, boolean z, Episode episode) {
        InterfaceC1910607Tp interfaceC1910607Tp;
        String str;
        PaidSceneState value;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1910407Tn interfaceC1910407Tn = this.d.get(scene);
        if (interfaceC1910407Tn != null) {
            interfaceC1910607Tp = (InterfaceC1910607Tp) interfaceC1910407Tn.getAbility(InterfaceC1910607Tp.class);
        } else {
            interfaceC1910607Tp = null;
        }
        if (map == null || (str = map.get("ticket_entrance")) == null) {
            str = "";
        }
        if (z && str.length() == 0) {
            InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = ng(scene);
            if (interfaceC1162204ZtNg != null && (value = interfaceC1162204ZtNg.getValue()) != null && value.isTempWatchEnd()) {
                str = "paidlive_tryend_interact_block";
            } else {
                str = "paidlive_try_interact_block";
            }
        }
        if (interfaceC1910607Tp != null) {
            if (map == null) {
                map = MapsKt__MapsKt.emptyMap();
            }
            interfaceC1910607Tp.rk0(map, str, z, episode);
        }
    }
}
