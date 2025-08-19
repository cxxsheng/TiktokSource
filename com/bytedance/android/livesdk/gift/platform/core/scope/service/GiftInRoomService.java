package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C1486800ogV;
import X.C1640950sh8;
import X.C1641980sin;
import X.C1644650sn6;
import X.C1644670sn8;
import X.C1646420spx;
import X.C1646440spz;
import X.C1647600srr;
import X.C183P;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC1641350shm;
import X.InterfaceC1643200skl;
import X.InterfaceC1646030spK;
import X.InterfaceC912090ZjY;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.ai.GiftAsyncSortManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.GroupAnchorsLynxWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftInRoomService implements InterfaceC1646030spK {
    public final C1647600srr a;
    public final GiftReceiverRepoService b;
    public final C1644650sn6 c;
    public final CompositeDisposable d;
    public Pair<GiftContext, ? extends Disposable> e;

    @Override // X.InterfaceC1646030spK
    public final void syncMultiAnchorList() {
        GiftReceiverRepoService giftReceiverRepoService = this.b;
        giftReceiverRepoService.LJJIJLIJ(3, GiftReceiverRepoService.LIZIZ(giftReceiverRepoService.e.getMultiAnchorService().LJII()));
        giftReceiverRepoService.LJIJJ();
    }

    @Override // X.InterfaceC1646030spK
    public final void OB() {
        this.b.LJIJ();
        final C1644650sn6 c1644650sn6 = this.c;
        c1644650sn6.c = c1644650sn6.LIZ().intValue();
        final AObjectS169S0100000_32 aObjectS169S0100000_32 = new AObjectS169S0100000_32(c1644650sn6, 38);
        c1644650sn6.a.observe("data_link_state", aObjectS169S0100000_32, true);
        c1644650sn6.b.add(new Disposable() { // from class: X.0sn5
            public boolean a;

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.a;
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                c1644650sn6.a.removeObserver("data_link_state", aObjectS169S0100000_32);
                this.a = true;
            }
        });
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable second;
        IGiftService iGiftService = (IGiftService) ServiceManager.getService(IGiftService.class);
        if (iGiftService != null) {
            iGiftService.unRegisterInRoomService();
        }
        GiftAsyncSortManager value = GiftAsyncSortManager.LJFF.getValue();
        value.getClass();
        if (!C1641980sin.LJII() && value.LIZLLL.LIZ()) {
            value.LIZJ = false;
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), value.LJ);
            ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).removeGiftAsyncSortCallback();
            value.LIZ = null;
            value.LIZIZ.clear();
        }
        this.d.dispose();
        Pair<GiftContext, ? extends Disposable> pair = this.e;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        IGiftService iGiftService = (IGiftService) ServiceManager.getService(IGiftService.class);
        if (iGiftService != null) {
            iGiftService.registerInRoomService(this);
        }
        GiftImageLoader.LIZ.getClass();
        GiftImageLoader.LJIIJ = ((Number) C1646440spz.LJJJJIZL.getValue(null, C1646440spz.LIZ[44])).intValue();
        final GiftAsyncSortManager value = GiftAsyncSortManager.LJFF.getValue();
        value.getClass();
        if (!C1641980sin.LJII() && value.LIZLLL.LIZ()) {
            value.LIZJ = true;
            GlobalHandler.LIZIZ().postDelayed(value.LJ, value.LIZLLL.LIZLLL());
            ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).eh0(new InterfaceC912090ZjY() { // from class: X.0slD
                @Override // X.InterfaceC912090ZjY
                public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
                    String strOptString;
                    boolean z;
                    String str;
                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                    GiftAsyncSortManager giftAsyncSortManager = value;
                    giftAsyncSortManager.getClass();
                    if (jSONObject != null && (strOptString = jSONObject.optString("action_name")) != null) {
                        if (Intrinsics.areEqual(strOptString, "gift_panel_async_sort")) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                            if (jSONObjectOptJSONObject != null) {
                                long jLIZIZ = C946800adX.LIZIZ() - GiftListRepo.LIZJ;
                                if (jLIZIZ < giftAsyncSortManager.LIZLLL.LIZJ()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                HashMap<String, String> map = giftAsyncSortManager.LIZIZ;
                                if (z) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                map.put("intercept", str);
                                giftAsyncSortManager.LIZIZ.put("time_diff", String.valueOf(jLIZIZ));
                                String strOptString2 = jSONObjectOptJSONObject.optString("need_sort");
                                giftAsyncSortManager.LIZIZ.put("need_sort", strOptString2);
                                giftAsyncSortManager.LIZIZ.put("trigger", jSONObjectOptJSONObject.optString("trigger"));
                                giftAsyncSortManager.LIZIZ.put("pitaya_trace_id", jSONObject.optString("pitaya_trace_id"));
                                if (!z && Intrinsics.areEqual(strOptString2, ProfileManager.VERSION)) {
                                    giftAsyncSortManager.LIZ = jSONObjectOptJSONObject.optJSONObject("features");
                                    ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).syncGiftList(11);
                                    return null;
                                }
                                giftAsyncSortManager.LIZ("");
                                return null;
                            }
                            return null;
                        }
                        if (!Intrinsics.areEqual(strOptString, "gift_panel_data_fetch")) {
                            return null;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("user_consume_info_level", C1649330sue.LJIL());
                        return jSONObject2;
                    }
                    return null;
                }
            });
        }
        this.e = C183P.LIZ(AFLambdaS330S0000000_32.get$arr$(169));
        C1640950sh8.LIZ = ((Boolean) C1646420spx.LJIJI.getValue(null, C1646420spx.LIZ[18])).booleanValue();
    }

    @Override // X.InterfaceC1646030spK
    public final void openGroupLiveDialog(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1647600srr c1647600srr = this.a;
        c1647600srr.getClass();
        if (!C1641980sin.LJIIJ()) {
            C21198317qk.LIZ(R.string.__res_0x7f119991, 0);
            return;
        }
        c1647600srr.e.LJJIIZ();
        GroupAnchorsLynxWrapper groupAnchorsLynxWrapper = c1647600srr.f3534m;
        if (groupAnchorsLynxWrapper == null) {
            return;
        }
        groupAnchorsLynxWrapper.LIZIZ();
    }

    public final void LIZ(int i) {
        Context context;
        Bundle bundle = new Bundle();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "live_detail";
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        if (interfaceC1641350shmLIZJ != null && (context = interfaceC1641350shmLIZJ.getContext()) != null) {
            this.d.add(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(context, new ALambdaS80S0201000_30(objectRef, (Ref.ObjectRef<String>) i, (int) bundle, (Bundle) 10)).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(BuildConfig.VERSION_CODE), 230), new AConsumerS119S0100000_32((Function1) AFLambdaS378S0000000_20.get$arr$(18), 230)));
        }
    }

    public GiftInRoomService(C1647600srr dialogService, GiftReceiverRepoService receiverRepoService, C1644650sn6 giftlinkModeBroadcastService) {
        Intrinsics.checkNotNullParameter(dialogService, "dialogService");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(giftlinkModeBroadcastService, "giftlinkModeBroadcastService");
        this.a = dialogService;
        this.b = receiverRepoService;
        this.c = giftlinkModeBroadcastService;
        this.d = new CompositeDisposable();
    }
}
