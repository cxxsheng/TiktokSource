package com.bytedance.android.live.broadcast.toolbar.item;

import X.C0A70;
import X.C0BP7;
import X.C0PLW;
import X.C0QCP;
import X.C1441520nVT;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1442180nWX;
import X.InterfaceC1485280oe3;
import X.InterfaceC1882570yyq;
import X.InterfaceC312150C5i;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.model.VideoInteractMode;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.toolbar.item.PreviewVideoTalkRoomToolbarItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PreviewVideoTalkRoomToolbarItem extends PreviewSimpleToolbarItem implements InterfaceC1442180nWX {
    public final StartLiveViewModel L;
    public final Context M;
    public final PreviewWidgetContext N;

    /* renamed from: O, reason: collision with root package name */
    public final CompositeDisposable f5648O;
    public boolean P;
    public int Q;
    public int R;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIJJLI() {
        return LJJIIZ();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIL() {
        return LJJIIZ();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        super.LJJIFFI();
        LJJIIZI(null, null, null, null);
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        this.f5648O.dispose();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJIJI() {
        super.LJIJI();
        LJIIJ(C1621630sBy.LJJIII(R.string.__res_0x7f11a324), false);
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJIJJ() {
        super.LJIJJ();
        LJIIJ(C1621630sBy.LJJIII(R.string.__res_0x7f11a049), false);
    }

    public final boolean LJJIIJZLJL() {
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        Pair<Integer, Integer> value;
        StartLiveViewModel startLiveViewModel = this.L;
        if (startLiveViewModel == null || (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) == null || (value = interfaceC1162704ZyRl1.getValue()) == null || value.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final Map<String, String> LJJIIZ() {
        String str;
        RoomCreateInfo value;
        C0A70 c0a70;
        HashMap map = new HashMap();
        map.put("anchor_id", C1441520nVT.LIZLLL());
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1 = this.N.kl1();
        if (interfaceC1162704ZyKl1 == null || (value = interfaceC1162704ZyKl1.getValue()) == null || (c0a70 = value.U) == null || (str = c0a70.a) == null) {
            str = "live";
        }
        map.put("function_type", str);
        map.put("function_type2", str);
        return map;
    }

    public final void LJJIJ(int i, int i2) {
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        Pair<Integer, Integer> value;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl12;
        InterfaceC1162204Zt<VideoInteractMode> interfaceC1162204ZtSl1;
        VideoInteractMode videoInteractMode;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIm1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1;
        StartLiveViewModel startLiveViewModel2 = this.L;
        if (startLiveViewModel2 != null && (interfaceC1162204ZtGm1 = startLiveViewModel2.gm1()) != null) {
            interfaceC1162204ZtGm1.setValue(Integer.valueOf(i));
        }
        StartLiveViewModel startLiveViewModel3 = this.L;
        if (startLiveViewModel3 != null && (interfaceC1162204ZtIm1 = startLiveViewModel3.im1()) != null) {
            interfaceC1162204ZtIm1.setValue(Integer.valueOf(i2));
        }
        StartLiveViewModel startLiveViewModel4 = this.L;
        if (startLiveViewModel4 != null && (interfaceC1162204ZtSl1 = startLiveViewModel4.Sl1()) != null) {
            if (i == 0) {
                videoInteractMode = VideoInteractMode.NONE;
            } else {
                videoInteractMode = VideoInteractMode.CHATROOM;
            }
            interfaceC1162204ZtSl1.setValue(videoInteractMode);
        }
        if (C0QCP.LIZ.getValue().booleanValue() && (startLiveViewModel = this.L) != null && (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) != null) {
            StartLiveViewModel startLiveViewModel5 = this.L;
            if (startLiveViewModel5 != null && (interfaceC1162704ZyRl12 = startLiveViewModel5.rl1()) != null) {
                value = interfaceC1162704ZyRl12.getValue();
            } else {
                value = null;
            }
            interfaceC1162704ZyRl1.setValue(value);
        }
    }

    @Override // X.InterfaceC1442180nWX
    public final void mM0(Boolean bool, Integer num, Integer num2) {
        CompositeDisposable compositeDisposable = this.f5648O;
        if (compositeDisposable != null && compositeDisposable.isDisposed()) {
            return;
        }
        LJJIIZI(bool, num, num2, "live_take_preview");
    }

    public final void LJJIIZI(Boolean bool, Integer num, Integer num2, String str) {
        String str2;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        boolean zBooleanValue;
        int iIntValue;
        int iIntValue2;
        C0PLW liveByteCastSinkService;
        String str3 = str;
        if (LJJIIJZLJL()) {
            ALogger.i(" PreviewVideoTalkRoom", "vlanscape intercept onClick");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ab62));
            return;
        }
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
            ToastUtil.centerToast("相机连接过程中暂不支持设置");
            return;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null && liveByteCastSinkService.isConnected()) {
            ToastUtil.centerToast("正在使用外接手机摄像头，暂不支持该功能");
            return;
        }
        if (this.k == 1) {
            str2 = "bottom_bar";
        } else {
            str2 = "more_icon";
        }
        if (str3 == null || !IsNotNullOrEmptyKt.isNotNullOrEmpty(str3)) {
            str3 = str2;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            Context context = this.M;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = this.P;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = this.Q;
            }
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = this.R;
            }
            iInteractService.openLiveTalkRoomDialog(context, str3, zBooleanValue, iIntValue, iIntValue2, new InterfaceC1882570yyq() { // from class: X.0nZD
                @Override // X.InterfaceC1882570yyq
                public final void LIZ(int i, int i2, boolean z) throws JSONException {
                    int i3;
                    InterfaceC1162204Zt<VideoInteractMode> interfaceC1162204ZtSl1;
                    VideoInteractMode videoInteractMode;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtIm1;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1;
                    PreviewVideoTalkRoomToolbarItem previewVideoTalkRoomToolbarItem = this.LIZ;
                    previewVideoTalkRoomToolbarItem.P = z;
                    if (z) {
                        previewVideoTalkRoomToolbarItem.Q = i;
                        previewVideoTalkRoomToolbarItem.R = i2;
                        PluginProperty<Integer> pluginProperty = C0C07.LLJJIII;
                        Integer numValueOf = Integer.valueOf(i);
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, numValueOf);
                    }
                    StartLiveViewModel startLiveViewModel = this.LIZ.L;
                    if (startLiveViewModel != null && (interfaceC1162204ZtGm1 = startLiveViewModel.gm1()) != null) {
                        interfaceC1162204ZtGm1.setValue(Integer.valueOf(i));
                    }
                    StartLiveViewModel startLiveViewModel2 = this.LIZ.L;
                    if (startLiveViewModel2 != null && (interfaceC1162204ZtIm1 = startLiveViewModel2.im1()) != null) {
                        interfaceC1162204ZtIm1.setValue(Integer.valueOf(i2));
                    }
                    StartLiveViewModel startLiveViewModel3 = this.LIZ.L;
                    if (startLiveViewModel3 != null && (interfaceC1162204ZtSl1 = startLiveViewModel3.Sl1()) != null) {
                        if (i == 0) {
                            videoInteractMode = VideoInteractMode.NONE;
                        } else {
                            videoInteractMode = VideoInteractMode.CHATROOM;
                        }
                        interfaceC1162204ZtSl1.setValue(videoInteractMode);
                    }
                    PreviewVideoTalkRoomToolbarItem previewVideoTalkRoomToolbarItem2 = this.LIZ;
                    boolean z2 = previewVideoTalkRoomToolbarItem2.P;
                    int i4 = previewVideoTalkRoomToolbarItem2.Q;
                    int i5 = previewVideoTalkRoomToolbarItem2.R;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Scene", i4);
                    jSONObject3.put("UILayout", i5);
                    if (z2) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    jSONObject3.put("AutoOpen", i3);
                    jSONObject2.put("VideoChatInitInfo", jSONObject3);
                    jSONObject.put("59", jSONObject2);
                    linkedHashMap.put("incremental_update_content", jSONObject);
                    CompositeDisposable compositeDisposable = previewVideoTalkRoomToolbarItem2.f5648O;
                    Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(0L, linkedHashMap);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    compositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(73), 158), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(74), 158)));
                }
            });
        }
        if (this.k == 1 && C0BP7.LIZ.getValue().getEnable()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "";
            }
            linkedHashMap.put("live_type", "video_live");
            linkedHashMap.put("anchor_id", currentUserIdStr);
            linkedHashMap.put("request_page", "live_start");
            C2359291HGy.LIZLLL().sendLog("livesdk_multiplayer_icon_click", linkedHashMap, new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewVideoTalkRoomToolbarItem(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.ConfigItem r8, com.bytedance.android.live.broadcast.preview.StartLiveViewModel r9, android.content.Context r10, com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r11, com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene r12) {
        /*
            r7 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "dataContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r7.<init>(r8)
            r7.L = r9
            r7.M = r10
            r7.N = r11
            io.reactivex.disposables.CompositeDisposable r5 = new io.reactivex.disposables.CompositeDisposable
            r5.<init>()
            r7.f5648O = r5
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            com.bytedance.android.live.base.model.user.IUser r0 = r0.getCurrentUser()
            java.lang.String r6 = r0.getSecUid()
            com.bytedance.android.live.network.LiveClient r3 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.api.LinkApi> r0 = com.bytedance.android.live.liveinteract.plantform.api.LinkApi.class
            java.lang.Object r0 = r3.getService(r0)
            com.bytedance.android.live.liveinteract.plantform.api.LinkApi r0 = (com.bytedance.android.live.liveinteract.plantform.api.LinkApi) r0
            r3 = 0
            io.reactivex.Single r3 = r0.getSetting(r3, r6)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Single r6 = r3.compose(r0)
            kotlin.jvm.internal.ALambdaS56S0100100_30 r3 = new kotlin.jvm.internal.ALambdaS56S0100100_30
            r0 = 7
            r3.<init>(r7, r1, r0)
            Y.AConsumerS117S0100000_30 r4 = new Y.AConsumerS117S0100000_30
            r0 = 158(0x9e, float:2.21E-43)
            r4.<init>(r3, r0)
            kotlin.jvm.internal.ALambdaS29S0000100_30 r3 = new kotlin.jvm.internal.ALambdaS29S0000100_30
            r0 = 0
            r3.<init>(r1, r0)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 158(0x9e, float:2.21E-43)
            r1.<init>(r3, r0)
            io.reactivex.disposables.Disposable r0 = r6.subscribe(r4, r1)
            r5.add(r0)
            if (r9 == 0) goto Le8
            X.04Zt r2 = r9.gm1()
            if (r2 == 0) goto L87
            kotlin.jvm.internal.ALambdaS914S0100000_30 r1 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 278(0x116, float:3.9E-43)
            r1.<init>(r7, r0)
            com.bytedance.android.live.core.utils.kt.DataContextExtensionKt.LIZ(r2, r1)
        L87:
            X.06ep r0 = r9.Vl1()
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.PreviewSourceParam r0 = (com.bytedance.android.live.broadcast.api.model.PreviewSourceParam) r0
            if (r0 == 0) goto Le8
            java.lang.String r0 = r0.getQuickLiveSource()
        L99:
            boolean r0 = X.C1443590nYo.LIZ(r0)
            if (r0 == 0) goto Lcc
            if (r12 == 0) goto Lcc
            X.0AsY r1 = r12.j
            if (r1 == 0) goto Lcc
            java.lang.Class<X.0na4> r0 = X.C1444370na4.class
            X.0nb7 r0 = r1.getAbility(r0)
            X.0na4 r0 = (X.C1444370na4) r0
            if (r0 == 0) goto Lcc
            io.reactivex.Observable r3 = r0.LIZ()
            if (r3 == 0) goto Lcc
            kotlin.jvm.internal.ALambdaS914S0100000_30 r2 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 279(0x117, float:3.91E-43)
            r2.<init>(r7, r0)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 158(0x9e, float:2.21E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            if (r0 == 0) goto Lcc
            r7.LIZJ(r0)
        Lcc:
            X.0nPh r0 = X.C1437940nPh.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Ldc
            int r0 = r0.intValue()
            if (r0 == 0) goto Le7
        Ldc:
            if (r12 == 0) goto Le7
            X.0AsY r1 = r12.j
            if (r1 == 0) goto Le7
            java.lang.Class<X.0nWX> r0 = X.InterfaceC1442180nWX.class
            r1.LIZ(r0, r7)
        Le7:
            return
        Le8:
            r0 = 0
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.item.PreviewVideoTalkRoomToolbarItem.<init>(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem, com.bytedance.android.live.broadcast.preview.StartLiveViewModel, android.content.Context, com.bytedance.android.live.broadcast.preview.PreviewWidgetContext, com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene):void");
    }
}
