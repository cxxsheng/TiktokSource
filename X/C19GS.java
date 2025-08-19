package X;

import Y.ACListenerS25S0400000_44;
import Y.AObjectS181S0100000_44;
import Y.AObjectS58S0400000_44;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.live_ad.model.WindmillBackendResp;
import com.ss.android.ugc.aweme.live_ad.room.controller.LiveAdRoomController;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS1028S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19GS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19GS extends C19GY {
    public C21552319Gc c;
    public C19GV d;
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public final boolean i;
    public boolean j;
    public final AObjectS181S0100000_44 k;
    public AObjectS58S0400000_44 l;

    /* renamed from: m, reason: collision with root package name */
    public final C21552619Gf f4497m;

    @Override // X.C19GY
    public final void LJIIJJI() {
        this.c = null;
        this.d = null;
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        LJIIJJI();
        this.j = false;
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() {
        if (this.h == 0) {
            this.h = System.currentTimeMillis();
        }
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() throws JSONException {
        C936340aMf.LIZ("AudienceEntry", "onEnterRoomPrepared");
        LJJI();
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        LJIIJJI();
        C936340aMf.LIZ("AudienceEntry", "onExitRoom");
        this.h = 0L;
        this.e = false;
        this.f = false;
        this.g = false;
        this.j = false;
    }

    public final void LJJ() {
        String mpUrl;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        MutableLiveData<LiveAdItem> mutableLiveDataZk1;
        LiveAdItem value;
        LiveAdDataViewModel liveAdDataViewModelLJIIJ = LJIIJ();
        if (liveAdDataViewModelLJIIJ == null || (mutableLiveDataZk1 = liveAdDataViewModelLJIIJ.Zk1()) == null || (value = mutableLiveDataZk1.getValue()) == null || (mpUrl = value.getMpUrl()) == null) {
            mpUrl = "";
        }
        if (!TextUtils.isEmpty(mpUrl) && (iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ()) != null) {
            iHostLiveOpenPlatformLJIJJ.preloadMiniApp(mpUrl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19GT] */
    public final C21552319Gc LJIJI() {
        if (!LJIIIIZZ()) {
            return null;
        }
        Context contextLJIIIZ = LJIIIZ();
        if (contextLJIIIZ != null) {
            final IRoomState iRoomStateLJIIZILJ = LJIIZILJ();
            final C19H1 c19h1LJIILJJIL = LJIILJJIL();
            if (this.d == null) {
                Intrinsics.checkNotNullParameter(iRoomStateLJIIZILJ, "<this>");
                this.d = new C19GV(contextLJIIIZ, C1233110i5K.LIZ(iRoomStateLJIIZILJ.getRoomId()));
            }
            C19GV c19gv = this.d;
            if (c19gv != 0) {
                c19gv.LIZJ(new ACListenerS25S0400000_44(this, c19gv, iRoomStateLJIIZILJ, contextLJIIIZ, 1));
                c19gv.LIZIZ(new C19H4() { // from class: X.19GT
                    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:29:0x0083, B:18:0x004e, B:20:0x0054, B:22:0x005a, B:24:0x0067, B:26:0x006e, B:28:0x007d), top: B:35:0x004e }] */
                    @Override // X.C19H4
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(android.view.View r8) {
                        /*
                            r7 = this;
                            java.lang.String r1 = "直播间小风车"
                            java.lang.String r0 = "小风车展示"
                            X.C21426618mT.LIZ(r1, r0)
                            X.19H1 r0 = r1
                            X.04Zt r0 = r0.Zk1()
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 != 0) goto Lba
                            X.19GS r0 = r2
                            r0.getClass()
                            r6 = 0
                            if (r8 == 0) goto La3
                            com.bytedance.android.bcm.api.model.BcmParams r5 = new com.bytedance.android.bcm.api.model.BcmParams
                            r5.<init>()
                            com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel r0 = r0.LJIIJ()
                            r4 = 0
                            if (r0 == 0) goto L4c
                            androidx.lifecycle.MutableLiveData r0 = r0.Zk1()
                            if (r0 == 0) goto L4c
                            java.lang.Object r0 = r0.getValue()
                            com.ss.android.ugc.aweme.live_ad.model.LiveAdItem r0 = (com.ss.android.ugc.aweme.live_ad.model.LiveAdItem) r0
                            if (r0 == 0) goto L4c
                            java.util.Map r1 = r0.getCardsInfo()
                            if (r1 == 0) goto L4c
                            java.lang.String r0 = "6"
                            java.lang.Object r3 = r1.get(r0)
                            X.19FN r3 = (X.C19FN) r3
                        L49:
                            if (r3 == 0) goto L83
                            goto L4e
                        L4c:
                            r3 = r4
                            goto L49
                        L4e:
                            java.lang.String r2 = r3.LIZ()     // Catch: java.lang.Throwable -> L87
                            if (r2 == 0) goto L6e
                            int r0 = r2.length()     // Catch: java.lang.Throwable -> L87
                            if (r0 <= 0) goto L6e
                            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L87
                            r1.<init>(r2)     // Catch: java.lang.Throwable -> L87
                            java.lang.String r0 = "card_id"
                            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L87
                            if (r1 == 0) goto L6c
                            java.lang.String r0 = "component_id"
                            r5.put(r0, r1)     // Catch: java.lang.Throwable -> L87
                        L6c:
                            if (r3 == 0) goto L83
                        L6e:
                            long r0 = r3.LJIIIIZZ()     // Catch: java.lang.Throwable -> L87
                            java.lang.String r2 = "cid"
                            r5.put(r2, r0)     // Catch: java.lang.Throwable -> L87
                            java.lang.String r1 = r3.LJIILIIL()     // Catch: java.lang.Throwable -> L87
                            if (r1 == 0) goto L83
                            java.lang.String r0 = "log_extra"
                            r5.put(r0, r1)     // Catch: java.lang.Throwable -> L87
                            r4 = r5
                        L83:
                            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L87
                            goto L9a
                        L87:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Throwable"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.liv9.r.con2.bu.aud77"
                            java.lang.String r0 = "apbcpagi"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                            kotlin.Result.m1866constructorimpl(r0)
                        L9a:
                            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r8)
                            java.lang.String r0 = "page_show"
                            com.bytedance.android.bcm.api.BcmSDK.appendPageParams(r1, r0, r5)
                        La3:
                            java.lang.String r1 = "othershow"
                            com.bytedance.android.livesdkapi.room.state.IRoomState r0 = r3
                            X.C19FB.LIZ(r1, r0)
                            com.bytedance.android.livesdkapi.room.state.IRoomState r2 = r3
                            X.19GS r0 = r2
                            r0.getClass()
                            java.lang.String r1 = X.C19GS.LJIJ(r8, r6)
                            java.lang.String r0 = "live_icon_show"
                            X.C19FB.LIZIZ(r0, r2, r1)
                        Lba:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19GT.LIZ(android.view.View):void");
                    }
                });
            }
            C19GV changedView = this.d;
            Intrinsics.checkNotNull(changedView);
            C21552319Gc c21552319Gc = this.c;
            if (c21552319Gc == null) {
                this.c = new C21552319Gc(contextLJIIIZ, changedView);
            } else {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                c21552319Gc.a = changedView;
            }
        }
        return this.c;
    }

    public final boolean LJJIFFI() {
        if (!LJIILIIL()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBusinessRoom = ");
        IRoomState iRoomStateLJIIZILJ = LJIIZILJ();
        Intrinsics.checkNotNullParameter(iRoomStateLJIIZILJ, "<this>");
        sb.append(iRoomStateLJIIZILJ.getExtra().getBoolean("EXTRA_BOOL_IS_BUSINESS_ROOM"));
        sb.append(", sentRequestWhenEnterRoom = ");
        sb.append(this.e);
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb));
        IRoomState iRoomStateLJIIZILJ2 = LJIIZILJ();
        Intrinsics.checkNotNullParameter(iRoomStateLJIIZILJ2, "<this>");
        if (!iRoomStateLJIIZILJ2.getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE_LOTTERY")) {
            IRoomState iRoomStateLJIIZILJ3 = LJIIZILJ();
            Intrinsics.checkNotNullParameter(iRoomStateLJIIZILJ3, "<this>");
            if (!iRoomStateLJIIZILJ3.getExtra().getBoolean("EXTRA_BOOL_IS_BUSINESS_ROOM")) {
                return false;
            }
        }
        if (this.e) {
            return false;
        }
        return true;
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() throws JSONException {
        MutableLiveData<LiveAdItem> mutableLiveDataZk1;
        C936340aMf.LIZ("AudienceEntry", "onWidgetLoadFinished");
        LJJI();
        IRoomState iRoomStateLJIIZILJ = LJIIZILJ();
        if ((iRoomStateLJIIZILJ != null && (iRoomStateLJIIZILJ.getItemType() == 1 || iRoomStateLJIIZILJ.getItemType() == 3 || iRoomStateLJIIZILJ.getItemType() == 2)) || !this.a.LIZJ() || !LJIILIIL() || LJIIL()) {
            return;
        }
        LiveAdDataViewModel liveAdDataViewModelLJIIJ = LJIIJ();
        if (liveAdDataViewModelLJIIJ != null) {
            C21552619Gf observer = this.f4497m;
            Intrinsics.checkNotNullParameter(observer, "observer");
            ((ArrayList) liveAdDataViewModelLJIIJ.d).add(observer);
        }
        LiveAdDataViewModel liveAdDataViewModelLJIIJ2 = LJIIJ();
        if (liveAdDataViewModelLJIIJ2 == null || (mutableLiveDataZk1 = liveAdDataViewModelLJIIJ2.Zk1()) == null) {
            return;
        }
        mutableLiveDataZk1.observe(LJIILJJIL().bl1().getValue(), this.k);
    }

    public final void LJJI() throws JSONException {
        LiveAdDataViewModel liveAdDataViewModelLJIIJ;
        boolean z;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        C19H0 value;
        C19H1 c19h1LJIILJJIL;
        InterfaceC1702306eo<C19H0> interfaceC1702306eoBl1;
        Boolean boolValueOf = null;
        if (LJIILIIL() && !this.g) {
            this.g = true;
            C936340aMf.LIZ("AudienceEntry", "start runBackend");
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                long jLIZ = C1233110i5K.LIZ(LJIILLIIL());
                AFLambdaS342S0000000_44 aFLambdaS342S0000000_44 = AFLambdaS342S0000000_44.get$arr$(716);
                ALambdaS1028S0100000_44 aLambdaS1028S0100000_44 = new ALambdaS1028S0100000_44(this, 2);
                C19GO c19goLIZIZ = C19GG.LIZIZ(this.a.LIZ());
                if (c19goLIZIZ != null && c19goLIZIZ.LJIILIIL() && (c19h1LJIILJJIL = c19goLIZIZ.LJIILJJIL()) != null && (interfaceC1702306eoBl1 = c19h1LJIILJJIL.bl1()) != null) {
                    value = interfaceC1702306eoBl1.getValue();
                } else {
                    value = null;
                }
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, jLIZ, null, WindmillBackendResp.class, aFLambdaS342S0000000_44, null, aLambdaS1028S0100000_44, null, value, null, false, false, false, 3920, null);
            }
        }
        C936340aMf.LIZ("AudienceEntry", "try request cmm api");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backendDataResponded = ");
        sb.append(this.f);
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isContextAttached = ");
        sb2.append(this.a.LIZJ());
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isRoomStateAttached = ");
        sb3.append(LJIILIIL());
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("thisRoomShouldSendRequest = ");
        sb4.append(LJJIFFI());
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("vm hasFirstEnterData = ");
        LiveAdDataViewModel liveAdDataViewModelLJIIJ2 = LJIIJ();
        if (liveAdDataViewModelLJIIJ2 != null) {
            if (liveAdDataViewModelLJIIJ2.e != LiveAdDataViewModel.UpdateDataFrom.NONE) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        sb5.append(boolValueOf);
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb5));
        if (this.a.LIZJ() && LJIILIIL() && LJJIFFI() && (liveAdDataViewModelLJIIJ = LJIIJ()) != null && liveAdDataViewModelLJIIJ.e == LiveAdDataViewModel.UpdateDataFrom.NONE) {
            C936340aMf.LIZ("AudienceEntry", "request cmm api now");
            LiveAdDataViewModel liveAdDataViewModelLJIIJ3 = LJIIJ();
            if (liveAdDataViewModelLJIIJ3 != null) {
                liveAdDataViewModelLJIIJ3.Yk1(C1233110i5K.LIZ(LJIILLIIL()), "enter", C21296618Ft.LIZLLL(LJIIZILJ()), C19FO.LIZ.LIZ(C1233110i5K.LIZ(LJIILLIIL())), null, true);
            }
            this.e = true;
        }
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C936340aMf.LIZ("AudienceEntry", "onContextAttached");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19Gf] */
    public C19GS(C21554619Gz provider) {
        boolean zBooleanValue;
        Boolean bool;
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_new_common_slot", Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.i = zBooleanValue;
        this.k = new AObjectS181S0100000_44(this, 207);
        this.f4497m = new C0UNI() { // from class: X.19Gf
            @Override // X.C0UNI
            public final void LIZ(LiveAdDataViewModel.UpdateDataType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.LJIILJJIL().Zk1().setValue(Boolean.FALSE);
            }
        };
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C936340aMf.LIZ("AudienceEntry", "onViewHandlerAttached#registerToolbarLoadFilterOpt");
        if (!this.i) {
            C936340aMf.LIZ("AudienceEntry", "registerToolbarLoadFilterOpt#Disable");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerToolbarLoadFilterOpt, room_info: room_id=");
        sb.append(LJIILLIIL());
        sb.append(",anchor_id=");
        sb.append(LJIILL());
        sb.append(",current_is_anchor=");
        sb.append(LJIIL());
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb));
        C936340aMf.LIZ("AudienceEntry", "before registerToolbarLoadFilter");
        this.a.LIZLLL().LJI(C18568078x.LJ, new ToolbarComponentCheckInterface() { // from class: X.19GU
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                boolean zBooleanValue;
                MutableLiveData<LiveAdItem> mutableLiveDataZk1;
                LiveAdDataViewModel liveAdDataViewModelLJIIJ;
                MutableLiveData<LiveAdItem> mutableLiveDataZk12;
                MutableLiveData<LiveAdItem> mutableLiveDataZk13;
                Boolean bool;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkThenLoad, room info: room_id=");
                sb2.append(this.LIZ.LJIILLIIL());
                sb2.append(", anchor_id=");
                sb2.append(this.LIZ.LJIILL());
                sb2.append(", current_is_anchor=");
                sb2.append(this.LIZ.LJIIL());
                C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb2));
                C21426618mT.LIZ("直播间小风车", "收到直播中台的展示回调");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hasRegisterToolbarLoadFilter = ");
                sb3.append(this.LIZ.j);
                C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb3));
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_opt_transformwidget_load_button", Boolean.FALSE)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    C19GS c19gs = this.LIZ;
                    if (!c19gs.j) {
                        AObjectS58S0400000_44 aObjectS58S0400000_44 = new AObjectS58S0400000_44(c19gs, this, stopLoadCallback, model, loadButton, 0);
                        C936340aMf.LIZ("AudienceEntry", "add adItemObserver");
                        LiveAdDataViewModel liveAdDataViewModelLJIIJ2 = this.LIZ.LJIIJ();
                        if (liveAdDataViewModelLJIIJ2 != null && (mutableLiveDataZk13 = liveAdDataViewModelLJIIJ2.Zk1()) != null) {
                            mutableLiveDataZk13.observe(this.LIZ.LJIILJJIL().bl1().getValue(), aObjectS58S0400000_44);
                        }
                        this.LIZ.j = true;
                    }
                    return true;
                }
                AObjectS58S0400000_44 aObjectS58S0400000_442 = new AObjectS58S0400000_44(this.LIZ, this, stopLoadCallback, model, loadButton, 1);
                C936340aMf.LIZ("AudienceEntry", "add adItemObserver");
                C19GS c19gs2 = this.LIZ;
                AObjectS58S0400000_44 aObjectS58S0400000_443 = c19gs2.l;
                if (aObjectS58S0400000_443 != null && (liveAdDataViewModelLJIIJ = c19gs2.LJIIJ()) != null && (mutableLiveDataZk12 = liveAdDataViewModelLJIIJ.Zk1()) != null) {
                    mutableLiveDataZk12.removeObserver(aObjectS58S0400000_443);
                }
                C19GS c19gs3 = this.LIZ;
                c19gs3.l = aObjectS58S0400000_442;
                LiveAdDataViewModel liveAdDataViewModelLJIIJ3 = c19gs3.LJIIJ();
                if (liveAdDataViewModelLJIIJ3 != null && (mutableLiveDataZk1 = liveAdDataViewModelLJIIJ3.Zk1()) != null) {
                    mutableLiveDataZk1.observe(this.LIZ.LJIILJJIL().bl1().getValue(), aObjectS58S0400000_442);
                }
                this.LIZ.j = true;
                return true;
            }
        });
    }

    public final void LJIJJ(boolean z) {
        if (this.i) {
            return;
        }
        if (z) {
            C21552319Gc c21552319GcLJIJI = LJIJI();
            if (c21552319GcLJIJI != null) {
                this.a.LIZLLL().LJ(c21552319GcLJIJI, C1939907c2.LIZ);
                LJIILJJIL().Zk1().setValue(Boolean.TRUE);
                LJJ();
                return;
            }
            return;
        }
        C21552319Gc c21552319Gc = this.c;
        if (c21552319Gc != null) {
            this.a.LIZLLL().LJIIIIZZ(c21552319Gc, C1939907c2.LIZ);
        }
        this.c = null;
        LJIILJJIL().Zk1().setValue(Boolean.FALSE);
    }

    public final void LJIJJLI(String str) {
        String logExtra;
        MutableLiveData<LiveAdItem> mutableLiveDataZk1;
        LiveAdItem value;
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "live_ad";
        c19ejLIZ.LJFF("toast");
        c19ejLIZ.LJFF = str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("anchor_id", LJIILL());
        jSONObject.put("room_id", LJIILLIIL());
        jSONObject.put("live_time", SystemClock.elapsedRealtime() - this.h);
        c19ejLIZ.LIZ(jSONObject);
        LiveAdDataViewModel liveAdDataViewModelLJIIJ = LJIIJ();
        if (liveAdDataViewModelLJIIJ == null || (mutableLiveDataZk1 = liveAdDataViewModelLJIIJ.Zk1()) == null || (value = mutableLiveDataZk1.getValue()) == null || (logExtra = value.getLogExtra()) == null) {
            logExtra = "";
        }
        c19ejLIZ.LIZLLL(logExtra);
        c19ejLIZ.LJII();
    }

    public final void LJIL(LiveAdItem liveAdItem) {
        C19GK c19gk;
        Bundle bundleLJIJ;
        C19GK c19gk2;
        C19FT c19ftLJIJI;
        IHostLiveAd iHostLiveAdLJIILIIL;
        ILiveAdService iLiveAdService;
        ILiveService liveService = TTLiveService.getLiveService();
        HashMap<String, String> mapInitLiveParamsBeforeOpenMiniApp = null;
        if (liveService != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null) {
            mapInitLiveParamsBeforeOpenMiniApp = iLiveAdService.initLiveParamsBeforeOpenMiniApp();
        }
        if (!TextUtils.isEmpty(liveAdItem.getMpUrl()) && (iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL()) != null && Intrinsics.areEqual(iHostLiveAdLJIILIIL.openMiniApp(LJIIIZ(), liveAdItem.getMpUrl(), true, mapInitLiveParamsBeforeOpenMiniApp), Boolean.TRUE)) {
            return;
        }
        String uniqueKey = this.a.LIZ();
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveAdRoomController liveAdRoomControllerLIZ = C19GG.LIZ(uniqueKey);
        if (liveAdRoomControllerLIZ != null && (c19gk = liveAdRoomControllerLIZ.u) != null && (bundleLJIJ = c19gk.LJIJ(liveAdItem)) != null) {
            String uniqueKey2 = this.a.LIZ();
            Intrinsics.checkNotNullParameter(uniqueKey2, "uniqueKey");
            LiveAdRoomController liveAdRoomControllerLIZ2 = C19GG.LIZ(uniqueKey2);
            if (liveAdRoomControllerLIZ2 != null && (c19gk2 = liveAdRoomControllerLIZ2.u) != null && (c19ftLJIJI = c19gk2.LJIJI(bundleLJIJ)) != null) {
                c19ftLJIJI.show();
            }
        }
    }

    @Override // X.InterfaceC21554519Gy
    public final void LJI(InterfaceC1427060n89 message) throws JSONException {
        List<LiveAdItem> listLIZJ;
        Intrinsics.checkNotNullParameter(message, "message");
        long messageType = message.getMessageType();
        String messageContent = message.getMessageContent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("messageType = ");
        sb.append(messageType);
        sb.append(", messageContent = ");
        sb.append(messageContent);
        C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb));
        if (messageType == 1) {
            C936340aMf.LIZ("AudienceEntry", "receive add component message");
            if (LJIIZILJ().getExtra().getBoolean("EXTRA_BOOL_ROOM_FORBID_COMMERCE_CARD")) {
                C936340aMf.LIZ("AudienceEntry", "isForbidLiveAdComponent");
                return;
            }
            C936340aMf.LIZ("AudienceEntry", "viewModel on receive room msg");
            LiveAdDataViewModel liveAdDataViewModelLJIIJ = LJIIJ();
            if (liveAdDataViewModelLJIIJ != null) {
                liveAdDataViewModelLJIIJ.al1(C1233110i5K.LIZ(LJIILLIIL()), messageContent, C21296618Ft.LIZLLL(LJIIZILJ()));
            }
            C19H1 c19h1LJIILJJIL = LJIILJJIL();
            ((InterfaceC1162304Zu) c19h1LJIILJJIL.n.LIZ(c19h1LJIILJJIL, C19H1.r[12])).setValue(Boolean.FALSE);
            return;
        }
        if (messageType == 2 && messageContent != null && !TextUtils.isEmpty(messageContent)) {
            C936340aMf.LIZ("AudienceEntry", "receive remove component message");
            C21550619Fl c21550619FlLIZ = C20549915Mo.LIZ(messageContent);
            String id = null;
            if (c21550619FlLIZ != null) {
                listLIZJ = c21550619FlLIZ.LIZJ();
            } else {
                listLIZJ = null;
            }
            LiveAdItem liveAdItemLIZIZ = C19FO.LIZ.LIZIZ(C1233110i5K.LIZ(LJIILLIIL()));
            if (liveAdItemLIZIZ != null) {
                id = liveAdItemLIZIZ.getId();
            }
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                Iterator<LiveAdItem> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getId(), id)) {
                        LJIJJ(false);
                        return;
                    }
                }
                return;
            }
            C21550619Fl c21550619FlLIZ2 = C20549915Mo.LIZ(messageContent);
            if (c21550619FlLIZ2 == null || c21550619FlLIZ2.LIZ() == null) {
                return;
            }
            LJIJJ(false);
        }
    }

    public static String LJIJ(View view, boolean z) {
        if (view == null) {
            return null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9398.d3876", Boolean.valueOf(z));
        btmItemBuilder.withView(view);
        return btmSDK.createBtmId(btmItemBuilder.build());
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJ(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        if (Intrinsics.areEqual(behaviorClassName, "Transform_Toolbar_Audience")) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1 = LJIILJJIL().al1();
            Boolean bool = Boolean.TRUE;
            interfaceC1162204ZtAl1.setValue(bool);
            LJIILJJIL().Zk1().setValue(bool);
            LJJ();
        }
    }

    @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        if (Intrinsics.areEqual(behaviorClassName, "Transform_Toolbar_Audience")) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1 = LJIILJJIL().al1();
            Boolean bool = Boolean.FALSE;
            interfaceC1162204ZtAl1.setValue(bool);
            LJIILJJIL().Zk1().setValue(bool);
            this.c = null;
        }
    }
}
