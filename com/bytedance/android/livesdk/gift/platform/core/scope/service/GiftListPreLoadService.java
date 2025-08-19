package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0Q60;
import X.C1486800ogV;
import X.C15979067i;
import X.C1641980sin;
import X.C1642320sjL;
import X.C1642370sjQ;
import X.C1644670sn8;
import X.C1645850sp2;
import X.C1646420spx;
import X.C1647180srB;
import X.C1648000ssV;
import X.C658270Pl8;
import X.C971410bHE;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1636450sZs;
import X.InterfaceC1640640sgd;
import X.InterfaceC1643200skl;
import X.InterfaceC912090ZjY;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftListPreLoadService implements C07VH {
    public static final C971410bHE i = new C971410bHE();
    public static final int j = 1;
    public static final ReadOnlyProperty<Object, Boolean> k;
    public static final ReadOnlyProperty<Object, Long> l;
    public final C1645850sp2 a;
    public final C1647180srB b;
    public final DataCenter c;
    public final InterfaceC1636450sZs d;
    public final Lazy e;
    public boolean f;
    public int g;
    public long h;

    @Override // X.C07VH
    public final void onStop() {
        if (!this.f) {
            return;
        }
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).removeGiftListPreloadCallback();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0sjP] */
    @Override // X.C07VH
    public final void onStart() {
        if (!((C1642370sjQ) this.e.getValue()).LIZJ()) {
            return;
        }
        this.f = true;
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).uc0(new InterfaceC912090ZjY() { // from class: X.0sjP
            @Override // X.InterfaceC912090ZjY
            public final JSONObject onMessage(String methodName, JSONObject jSONObject) {
                boolean z;
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                GiftListPreLoadService giftListPreLoadService = this.LIZ;
                if (((C1642370sjQ) giftListPreLoadService.e.getValue()).LIZJ() && jSONObject != null && jSONObject.optInt("should_preload_giftlist") == GiftListPreLoadService.j) {
                    if (System.currentTimeMillis() - giftListPreLoadService.h > ((C1642370sjQ) giftListPreLoadService.e.getValue()).LIZLLL()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = GiftListRepo.LJ;
                    if (z && giftListPreLoadService.g < ((C1642370sjQ) giftListPreLoadService.e.getValue()).LJ() && i2 < ((C1642370sjQ) giftListPreLoadService.e.getValue()).LJFF()) {
                        giftListPreLoadService.g++;
                        giftListPreLoadService.h = System.currentTimeMillis();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("preload_with_intelligence", ProfileManager.VERSION);
                        linkedHashMap.put("preload_count", String.valueOf(giftListPreLoadService.g));
                        linkedHashMap.put("sync_count", String.valueOf(i2));
                        giftListPreLoadService.LIZ(15, linkedHashMap, false);
                        return null;
                    }
                    return null;
                }
                return null;
            }
        });
    }

    static {
        C0Q60 c0q60 = new C0Q60("live_disable_sort_request_prop_list", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        KProperty<?>[] kPropertyArr = C971410bHE.LIZ;
        k = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_sort_msg_request_gift_list_delay", 0L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        l = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final int r17, final X.AbstractC1639400sed r18, final java.util.Map<java.lang.String, java.lang.String> r19) {
        /*
            r16 = this;
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r6 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIIIIZZ()
            if (r6 != 0) goto L7
            return
        L7:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getOwner()
            if (r0 == 0) goto La1
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r9 = r0.getSecUid()
        L18:
            r0 = 2
            java.lang.Integer[] r1 = new java.lang.Integer[r0]
            r0 = 512(0x200, float:7.175E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 0
            r1[r3] = r0
            r0 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10 = 1
            r1[r10] = r0
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L67
            X.0bHE r2 = com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService.i
            r2.getClass()
            kotlin.properties.ReadOnlyProperty<java.lang.Object, java.lang.Boolean> r1 = com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService.k
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C971410bHE.LIZ
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L67
            long r11 = r6.getId()
            java.lang.String r1 = r6.getAnchorId()
            java.lang.String r0 = "getAnchorId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            long r13 = r6.getId()
            r15 = r1
            X.C1648000ssV.LIZIZ(r10, r11, r13, r15)
        L67:
            r0 = 16
            r8 = r17
            if (r8 != r0) goto L9e
            X.17ZJ r0 = X.C17ZK.j4
            r0.getClass()
            com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope r0 = X.C17ZJ.LIZ()
            if (r0 == 0) goto L9e
            X.0bHE r2 = com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService.i
            r2.getClass()
            kotlin.properties.ReadOnlyProperty<java.lang.Object, java.lang.Long> r1 = com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService.l
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C971410bHE.LIZ
            r0 = r0[r10]
            java.lang.Object r0 = r1.getValue(r2, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
        L8d:
            com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService$syncGiftListForSort$1 r4 = new com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService$syncGiftListForSort$1
            r7 = 1
            r11 = r19
            r5 = r18
            r10 = r16
            r4.<init>()
            r2 = 6
            X.C2005707me.LIZ(r0, r3, r4, r2)
            return
        L9e:
            r0 = 0
            goto L8d
        La1:
            java.lang.String r9 = ""
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService.LIZIZ(int, X.0sed, java.util.Map):void");
    }

    public final void LIZ(int i2, Map map, boolean z) {
        boolean zBooleanValue;
        long j2;
        String anchorId;
        InterfaceC1162204Zt<C1642320sjL> interfaceC1162204ZtWl1;
        C1642320sjL value;
        Boolean bool = (Boolean) this.c.get("data_is_anchor", (String) Boolean.FALSE);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ == null) {
            return;
        }
        C1647180srB c1647180srB = this.b;
        IBaseUser iBaseUserLJIIIIZZ = c1647180srB.LJIIIIZZ();
        if (iBaseUserLJIIIIZZ == null) {
            iBaseUserLJIIIIZZ = this.a.LIZIZ();
        }
        int iLIZLLL = GiftUtilsKt.LIZLLL(c1647180srB.LJII(iBaseUserLJIIIIZZ));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtWl1 = giftContextLIZIZ.wl1()) != null && (value = interfaceC1162204ZtWl1.getValue()) != null) {
            j2 = value.LIZ;
        } else {
            j2 = -1;
        }
        IBaseUser iBaseUserLJIIIIZZ2 = this.b.LJIIIIZZ();
        if (iBaseUserLJIIIIZZ2 == null) {
            iBaseUserLJIIIIZZ2 = this.a.LIZIZ();
        }
        if (iRoomLJIIIIZZ.getId() == 0) {
            return;
        }
        Episode episodeUV0 = null;
        String secUid = "";
        if (C1641980sin.LJIIL(iBaseUserLJIIIIZZ2)) {
            if (z) {
                C1648000ssV.LIZIZ(4, iRoomLJIIIIZZ.getId(), C1641980sin.LJ(iBaseUserLJIIIIZZ2), iBaseUserLJIIIIZZ2.getIdString());
            }
            long id = iRoomLJIIIIZZ.getId();
            long jLJ = C1641980sin.LJ(iBaseUserLJIIIIZZ2);
            if (iRoomLJIIIIZZ.getOwner() != null) {
                IBaseUser owner = iRoomLJIIIIZZ.getOwner();
                Intrinsics.checkNotNull(owner);
                secUid = owner.getSecUid();
            }
            String secUid2 = iBaseUserLJIIIIZZ2.getSecUid();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
            if (interfaceC1640640sgd != null) {
                episodeUV0 = interfaceC1640640sgd.UV0();
            }
            GiftListRepo.LJIIJ(null, id, jLJ, iLIZLLL, i2, zBooleanValue, secUid, secUid2, episodeUV0, 0L, iRoomLJIIIIZZ.getRoomLayout(), null, Long.valueOf(j2), null, 0L, null, map, false, 190464);
            return;
        }
        if (iRoomLJIIIIZZ.getOwner() != null) {
            IBaseUser owner2 = iRoomLJIIIIZZ.getOwner();
            Intrinsics.checkNotNull(owner2);
            secUid = owner2.getSecUid();
        }
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{512, 1024}).contains(Integer.valueOf(iLIZLLL)) && z) {
            long id2 = iRoomLJIIIIZZ.getId();
            if (C1646420spx.LIZJ()) {
                IBaseUser iBaseUserLJIIIIZZ3 = this.b.LJIIIIZZ();
                if (iBaseUserLJIIIIZZ3 == null) {
                    iBaseUserLJIIIIZZ3 = this.a.LIZIZ();
                }
                anchorId = iBaseUserLJIIIIZZ3.getUserId();
            } else {
                anchorId = iRoomLJIIIIZZ.getAnchorId();
            }
            Intrinsics.checkNotNull(anchorId);
            C1648000ssV.LIZIZ(iLIZLLL, id2, iRoomLJIIIIZZ.getId(), anchorId);
        }
        long id3 = iRoomLJIIIIZZ.getId();
        long id4 = iRoomLJIIIIZZ.getId();
        String secUid3 = iBaseUserLJIIIIZZ2.getSecUid();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd2 = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd2 != null) {
            episodeUV0 = interfaceC1640640sgd2.UV0();
        }
        GiftListRepo.LJIIJ(null, id3, id4, iLIZLLL, i2, zBooleanValue, secUid, secUid3, episodeUV0, 0L, iRoomLJIIIIZZ.getRoomLayout(), null, Long.valueOf(j2), null, 0L, null, map, false, 190464);
    }

    public GiftListPreLoadService(C1645850sp2 recommendReceiverService, C1647180srB selectReceiverService, DataCenter mDataCenter, InterfaceC1636450sZs roomDataService) {
        Intrinsics.checkNotNullParameter(recommendReceiverService, "recommendReceiverService");
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = recommendReceiverService;
        this.b = selectReceiverService;
        this.c = mDataCenter;
        this.d = roomDataService;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(170));
    }
}
