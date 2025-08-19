package com.bytedance.android.live.broadcast;

import X.C04YG;
import X.C1162004Zr;
import X.C1394005Qx;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C296960Bdj;
import X.C639220OvV;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1477200oR1;
import X.InterfaceC1641440shv;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC639290Ovc;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.cast.view.CastFloatDialog;
import com.bytedance.android.live.broadcast.cast.view.CastFloatLittleDialog;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS11S0000100_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class BroadcastCastManager implements InterfaceC1641440shv {
    public static final Set<Long> i = new LinkedHashSet();
    public static final Lazy<BroadcastCastManager> j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS328S0000000_30.get$arr$(18));
    public boolean a;
    public C639220OvV b;
    public long c;
    public final CompositeDisposable d = new CompositeDisposable();
    public CastFloatDialog e;
    public CastFloatLittleDialog f;
    public ViewGroup g;
    public ViewGroup.LayoutParams h;

    @Override // X.InterfaceC1641440shv
    public final void onEnterRoom() {
    }

    @Override // X.InterfaceC1641440shv
    public final void onExitRoom() {
        LJ();
    }

    public final void LIZIZ() {
        InterfaceC1162704Zy<WeakReference<SurfaceView>> interfaceC1162704ZyUm1;
        WeakReference<SurfaceView> value;
        SurfaceView surfaceView;
        C1394005Qx c1394005Qx;
        C639220OvV c639220OvV = this.b;
        if (c639220OvV != null && (c1394005Qx = c639220OvV.LJIIL) != null && c1394005Qx.LIZ) {
            return;
        }
        Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyUm1 = roomContextLIZLLL.Um1()) != null && (value = interfaceC1162704ZyUm1.getValue()) != null && (surfaceView = value.get()) != null) {
            this.g = (ViewGroup) surfaceView.getParent();
            this.h = surfaceView.getLayoutParams();
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView);
            }
            Intrinsics.checkNotNull(topActivity);
            CastFloatLittleDialog castFloatLittleDialog = new CastFloatLittleDialog(topActivity, 85, this.b, surfaceView);
            this.f = castFloatLittleDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(castFloatLittleDialog);
        }
    }

    public final void LIZJ() {
        Context context;
        InterfaceC1162704Zy<WeakReference<SurfaceView>> interfaceC1162704ZyUm1;
        WeakReference<SurfaceView> value;
        SurfaceView surfaceView;
        CastFloatLittleDialog castFloatLittleDialog;
        C1394005Qx c1394005Qx;
        C639220OvV c639220OvV = this.b;
        if (c639220OvV != null && (c1394005Qx = c639220OvV.LJIIL) != null && c1394005Qx.LIZ) {
            return;
        }
        CastFloatLittleDialog castFloatLittleDialog2 = this.f;
        if (castFloatLittleDialog2 != null) {
            context = castFloatLittleDialog2.getContext();
        } else {
            context = null;
        }
        if (LIZLLL(context) && (castFloatLittleDialog = this.f) != null) {
            castFloatLittleDialog.dismiss();
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyUm1 = roomContextLIZLLL.Um1()) != null && (value = interfaceC1162704ZyUm1.getValue()) != null && (surfaceView = value.get()) != null && this.h != null) {
            ViewGroup viewGroup = (ViewGroup) surfaceView.getParent();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, this.h);
            ViewGroup viewGroup2 = this.g;
            if (viewGroup2 != null) {
                viewGroup2.addView(surfaceView);
            }
        }
    }

    public final void LJI() {
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        C639220OvV c639220OvV = this.b;
        if (c639220OvV != null) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CAST_STOP, "room", null, null);
            c944660aa5LIZJ.LIZJ(C1162004Zr.LIZIZ(c639220OvV.LIZ));
            c944660aa5LIZJ.LJIIIIZZ(c639220OvV, "castOptions");
            c944660aa5LIZJ.LIZ().LIZ();
        }
        if (this.b != null) {
            long roomId = 0;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            }
            C639220OvV c639220OvV2 = this.b;
            if (c639220OvV2 == null || (str = c639220OvV2.LIZLLL) == null) {
                str = "";
            }
            ((BroadcastCastApi) LiveClient.get().getService(BroadcastCastApi.class)).switchCastStatus(roomId, 2L, 1L, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 9), 15), new AConsumerS117S0100000_30((Function1) new ALambdaS11S0000100_2(roomId, 0), 15), new Action() { // from class: X.0oR5
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    public final void LJ() {
        boolean z;
        Context context;
        Room value;
        String idString;
        String idStr;
        LiveMode value2;
        String str;
        int i2;
        Activity activity;
        View viewFindViewById;
        InterfaceC1162704Zy<WeakReference<SurfaceView>> interfaceC1162704ZyUm1;
        WeakReference<SurfaceView> value3;
        SurfaceView surfaceView;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        User owner;
        InterfaceC1162204Zt<Room> room;
        InterfaceC639290Ovc interfaceC639290Ovc;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        CastFloatDialog castFloatDialog;
        InterfaceC1477200oR1 interfaceC1477200oR1;
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("anchor_cast");
        C639220OvV c639220OvV = this.b;
        if (c639220OvV != null && (interfaceC1477200oR1 = c639220OvV.LJ) != null) {
            interfaceC1477200oR1.LIZJ(true);
        }
        C639220OvV c639220OvV2 = this.b;
        if (c639220OvV2 != null && c639220OvV2.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        LJFF(false, z);
        C296960Bdj c296960Bdj = CastFloatDialog.Companion;
        int iLIZIZ = (int) C1621630sBy.LIZIZ(12.0f);
        c296960Bdj.getClass();
        CastFloatDialog.dialogX = iLIZIZ;
        CastFloatDialog.dialogY = (int) C1621630sBy.LIZIZ(12.0f);
        CastFloatDialog castFloatDialog2 = this.e;
        Context context2 = null;
        if (castFloatDialog2 != null) {
            context = castFloatDialog2.getContext();
        } else {
            context = null;
        }
        if (LIZLLL(context) && (castFloatDialog = this.e) != null) {
            castFloatDialog.dismiss();
        }
        LIZJ();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtIsCasting = roomContextLIZLLL.isCasting()) != null) {
            interfaceC1162204ZtIsCasting.setValue(Boolean.FALSE);
        }
        C639220OvV c639220OvV3 = this.b;
        if (c639220OvV3 != null && (interfaceC639290Ovc = c639220OvV3.LJIIIZ) != null) {
            interfaceC639290Ovc.LJ();
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.c) / 1000;
        this.c = 0L;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[6];
        if (value != null && (owner = value.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(idStr));
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL3.Yl1()) != null) {
            value2 = interfaceC1702306eoYl1.getValue();
        } else {
            value2 = null;
        }
        pairArr[2] = TuplesKt.to("live_type", C1162004Zr.LIZ(value2));
        if (currentScene == 0) {
            str = "single";
        } else {
            str = "multi";
        }
        pairArr[3] = TuplesKt.to("cast_scene", str);
        pairArr[4] = TuplesKt.to("duration", String.valueOf(jElapsedRealtime));
        C639220OvV c639220OvV4 = this.b;
        if (c639220OvV4 != null) {
            i2 = c639220OvV4.LIZ;
        } else {
            i2 = 0;
        }
        pairArr[5] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i2));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_screenprojection_end", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL4 != null && (interfaceC1162704ZyUm1 = roomContextLIZLLL4.Um1()) != null && (value3 = interfaceC1162704ZyUm1.getValue()) != null && (surfaceView = value3.get()) != null) {
            context2 = surfaceView.getContext();
        }
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            viewFindViewById.requestLayout();
        }
        this.d.dispose();
    }

    public static boolean LIZLLL(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                return true;
            }
            return false;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity2 = (Activity) baseContext;
                if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LIZ(C639220OvV c639220OvV) {
        if (c639220OvV.LJIILIIL) {
            return;
        }
        Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        CastFloatDialog castFloatDialog = new CastFloatDialog(topActivity, c639220OvV, 51);
        this.e = castFloatDialog;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(castFloatDialog);
    }

    public final void LJFF(boolean z, boolean z2) throws JSONException {
        String str;
        int i2;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
            value = liveStream.getValue();
        }
        JSONObject jSONObject = new JSONObject();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        jSONObject.put("is_castScreening", z);
        jSONObject.put("is_Applet", z2);
        if (currentScene == 0) {
            str = "single";
        } else {
            str = "multi";
        }
        jSONObject.put("cast_scene", str);
        C639220OvV c639220OvV = this.b;
        if (c639220OvV != null) {
            i2 = c639220OvV.LIZ;
        } else {
            i2 = 0;
        }
        jSONObject.put("cast_biz_value", C1162004Zr.LIZIZ(i2));
        if (value != null) {
            value.addSeiField("common_in_anchor_cast_sei", jSONObject, -1, true, true);
        }
    }
}
