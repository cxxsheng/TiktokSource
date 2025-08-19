package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.AbstractC1816306xC;
import X.C04YG;
import X.C078W;
import X.C0XNL;
import X.C1295704vQ;
import X.C1618560s71;
import X.C1618620s77;
import X.C1673506aA;
import X.C18452074l;
import X.C1888507Lc;
import X.C1888607Ld;
import X.C1923907Ys;
import X.C1936507bU;
import X.C1938507bo;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1618650s7A;
import X.InterfaceC1618660s7B;
import X.InterfaceC1940407c7;
import X.InterfaceC2340831GdK;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseAudienceBehavior;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class ToolbarGroupPurchaseAudienceBehavior implements C078W, Observer<KVData>, ILivePreviewBusinessInject {
    public final Context a;
    public DataCenter b;
    public RoomContext c;
    public Room d;
    public C1618620s77 e;
    public final JSONObject f;
    public View g;
    public InterfaceC1618650s7A h;
    public boolean i;
    public ILivePreviewBusinessBridge j;
    public C1618560s71 k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1618660s7B f6388m;
    public DialogFragment n;
    public final C1938507bo o;

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final IHostLiveLocalLife LIZJ() {
        return (IHostLiveLocalLife) this.l.getValue();
    }

    public final boolean LJFF() {
        Room room = this.d;
        if (room == null || room.isStar()) {
            return false;
        }
        if (!room.isThirdParty && !room.isScreenshot) {
            return false;
        }
        return true;
    }

    public final boolean LJI() {
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            return Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool);
        }
        return false;
    }

    public static void LJIIIIZZ() {
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL instanceof FragmentActivity) {
            String strLIZIZ = C1923907Ys.LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ)) {
                IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class);
                Intrinsics.checkNotNull(strLIZIZ);
                iHostLiveLocalLife.openUrlByBullet(activityLIZLLL, strLIZIZ);
            } else {
                Uri uriLIZ = C1923907Ys.LIZ();
                if (uriLIZ == null) {
                    return;
                }
                ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(activityLIZLLL, uriLIZ, null);
            }
        }
    }

    public final void LJII() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("program_type", "little_windmill");
        linkedHashMap.put("source", "bottom_toolbar");
        LJIIJ(linkedHashMap, "enter_from_merge", "enter_method");
        C2359291HGy.LIZLLL().sendLog("livesdk_small_program_audience_icon_show", linkedHashMap, Room.class);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0s71, com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback, java.lang.Object] */
    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.j = bridge;
        ?? r0 = new ILiveEnterRoomCallback() { // from class: X.0s71
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) throws JSONException {
                long id;
                String ownerUserIdString;
                String strLIZJ;
                String strLJFF;
                String strLJ;
                Intrinsics.checkNotNullParameter(session, "session");
                ILiveEnterRoomParams iLiveEnterRoomParamsSimple = ILiveEnterRoomParams.Companion.simple(EnterKey.PreviewLifeIcon.INSTANCE, "local_service");
                ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior = this.LIZ;
                Bundle businessBundle = iLiveEnterRoomParamsSimple.getBusinessBundle();
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "icon");
                jSONObject2.put("action", "open_shelf");
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                Room room = toolbarGroupPurchaseAudienceBehavior.d;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                jSONObject4.put("room_id", id);
                Room room2 = toolbarGroupPurchaseAudienceBehavior.d;
                if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "0";
                }
                jSONObject4.put("anchor_id", ownerUserIdString);
                jSONObject4.put("icon_type", "house");
                C1618620s77 c1618620s77 = toolbarGroupPurchaseAudienceBehavior.e;
                String strLIZIZ = null;
                if (c1618620s77 != null) {
                    strLIZJ = c1618620s77.LIZJ();
                } else {
                    strLIZJ = null;
                }
                jSONObject4.put("lynx_url", toolbarGroupPurchaseAudienceBehavior.LIZ(strLIZJ, null));
                C1618620s77 c1618620s772 = toolbarGroupPurchaseAudienceBehavior.e;
                if (c1618620s772 != null) {
                    strLJFF = c1618620s772.LJFF();
                } else {
                    strLJFF = null;
                }
                jSONObject4.put("url", strLJFF);
                C1618620s77 c1618620s773 = toolbarGroupPurchaseAudienceBehavior.e;
                if (c1618620s773 != null) {
                    strLJ = c1618620s773.LJ();
                } else {
                    strLJ = null;
                }
                jSONObject4.put(MiPushMessage.KEY_TITLE, strLJ);
                jSONObject4.put("is_portrait", toolbarGroupPurchaseAudienceBehavior.LJI());
                jSONObject4.put("is_landscape_room", toolbarGroupPurchaseAudienceBehavior.LJFF());
                jSONObject4.put("enter_from_merge", toolbarGroupPurchaseAudienceBehavior.f.optString("enter_from_merge"));
                jSONObject4.put("action_type", toolbarGroupPurchaseAudienceBehavior.f.optString("action_type"));
                jSONObject4.put("request_id", toolbarGroupPurchaseAudienceBehavior.f.optString("request_id"));
                jSONObject4.put("is_other_channel", toolbarGroupPurchaseAudienceBehavior.f.optString("is_other_channel"));
                jSONObject4.put("enter_method", toolbarGroupPurchaseAudienceBehavior.f.optString("enter_method"));
                C1618620s77 c1618620s774 = toolbarGroupPurchaseAudienceBehavior.e;
                if (c1618620s774 != null) {
                    strLIZIZ = c1618620s774.LIZIZ();
                }
                jSONObject4.put("log_extra", strLIZIZ);
                jSONObject4.put("video_id", toolbarGroupPurchaseAudienceBehavior.f.optString("video_id"));
                jSONObject4.put("auto_open_shelf", false);
                jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject4);
                jSONObject2.put("open_shelf_params", jSONObject3);
                jSONObject.put("preview_params", jSONObject2);
                businessBundle.putString("locallife_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return iLiveEnterRoomParamsSimple;
            }
        };
        this.k = r0;
        Intrinsics.checkNotNull(r0);
        return r0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarGroupPurchaseAudienceBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.07bo] */
    public ToolbarGroupPurchaseAudienceBehavior(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.f = new JSONObject();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(469));
        this.o = new InterfaceC1940407c7() { // from class: X.07bo
            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                return ToolbarButton.GROUP_PURCHASE_AUDIENCE;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                return C1938407bn.LIZIZ;
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                String strLIZ;
                ALogger.i("AnimationCenterScheduler", "start group purchase");
                IHostLiveLocalLife iHostLiveLocalLifeLIZJ = this.LIZ.LIZJ();
                if (iHostLiveLocalLifeLIZJ != null) {
                    DataCenter dataCenter = this.LIZ.b;
                    if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                        strLIZ = "";
                    }
                    return iHostLiveLocalLifeLIZJ.startIconAnimation(strLIZ, j);
                }
                return false;
            }
        };
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) throws JSONException {
        Object obj;
        C1888607Ld c1888607Ld;
        C1618620s77 c1618620s77 = null;
        if (c1888507Lc != null && (c1888607Ld = c1888507Lc.LJIIJJI) != null) {
            obj = c1888607Ld.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof C1618620s77) {
            c1618620s77 = (C1618620s77) obj;
        }
        this.e = c1618620s77;
        if (this.i) {
            return;
        }
        boolean z = false;
        if (c1888507Lc != null && c1888507Lc.LJIIJJI.LIZIZ) {
            z = true;
        }
        LJ(z);
        LJII();
    }

    @Override // X.C078W
    public final void KC(C1888507Lc c1888507Lc) {
        String str;
        long roomId;
        String strLIZ;
        String str2 = "";
        if (c1888507Lc == null || (str = c1888507Lc.LIZLLL) == null) {
            str = "";
        }
        Room room = this.d;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ = LIZJ();
        if (iHostLiveLocalLifeLIZJ != null) {
            InterfaceC2340831GdK interfaceC2340831GdK = new InterfaceC2340831GdK() { // from class: X.0s73
                @Override // X.InterfaceC2340831GdK
                public final void onFailed(Throwable th) {
                    String message;
                    if (th != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    if (Intrinsics.areEqual(message, "empty data")) {
                        this.LIZ.LIZLLL(4);
                    }
                }

                @Override // X.InterfaceC2340831GdK
                public final void LIZ(C1618620s77 c1618620s77) throws JSONException {
                    C1618620s77 c1618620s772;
                    C1484910odS c1484910odSLIZ;
                    List<String> listLIZIZ;
                    C1618620s77 c1618620s773;
                    C1618620s77 c1618620s774;
                    C1484910odS c1484910odSLIZ2;
                    List<String> listLIZIZ2;
                    InterfaceC1618680s7D value;
                    String strLIZ2;
                    InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
                    ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior = this.LIZ;
                    toolbarGroupPurchaseAudienceBehavior.e = c1618620s77;
                    int i = 2;
                    if (toolbarGroupPurchaseAudienceBehavior.LJI() && (c1618620s773 = this.LIZ.e) != null && c1618620s773.LIZ() != null && (c1618620s774 = this.LIZ.e) != null && (c1484910odSLIZ2 = c1618620s774.LIZ()) != null && (listLIZIZ2 = c1484910odSLIZ2.LIZIZ()) != null && !listLIZIZ2.isEmpty()) {
                        ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior2 = this.LIZ;
                        if (!toolbarGroupPurchaseAudienceBehavior2.i) {
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, toolbarGroupPurchaseAudienceBehavior2.b, 0L, 2);
                            if (roomContextLIZLLL != null && (interfaceC1702406epNl1 = roomContextLIZLLL.nl1()) != null) {
                                value = interfaceC1702406epNl1.getValue();
                            } else {
                                value = null;
                            }
                            if ((value instanceof InterfaceC1618680s7D) && value != null && value.oe(7)) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("error_code", String.valueOf(5));
                                IHostLiveLocalLife iHostLiveLocalLifeLIZJ2 = toolbarGroupPurchaseAudienceBehavior2.LIZJ();
                                if (iHostLiveLocalLifeLIZJ2 != null) {
                                    DataCenter dataCenter = toolbarGroupPurchaseAudienceBehavior2.b;
                                    if (dataCenter == null || (strLIZ2 = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                                        strLIZ2 = "";
                                    }
                                    iHostLiveLocalLifeLIZJ2.sendLog(strLIZ2, "live_life_icon_show_error", linkedHashMap);
                                    return;
                                }
                                return;
                            }
                            toolbarGroupPurchaseAudienceBehavior2.LJ(true);
                            C1673506aA.LJFF().LIZ(ToolbarButton.GROUP_PURCHASE_AUDIENCE.extended());
                            toolbarGroupPurchaseAudienceBehavior2.LJII();
                            return;
                        }
                        return;
                    }
                    ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior3 = this.LIZ;
                    if (toolbarGroupPurchaseAudienceBehavior3.LJI()) {
                        C1618620s77 c1618620s775 = toolbarGroupPurchaseAudienceBehavior3.e;
                        if (c1618620s775 != null && c1618620s775.LIZ() != null && (c1618620s772 = toolbarGroupPurchaseAudienceBehavior3.e) != null && (c1484910odSLIZ = c1618620s772.LIZ()) != null && (listLIZIZ = c1484910odSLIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                            i = -1;
                        } else {
                            i = 5;
                        }
                    }
                    toolbarGroupPurchaseAudienceBehavior3.LIZLLL(i);
                }
            };
            DataCenter dataCenter = this.b;
            if (dataCenter != null && (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) != null) {
                str2 = strLIZ;
            }
            iHostLiveLocalLifeLIZJ.getLifeComponentInfo("push", roomId, interfaceC2340831GdK, str2, str);
        }
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        View view;
        ViewGroup viewGroup;
        InterfaceC1618650s7A interfaceC1618650s7A = this.h;
        if ((interfaceC1618650s7A instanceof InterfaceC1618650s7A) && interfaceC1618650s7A != null && (view = interfaceC1618650s7A.getView()) != null) {
            View view2 = this.g;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && viewGroup.indexOfChild(view) >= 0 && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.h = null;
    }

    public final void LIZLLL(int i) {
        String strLIZ;
        View view;
        ViewGroup viewGroup;
        if (this.i) {
            return;
        }
        C1673506aA.LJFF().LJ(ToolbarButton.GROUP_PURCHASE_AUDIENCE.extended());
        InterfaceC1618650s7A interfaceC1618650s7A = this.h;
        if ((interfaceC1618650s7A instanceof InterfaceC1618650s7A) && interfaceC1618650s7A != null && (view = interfaceC1618650s7A.getView()) != null) {
            View view2 = this.g;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && viewGroup.indexOfChild(view) >= 0 && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.h = null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, String.valueOf(i));
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ = LIZJ();
        if (iHostLiveLocalLifeLIZJ != null) {
            DataCenter dataCenter = this.b;
            if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                strLIZ = "";
            }
            iHostLiveLocalLifeLIZJ.sendLog(strLIZ, "live_life_icon_dismiss", linkedHashMap);
        }
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ2 = LIZJ();
        if (iHostLiveLocalLifeLIZJ2 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(MiPushCommandMessage.KEY_REASON, String.valueOf(i));
            iHostLiveLocalLifeLIZJ2.log("icon_remove", linkedHashMap2);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        String key;
        String strOptString;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != 130381608) {
                if (iHashCode == 1586184680 && key.equals("log_enter_params")) {
                    JSONObject jSONObject = new JSONObject((String) kVData.getData());
                    if (LiveFlavorUtils.isDouyin) {
                        strOptString = C18452074l.LIZJ();
                    } else {
                        strOptString = jSONObject.optString("enter_from_merge");
                    }
                    if (DouPlusUtil.LIZLLL(this.b) || DouPlusUtil.LIZJ(this.b)) {
                        this.f.putOpt("isAd", Boolean.TRUE);
                    }
                    JSONObject jSONObject2 = this.f;
                    jSONObject2.putOpt("enter_from_merge", strOptString);
                    jSONObject2.putOpt("enter_method", jSONObject.optString("enter_method"));
                    jSONObject2.putOpt("request_id", jSONObject.optString("request_id"));
                    jSONObject2.putOpt("is_other_channel", jSONObject.optString("is_other_channel"));
                    jSONObject2.putOpt("value", jSONObject.optString("value"));
                    jSONObject2.putOpt("video_id", jSONObject.optString("video_id"));
                    return;
                }
                return;
            }
            if (!key.equals("log_action_type")) {
                return;
            }
            this.f.put("action_type", kVData.getData());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseAudienceBehavior.LJ(boolean):void");
    }

    public static void LJIIJ(Map map, String... strArr) {
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        Intrinsics.checkNotNull(filter, "null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.PageSourceFilter");
        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
        if (strArr.length == 0) {
            return;
        }
        for (String str2 : strArr) {
            if (abstractC1816306xC.LIZ.containsKey(str2) && (str = abstractC1816306xC.LIZ.get(str2)) != null) {
                map.put(str2, str);
            }
        }
    }

    public final String LIZ(String str, String str2) {
        String strLIZLLL;
        if (str == null) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        C1618620s77 c1618620s77 = this.e;
        if (c1618620s77 != null) {
            strLIZLLL = c1618620s77.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("poi_room_info", strLIZLLL);
        if (str2 != null) {
            builderAppendQueryParameter.appendQueryParameter("source_btm_token", str2);
        }
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZIZ(ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior, View view) {
        String simpleName;
        toolbarGroupPurchaseAudienceBehavior.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarGroupPurchaseAudienceBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too37", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarGroupPurchaseAudienceBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.g = view;
        this.b = dataCenter;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        this.c = roomContextLIZLLL;
        Room value = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        this.d = value;
        this.i = false;
        if (!DataCenterExtensionsKt.isAnchor(dataCenter, false) && LJI()) {
            dataCenter.observe("log_action_type", this, true);
            dataCenter.observe("log_enter_params", this, true);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.i = true;
        if (C1936507bU.LIZ()) {
            ALogger.i("AnimationCenterScheduler", "unregister group purchase");
            IAnimationScheduler.LLJILJIL.getClass();
            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
            if (iAnimationSchedulerLIZ != null) {
                iAnimationSchedulerLIZ.F11(this.o);
            }
        }
        InterfaceC1618660s7B interfaceC1618660s7B = this.f6388m;
        if (interfaceC1618660s7B != null) {
            interfaceC1618660s7B.dismissPage();
        }
        this.f6388m = null;
        DialogFragment dialogFragment = this.n;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        this.n = null;
    }

    public final void LJIIIZ(String str, String str2, boolean z) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        DialogFragment dialogFragment;
        String strLIZ;
        long id;
        String ownerUserIdString;
        String strLIZJ;
        String strLJFF;
        String strLJ;
        String str3;
        View view;
        if (this.e == null) {
            return;
        }
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ = LIZJ();
        DialogFragment liveGoodsShelvesDialogFragment = null;
        String strLIZIZ = null;
        if (iHostLiveLocalLifeLIZJ != null) {
            DataCenter dataCenter = this.b;
            if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                strLIZ = "";
            }
            Bundle bundle = new Bundle();
            Room room = this.d;
            long id2 = 0;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            bundle.putLong("room_id", id);
            UserIdCompat.Companion companion = UserIdCompat.Companion;
            Room room2 = this.d;
            if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            bundle.putLong("anchor_id", companion.toAwemeUserId(ownerUserIdString));
            bundle.putString("icon_type", "house");
            C1618620s77 c1618620s77 = this.e;
            if (c1618620s77 != null) {
                strLIZJ = c1618620s77.LIZJ();
            } else {
                strLIZJ = null;
            }
            bundle.putString("lynx_url", LIZ(strLIZJ, null));
            C1618620s77 c1618620s772 = this.e;
            if (c1618620s772 != null) {
                strLJFF = c1618620s772.LJFF();
            } else {
                strLJFF = null;
            }
            bundle.putString("url", strLJFF);
            C1618620s77 c1618620s773 = this.e;
            if (c1618620s773 != null) {
                strLJ = c1618620s773.LJ();
            } else {
                strLJ = null;
            }
            bundle.putString(MiPushMessage.KEY_TITLE, strLJ);
            bundle.putBoolean("is_portrait", LJI());
            bundle.putBoolean("is_landscape_room", LJFF());
            bundle.putString("enter_from_merge", this.f.optString("enter_from_merge"));
            bundle.putString("action_type", this.f.optString("action_type"));
            bundle.putString("request_id", this.f.optString("request_id"));
            bundle.putString("is_other_channel", this.f.optString("is_other_channel"));
            bundle.putString("enter_method", this.f.optString("enter_method"));
            C1618620s77 c1618620s774 = this.e;
            if (c1618620s774 != null) {
                strLIZIZ = c1618620s774.LIZIZ();
            }
            bundle.putString("log_extra", strLIZIZ);
            bundle.putString("video_id", this.f.optString("video_id"));
            bundle.putBoolean("auto_open_shelf", z);
            bundle.putString("shelf_from_position", str);
            bundle.putString("anchor_product_id", str2);
            if (z) {
                str3 = "c565869.d0";
            } else {
                str3 = "c9398.d208721";
            }
            InterfaceC1618650s7A interfaceC1618650s7A = this.h;
            if ((interfaceC1618650s7A instanceof InterfaceC1618650s7A) && interfaceC1618650s7A != null && (view = interfaceC1618650s7A.getView()) != null && LIZJ() != null) {
                IHostLiveLocalLife iHostLiveLocalLifeLIZJ2 = LIZJ();
                Intrinsics.checkNotNull(iHostLiveLocalLifeLIZJ2);
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("life_req_id", this.f.optString("request_id"));
                Room room3 = this.d;
                if (room3 != null) {
                    id2 = room3.getId();
                }
                pairArr[1] = TuplesKt.to("life_room_id", String.valueOf(id2));
                bundle.putString("source_btm_token", iHostLiveLocalLifeLIZJ2.createBtmSourceToken(view, str3, MapsKt__MapsKt.mutableMapOf(pairArr)));
            }
            liveGoodsShelvesDialogFragment = iHostLiveLocalLifeLIZJ.getLiveGoodsShelvesDialogFragment(strLIZ, bundle);
        }
        this.n = liveGoodsShelvesDialogFragment;
        Activity activityLIZ = C1295704vQ.LIZ(this.a);
        if ((activityLIZ instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (dialogFragment = this.n) != null) {
            dialogFragment.show(supportFragmentManager, "live_goods_shelves_dialog_fragment");
        }
    }
}
