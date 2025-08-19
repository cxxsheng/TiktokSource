package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C02GX;
import X.C07VH;
import X.C1486800ogV;
import X.C15979067i;
import X.C1640980shB;
import X.C1641780siT;
import X.C1641790siU;
import X.C1641980sin;
import X.C1645770sou;
import X.C1647750ss6;
import X.C1649250suW;
import X.C1649330sue;
import X.C1650010svk;
import X.C1650730swu;
import X.C20866216eH;
import X.C21201417rF;
import X.C21223317um;
import X.C406200FpX;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1639920sfT;
import X.InterfaceC1642330sjM;
import X.InterfaceC20938116ps;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickGiftPanelIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnDialogFullyShowed;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftList;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StartScrollGiftVerticalPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdatePanelGiftList;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPanelMonitorService implements C07VH {

    /* renamed from: J, reason: collision with root package name */
    public static boolean f6553J = true;
    public volatile long A;
    public volatile int B;
    public volatile long C;
    public final HashMap<String, Long> D;
    public C1647750ss6 E;
    public final Map<String, String> F;
    public final Map<String, String> G;
    public final Map<String, String> H;
    public C1650730swu I;
    public final GiftInRoomService a;
    public final C1649250suW b;
    public final InterfaceC1642330sjM c;
    public final GiftPanelMetrics d;
    public final C1645770sou e;
    public final C1650010svk f;
    public final SendGiftRelationService g;
    public final GiftDataStorageService h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f6554m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6555t;
    public boolean u;
    public String v;
    public int w;
    public int x;
    public final Map<String, String> y;
    public volatile int z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        f6553J = false;
    }

    public final void LJIIIIZZ(List<? extends IGiftPage> list) {
        C21201417rF.LIZ.getClass();
        C02GX.LIZ(new ALambdaS557S0200000_32(this, (GiftPanelMonitorService) list, (List<? extends IGiftPage>) 36), C21201417rF.LIZ().getProfitCheck());
    }

    public final void LIZLLL(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.l = jCurrentTimeMillis;
        this.k = jCurrentTimeMillis - j;
        C02GX.LIZ(new ALambdaS863S0100000_32(this, 177), true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftPanelWidget load cost ");
        sb.append(this.k);
        sb.append("ms");
        C21223317um.LIZLLL("ttlive_gift_panel_metrics", StringBuilderCache.release(sb));
    }

    public final void LIZ(Map<String, String> map) {
        map.put("consume_level", String.valueOf(C1649330sue.LJIL()));
        map.put("panel_open_times", String.valueOf(this.h.q));
        map.put("first_open_after_launch", String.valueOf(f6553J));
        map.put("send_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ()));
        map.put("send_gift_relation_cnt", String.valueOf(this.g.a.size()));
        map.put("send_gift_relation", String.valueOf(this.g.LIZ(this.v)));
        this.e.LJIIJ(map);
        map.putAll(this.H);
        map.putAll(MapsKt__MapsKt.toMap(this.F));
        Map<String, String> map2 = this.G;
        if (map2.isEmpty() && this.I != null) {
            map2.put("display_list_change_type", "not_refresh");
        }
        map.putAll(map2);
    }

    public final void LJFF(long j, long j2) {
        GiftContext first;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtOl1;
        this.o = j;
        this.p = j2 - j;
        this.q = System.currentTimeMillis() - j;
        this.r = System.currentTimeMillis() - this.j;
        Pair<GiftContext, ? extends Disposable> pair = this.a.e;
        if (pair != null && (first = pair.getFirst()) != null && (interfaceC1162204ZtOl1 = first.ol1()) != null) {
            interfaceC1162204ZtOl1.getValue().longValue();
        }
    }

    public final void LIZIZ(GiftAction action, long j) {
        Intrinsics.checkNotNullParameter(action, "action");
        long jLongValue = 0;
        if (((action instanceof RefreshGiftList) || (action instanceof UpdatePanelGiftList)) && this.f6554m == 0) {
            this.f6554m = System.currentTimeMillis() - this.j;
        }
        if (((action instanceof ClickGiftPanelIcon) || (action instanceof StartScrollGiftVerticalPanel)) && this.n == 0) {
            this.n = action.getCreateTs() - this.j;
        }
        if (this.u) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Long l = this.D.get(action.getTag());
        if (l != null) {
            jLongValue = l.longValue();
        }
        this.D.put(action.getTag(), Long.valueOf(jLongValue + jCurrentTimeMillis));
        if (action instanceof OnDialogFullyShowed) {
            UtilityKotlinExtentionsKt.LJIIZILJ(1500L, false, false, new ALambdaS863S0100000_32(this, 176));
        }
    }

    public static void LJII(int i, int i2, int i3, IBaseUser toUser) {
        String str;
        boolean zIsLiveTypeSandbox;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        boolean z = C1641790siU.LIZ;
        if (C1641980sin.LJIIJJI(toUser)) {
            str = "anchor";
        } else {
            str = "guest";
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            zIsLiveTypeSandbox = interfaceC1642330sjM.isLiveTypeSandbox();
        } else {
            zIsLiveTypeSandbox = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("to_user_type", str);
        linkedHashMap.put("is_in_beta_testing", String.valueOf(zIsLiveTypeSandbox));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("prop_list_count", Integer.valueOf(i));
        linkedHashMap2.put("server_display_on_panel_count", Integer.valueOf(i2));
        linkedHashMap2.put("panel_display_count", Integer.valueOf(i3));
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        EventModule eventModule = EventModule.LIVE_GIFT;
        c1641780siT.LIZ(eventModule);
        new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
        new C406200FpX(c1640980shB.LIZIZ).LIZIZ(linkedHashMap2);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_prop_panel_show_icon_count_all", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
        if (i2 != i3) {
            C1640980shB c1640980shB2 = new C1640980shB();
            c1640980shB2.LIZLLL.LIZ(eventModule);
            new C406200FpX(c1640980shB2.LIZ).LIZIZ(linkedHashMap);
            new C406200FpX(c1640980shB2.LIZIZ).LIZIZ(linkedHashMap2);
            InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT3 = c1640980shB2.LIZLLL;
            interfaceC1639920sfT2.vi("ttlive_prop_panel_show_icon_count_error", c1641780siT3.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT3.LIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1643700slZ r18, int r19, int r20, kotlin.Pair<java.lang.Integer, java.lang.Long> r21, com.bytedance.android.live.base.model.user.IBaseUser r22, boolean r23, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelDataExtra r24) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService.LIZJ(X.0slZ, int, int, kotlin.Pair, com.bytedance.android.live.base.model.user.IBaseUser, boolean, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelDataExtra):void");
    }

    public GiftPanelMonitorService(GiftInRoomService giftInRoomService, C1649250suW receiverService, InterfaceC1642330sjM roomDataService, GiftPanelMetrics giftPanelMetrics, C1645770sou panelLogService, C1650010svk giftPreloaderService, SendGiftRelationService sendGiftRelationService, GiftDataStorageService dataStorageService) {
        Intrinsics.checkNotNullParameter(giftInRoomService, "giftInRoomService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(giftPanelMetrics, "giftPanelMetrics");
        Intrinsics.checkNotNullParameter(panelLogService, "panelLogService");
        Intrinsics.checkNotNullParameter(giftPreloaderService, "giftPreloaderService");
        Intrinsics.checkNotNullParameter(sendGiftRelationService, "sendGiftRelationService");
        Intrinsics.checkNotNullParameter(dataStorageService, "dataStorageService");
        this.a = giftInRoomService;
        this.b = receiverService;
        this.c = roomDataService;
        this.d = giftPanelMetrics;
        this.e = panelLogService;
        this.f = giftPreloaderService;
        this.g = sendGiftRelationService;
        this.h = dataStorageService;
        this.v = "";
        this.w = -1;
        this.y = new LinkedHashMap();
        this.D = new HashMap<>();
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
        this.H = new LinkedHashMap();
    }
}
