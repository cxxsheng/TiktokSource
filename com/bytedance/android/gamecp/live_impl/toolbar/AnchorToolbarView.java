package com.bytedance.android.gamecp.live_impl.toolbar;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C0WPQ;
import X.C0XNL;
import X.C12CK;
import X.C1487760oi3;
import X.C1487770oi4;
import X.C1753206n1;
import X.C19552811Vb;
import X.C19610911hI;
import X.C19650211nd;
import X.C19650511ng;
import X.C1EWE;
import X.C2440309aY;
import X.C646030PFm;
import X.InterfaceC19653411o9;
import X.InterfaceC19702011vz;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.common.utils.GameMountMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePromoteInfo;
import com.bytedance.android.gamecp.host_api.service.ILiveGameTraceMonitor;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteServiceApi;
import com.bytedance.android.gamecp.live_impl.toolbar.api.ToolbarApi;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS63S0100100_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AnchorToolbarView extends FrameLayout implements InterfaceC19702011vz {
    public final String a;
    public final ILiveRoomControllerProvider.ProviderSource b;
    public final String c;
    public Room d;
    public View e;
    public View f;
    public Boolean g;
    public CompositeDisposable h;
    public boolean i;
    public long j;
    public GamePromoteInfo k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5524m;
    public boolean n;
    public final int o;
    public ITrackService p;
    public InterfaceC19653411o9 q;
    public String r;
    public long s;

    @Override // X.InterfaceC19702011vz
    public final void onHide() {
    }

    @Override // X.InterfaceC19702011vz
    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
    }

    public final String getRoomId() {
        return this.c;
    }

    public final ILiveRoomControllerProvider.ProviderSource getSource() {
        return this.b;
    }

    public final String getUniqueKey() {
        return this.a;
    }

    public final void LJI() {
        Long roomId;
        GamePromoteServiceApi gamePromoteServiceApi = (GamePromoteServiceApi) C12CK.LIZ().LIZIZ(GamePromoteServiceApi.class);
        Room room = this.d;
        CompositeDisposable compositeDisposable = null;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = null;
        }
        Disposable disposableSubscribe = gamePromoteServiceApi.setRoomStatus(String.valueOf(roomId), ProfileManager.VERSION).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(150), 84), new AConsumerS126S0100000_39((Function1) AFLambdaS388S0000000_30.get$arr$(7), 84));
        CompositeDisposable compositeDisposable2 = this.h;
        if (compositeDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
        } else {
            compositeDisposable = compositeDisposable2;
        }
        compositeDisposable.add(disposableSubscribe);
    }

    public final void LIZ() {
        Context context;
        Long lValueOf;
        Boolean bool = this.g;
        CompositeDisposable compositeDisposable = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            RoomContext.g1.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.f5516J = true;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(bool, Boolean.FALSE) || (context = getContext()) == null || !(context instanceof FragmentActivity) || this.n) {
            return;
        }
        this.n = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToolbarApi toolbarApi = (ToolbarApi) C12CK.LIZ().LIZIZ(ToolbarApi.class);
        Room room = this.d;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        Disposable disposableSubscribe = toolbarApi.getTransferPageSchema(String.valueOf(lValueOf)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS63S0100100_39(this, jCurrentTimeMillis, 0), 84), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 360), 84));
        CompositeDisposable compositeDisposable2 = this.h;
        if (compositeDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
        } else {
            compositeDisposable = compositeDisposable2;
        }
        AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable);
    }

    @Override // X.InterfaceC19702011vz
    public final void onUnload() {
        ITrackService iTrackService;
        String str;
        String str2;
        if (!this.l) {
            return;
        }
        if (this.i && this.j > 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.j) / 1000;
            Pair[] pairArr = new Pair[3];
            GamePromoteInfo gamePromoteInfo = this.k;
            if (gamePromoteInfo != null) {
                str = gamePromoteInfo.c;
            } else {
                str = null;
            }
            pairArr[0] = TuplesKt.to("game_name", String.valueOf(str));
            GamePromoteInfo gamePromoteInfo2 = this.k;
            if (gamePromoteInfo2 != null) {
                str2 = gamePromoteInfo2.k;
            } else {
                str2 = null;
            }
            pairArr[1] = TuplesKt.to("game_id", String.valueOf(str2));
            pairArr[2] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map<? extends String, ? extends String> mapLIZIZ = C19552811Vb.LIZIZ("PageSourceLog");
            Map<? extends String, ? extends String> mapLIZIZ2 = C19552811Vb.LIZIZ("Room");
            if (mapLIZIZ != null) {
                mapMutableMapOf.putAll(mapLIZIZ);
            }
            if (mapLIZIZ2 != null) {
                mapMutableMapOf.putAll(mapLIZIZ2);
            }
            HostProxy.getHostService().getLogService().logV3("livesdk_game_promote_anchor_ad_passive_duration", mapMutableMapOf);
        }
        this.d = null;
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            compositeDisposable = null;
        }
        compositeDisposable.dispose();
        this.l = false;
        InterfaceC19653411o9 interfaceC19653411o9 = this.q;
        if (interfaceC19653411o9 != null) {
            interfaceC19653411o9.LIZ();
        }
        this.q = null;
        View view = this.f;
        if (view != null && (iTrackService = this.p) != null) {
            iTrackService.LJLLI(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0110  */
    @Override // X.InterfaceC19702011vz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.toolbar.AnchorToolbarView.onLoad():void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.to.anc8", "com_bytedance_android_gamecp_live_impl_toolbar_AnchorToolbarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) {
        String str2;
        Pair[] pairArr = new Pair[1];
        if (Intrinsics.areEqual(this.g, Boolean.TRUE)) {
            str2 = "more";
        } else {
            str2 = "live";
        }
        pairArr[0] = TuplesKt.to("enter_from", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Map<? extends String, ? extends String> mapLIZIZ = C19552811Vb.LIZIZ("PageSourceLog");
        Map<? extends String, ? extends String> mapLIZIZ2 = C19552811Vb.LIZIZ("Room");
        if (mapLIZIZ != null) {
            mapMutableMapOf.putAll(mapLIZIZ);
        }
        if (mapLIZIZ2 != null) {
            mapMutableMapOf.putAll(mapLIZIZ2);
        }
        HostProxy.getHostService().getLogService().logV3(str, mapMutableMapOf);
    }

    @Override // X.InterfaceC19702011vz
    public final void onClick(View v) throws JSONException {
        String str;
        boolean z;
        ITrackService iTrackServiceLLLILZ;
        Object obj;
        Intrinsics.checkNotNullParameter(v, "v");
        LIZIZ("livesdk_game_promote_anchor_promote_icon_click");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_type", HostProxy.getHostService().getLiveService().getEventLiveType());
        CompositeDisposable compositeDisposable = null;
        jSONObject.put("anchor_status", HostProxy.getHostService().getLiveService().dataCenterOperate(false, "data_live_anchor_game_promote_status", null, GeckoXAdapter.INVALID_BUCKET_ID));
        String str2 = "more";
        if (Intrinsics.areEqual(this.g, Boolean.TRUE)) {
            str = "more";
        } else {
            str = "live";
        }
        jSONObject.put("enter_from", str);
        C19610911hI.LIZJ(501, null, jSONObject);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = this.a;
        if (this.b == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
            z = true;
        } else {
            z = false;
        }
        C19650211nd.LIZ(str3, linkedHashMap, z);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != null) {
            Pair[] pairArr = new Pair[3];
            Pair[] pairArr2 = new Pair[1];
            if (!Intrinsics.areEqual(this.g, Boolean.FALSE)) {
                obj = "more";
            } else {
                obj = "live_detail";
            }
            pairArr2[0] = TuplesKt.to("current_page", obj);
            pairArr[0] = TuplesKt.to("location", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr2)));
            pairArr[1] = TuplesKt.to("module_name", "promote_icon");
            pairArr[2] = TuplesKt.to("attr", C1753206n1.LIZ(linkedHashMap));
            iTrackServiceLLLILZ.LJIIL(v, "dygame_module_click", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        Pair[] pairArr3 = new Pair[2];
        pairArr3[0] = TuplesKt.to("attr", C1753206n1.LIZ(linkedHashMap));
        Boolean bool = this.g;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            str2 = "live_detail";
        }
        pairArr3[1] = TuplesKt.to("current_page", str2);
        LIZLLL(this, "label_click", null, null, null, MapsKt__MapsKt.mapOf(pairArr3), 14);
        if (Intrinsics.areEqual(this.g, bool2)) {
            if (!C0WPQ.LIZIZ(v.getId())) {
                Disposable disposableSubscribe = ((GamePromoteServiceApi) C12CK.LIZ().LIZIZ(GamePromoteServiceApi.class)).uploadAnchorClickEvent(this.o).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(151), 84), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(27), 84));
                CompositeDisposable compositeDisposable2 = this.h;
                if (compositeDisposable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disposable");
                } else {
                    compositeDisposable = compositeDisposable2;
                }
                AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable);
            }
            LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[Catch: Exception -> 0x008d, PHI: r6
      0x0073: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:36:0x0071, B:34:0x006e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x008d, blocks: (B:25:0x0042, B:27:0x0050, B:29:0x0054, B:31:0x005a, B:33:0x006c, B:37:0x0073, B:39:0x0077, B:44:0x0084, B:47:0x0089), top: B:77:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d A[PHI: r6
      0x007d: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:36:0x0071, B:38:0x0075, B:40:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC19702011vz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.toolbar.AnchorToolbarView.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public static void LJ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_type", HostProxy.getHostService().getLiveService().getEventLiveType());
        jSONObject.put("anchor_status", HostProxy.getHostService().getLiveService().dataCenterOperate(false, "data_live_anchor_game_promote_status", null, GeckoXAdapter.INVALID_BUCKET_ID));
        jSONObject.put("source", str);
        jSONObject.put("success", i);
        C19610911hI.LIZJ(502, null, jSONObject);
    }

    public static void LJFF(String str, Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, "live");
            jSONObject.put("enter_from", "live");
            jSONObject.put("status", "fail");
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            GameMountMonitor.LIZ(jSONObject, jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.to.anc8", "rtra3pagscer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorToolbarView(Context context, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source, String roomId) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = uniqueKey;
        this.b = source;
        this.c = roomId;
        this.g = Boolean.FALSE;
        this.j = -1L;
        this.o = 1;
        this.s = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(AnchorToolbarView anchorToolbarView, boolean z, AbstractC19782212Lh abstractC19782212Lh, Long l, String str, int i) {
        boolean z2;
        String str2;
        Map mapMapOf;
        C2440309aY c2440309aY;
        String str3;
        Integer numValueOf;
        Map<String, String> map;
        String str4;
        Integer numValueOf2;
        C2440309aY c2440309aY2;
        Integer numValueOf3;
        String str5;
        C2440309aY c2440309aY3;
        C2440309aY c2440309aY4;
        String str6 = str;
        AbstractC19782212Lh abstractC19782212Lh2 = abstractC19782212Lh;
        String str7 = null;
        if ((i & 2) != 0) {
            abstractC19782212Lh2 = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            str6 = "";
        }
        if ((i & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        anchorToolbarView.getClass();
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTransferPageSchema error: ");
            sb.append(str6);
            C1EWE.LIZIZ(6, "game-promote", StringBuilderCache.release(sb));
            String msg = GameMountMonitor.ErrorReason.REQUEST_FAILED.getMsg();
            LJFF(msg, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_msg", str6)));
            LIZLLL(anchorToolbarView, "transfer_page_schema_error", null, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, msg)), 14);
            return;
        }
        if (abstractC19782212Lh2 != null) {
            str2 = abstractC19782212Lh2.logId;
        } else {
            str2 = null;
        }
        if (l != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - l.longValue())));
        } else {
            mapMapOf = null;
        }
        LIZLLL(anchorToolbarView, "transfer_page_schema_request", str2, null, mapMapOf, null, 20);
        if (abstractC19782212Lh2 != null && (c2440309aY = (C2440309aY) abstractC19782212Lh2.LIZ) != null && (str3 = c2440309aY.a) != null && str3.length() != 0) {
            C1487760oi3 value = C1487770oi4.LIZ.getValue();
            if (abstractC19782212Lh2 != null && (c2440309aY4 = (C2440309aY) abstractC19782212Lh2.LIZ) != null) {
                numValueOf = Integer.valueOf(c2440309aY4.b);
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            Map<String, Map<String, String>> mapLIZ = value.LIZ();
            if (mapLIZ != null) {
                map = mapLIZ.get(strValueOf);
            } else {
                map = null;
            }
            if (map == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("containerType不符合预期，为");
                sb2.append(strValueOf);
                C1EWE.LIZIZ(6, "game-promote", StringBuilderCache.release(sb2));
                String msg2 = GameMountMonitor.ErrorReason.CONTAINER_TYPE_ERROR.getMsg();
                Pair[] pairArr = new Pair[4];
                if (abstractC19782212Lh2 != null && (c2440309aY3 = (C2440309aY) abstractC19782212Lh2.LIZ) != null) {
                    numValueOf3 = Integer.valueOf(c2440309aY3.b);
                } else {
                    numValueOf3 = null;
                }
                pairArr[0] = TuplesKt.to("container_type", String.valueOf(numValueOf3));
                pairArr[1] = TuplesKt.to("config", String.valueOf(value.LIZ()));
                if (abstractC19782212Lh2 != null) {
                    str5 = abstractC19782212Lh2.logId;
                } else {
                    str5 = null;
                }
                pairArr[2] = TuplesKt.to("log_id", str5);
                pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, msg2);
                Map mapMapOf2 = MapsKt__MapsKt.mapOf(pairArr);
                LJFF(msg2, mapMapOf2);
                if (abstractC19782212Lh2 != null) {
                    str7 = abstractC19782212Lh2.logId;
                }
                LIZLLL(anchorToolbarView, "transfer_page_schema_error", str7, null, null, mapMapOf2, 12);
                return;
            }
            if (!z2) {
                return;
            }
            if (abstractC19782212Lh2 != null) {
                str4 = abstractC19782212Lh2.logId;
                C2440309aY c2440309aY5 = (C2440309aY) abstractC19782212Lh2.LIZ;
                if (c2440309aY5 != null) {
                    numValueOf2 = Integer.valueOf(c2440309aY5.b);
                }
                String strValueOf2 = String.valueOf(numValueOf2);
                if (abstractC19782212Lh2 != null && (c2440309aY2 = (C2440309aY) abstractC19782212Lh2.LIZ) != null) {
                    str7 = c2440309aY2.a;
                }
                LIZLLL(anchorToolbarView, "open_promotion_page", str4, MapsKt__MapsKt.mapOf(TuplesKt.to("container_type", strValueOf2), TuplesKt.to("url", Uri.parse(String.valueOf(str7)).getPath()), TuplesKt.to("using_cache", String.valueOf(false))), null, null, 24);
                return;
            }
            str4 = null;
            numValueOf2 = null;
            String strValueOf22 = String.valueOf(numValueOf2);
            if (abstractC19782212Lh2 != null) {
                str7 = c2440309aY2.a;
            }
            LIZLLL(anchorToolbarView, "open_promotion_page", str4, MapsKt__MapsKt.mapOf(TuplesKt.to("container_type", strValueOf22), TuplesKt.to("url", Uri.parse(String.valueOf(str7)).getPath()), TuplesKt.to("using_cache", String.valueOf(false))), null, null, 24);
            return;
        }
        C1EWE.LIZIZ(6, "game-promote", "主播获取跳转中转页的url为空");
        String msg3 = GameMountMonitor.ErrorReason.URL_IS_NULL_OR_EMPTY.getMsg();
        LJFF(msg3, null);
        if (abstractC19782212Lh2 != null) {
            str7 = abstractC19782212Lh2.logId;
        }
        LIZLLL(anchorToolbarView, "transfer_page_schema_error", str7, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, msg3)), 12);
    }

    public static void LIZLLL(AnchorToolbarView anchorToolbarView, String str, String str2, Map map, Map map2, Map map3, int i) {
        Unit unit;
        String str3 = str2;
        if ((i & 2) != 0) {
            str3 = "";
        }
        Long roomId = null;
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            map3 = null;
        }
        anchorToolbarView.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.to.anc8", "mogatra1e", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject2.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
            }
        }
        if (map3 != null) {
            for (Map.Entry entry3 : map3.entrySet()) {
                jSONObject3.put((String) entry3.getKey(), entry3.getValue());
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
        ILiveGameTraceMonitor gameTraceMonitor = HostProxy.getHostService().getLiveService().getGameTraceMonitor();
        if (gameTraceMonitor != null) {
            Room room = anchorToolbarView.d;
            if (room != null) {
                roomId = room.getRoomId();
            }
            gameTraceMonitor.reportTraceEvent("live_promote", "promote_in_live", str, null, String.valueOf(roomId), str3, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
