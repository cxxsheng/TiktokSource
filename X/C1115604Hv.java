package X;

import Y.AConsumerS173S0000000_2;
import Y.AConsumerS268S0200000_2;
import Y.AObjectS64S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.OrientationEventListener;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.AUDIENCE_CAST_STATE_OPT;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115604Hv extends AbstractC1132304Og<LiveContext> {
    public C1120904Jw b;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        C1120904Jw c1120904Jw = this.b;
        if (c1120904Jw != null) {
            c1120904Jw.disable();
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        ((C1116504Ie) c1116204Ib.LIZIZ("RoomDataConst_live_room_player_context")).LIZLLL.getEventHub().getSeiUpdate().observe(c1116204Ib.LJII, new AObjectS64S0200000_2(this, c1116204Ib, 11));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.04Jw, android.view.OrientationEventListener] */
    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(final C1116204Ib c1116204Ib) {
        final C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
        RoomSession roomSession = c04iwLIZJ.LIZLLL;
        final FragmentActivity fragmentActivity = (FragmentActivity) c1116204Ib.LJIIIZ;
        if (fragmentActivity != null && PadConfigUtils.LIZ() && C1125104Lm.LIZ.getValue().booleanValue()) {
            ?? r0 = new OrientationEventListener(fragmentActivity) { // from class: X.04Jw
                @Override // android.view.OrientationEventListener
                public final void onOrientationChanged(int i) {
                    C1115604Hv c1115604Hv = this.LIZJ;
                    C1116204Ib c1116204Ib2 = c1116204Ib;
                    C04IW c04iw = c04iwLIZJ;
                    c1115604Hv.getClass();
                    C1115604Hv.LJIILL(c04iw, c1116204Ib2);
                }
            };
            this.b = r0;
            r0.enable();
        }
        if (C1641006Nx.dl1() == null) {
            new C1641006Nx();
        }
        LJIILL(c04iwLIZJ, c1116204Ib);
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        String str = LiveByteCastUIManager.LIZ;
        c1116204Ib.LJJI.add(RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS268S0200000_2(this, c1116204Ib, 24), new AConsumerS173S0000000_2(9)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(X.C04IW r7, X.C1116204Ib r8) {
        /*
            X.04Lm r0 = X.C1125104Lm.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L57
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 == 0) goto L57
            X.06Nx r6 = X.C1641006Nx.dl1()
            Y.AConsumerS140S0300000_2 r5 = new Y.AConsumerS140S0300000_2
            r0 = 16
            r5.<init>(r6, r8, r7, r0)
            if (r6 == 0) goto L33
            X.04Zt r0 = r6.Zk1()     // Catch: java.lang.Exception -> L3c
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L3c
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L3c
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L33
            r0 = 1
            goto L34
        L33:
            r0 = 0
        L34:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L3c
            r5.accept(r0)     // Catch: java.lang.Exception -> L3c
            goto L48
        L3c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.new2.bu.com21.r.cas1.cas9"
            java.lang.String r2 = "com33casscrstabar"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L48:
            if (r6 == 0) goto L57
            X.04Zt r0 = r6.Zk1()
            io.reactivex.Observable r0 = r0.onValueChanged()
            if (r0 == 0) goto L57
            r0.subscribe(r5)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1115604Hv.LJIILL(X.04IW, X.04Ib):void");
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        RoomSession roomSession;
        Bundle bundle;
        if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
            String enterFromMerge = context.LIZLLL.getString("enter_from_merge", "");
            String string = context.LIZLLL.getString("is_app_login", "");
            String string2 = context.LIZLLL.getString("enable_pad_cast_login", "");
            Bundle bundleLIZ = C276370Alc.LIZ(context.LIZLLL);
            if (bundleLIZ != null) {
                if (TextUtils.isEmpty(string)) {
                    string = bundleLIZ.getString("is_app_login");
                }
                if (TextUtils.isEmpty(string2)) {
                    string2 = bundleLIZ.getString("enable_pad_cast_login");
                }
            }
            boolean zEquals = ProfileManager.VERSION.equals(string);
            boolean zEquals2 = ProfileManager.VERSION.equals(string2);
            boolean zIsLogin = ((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin();
            ArrayList<String> arrayList = C1163004a1.LIZ;
            Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
            if (Intrinsics.areEqual(enterFromMerge, "screen_share_to_pad") && ((!zEquals || zIsLogin || !zEquals2) && PadConfigUtils.LIZJ())) {
                ToastUtil.centerToast("正在播放手机端的直播");
            }
            C04IW c04iwLIZJ = C04IU.LIZJ(context);
            if (Intrinsics.areEqual(enterFromMerge, "scan_share_to_pad") && (roomSession = c04iwLIZJ.LIZLLL) != null && (bundle = roomSession.LIZIZ) != null) {
                LivePadPcLogger.LJ(context.LJIIZILJ, bundle.getString("live.intent.extra.EXTRA_PARAMS", ""));
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LJIIZILJ(C1116204Ib c1116204Ib, String str) {
        if (str.contains("common_in_anchor_cast_sei")) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                boolean z = JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "common_in_anchor_cast_sei"), "is_castScreening");
                boolean z2 = JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "common_in_anchor_cast_sei"), "is_Applet");
                String string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "common_in_anchor_cast_sei"), "cast_scene");
                String string2 = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "common_in_anchor_cast_sei"), "cast_biz_value");
                RoomContext roomContextLIZLLL = C04IU.LIZLLL(c1116204Ib);
                if (z) {
                    if (z2 && !roomContextLIZLLL.yn1().getValue().booleanValue()) {
                        ((IMiddlewareOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)).hideMiniAppExplainCard();
                    }
                    if (!roomContextLIZLLL.yn1().getValue().booleanValue()) {
                        LJIILLIIL(c1116204Ib, string, string2);
                    }
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtYn1 = roomContextLIZLLL.yn1();
                    Boolean bool = Boolean.TRUE;
                    interfaceC1162204ZtYn1.setValue(bool);
                    roomContextLIZLLL.An1().setValue(bool);
                    ((IInteractService) ServiceManager.getService(IInteractService.class)).setLinkEverCast(c1116204Ib.LIZJ.longValue());
                    c1116204Ib.LJIIZILJ.lambda$put$1("data_common_casting_show", bool);
                    return;
                }
                if (AUDIENCE_CAST_STATE_OPT.INSTANCE.getValue().booleanValue()) {
                    if (roomContextLIZLLL.yn1().getValue().booleanValue()) {
                        roomContextLIZLLL.yn1().setValue(Boolean.FALSE);
                        if (z2 || "applet".equals(string2)) {
                            ((IMiddlewareOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)).showMiniAppExplainCard();
                        }
                    }
                } else {
                    if ((z2 || "applet".equals(string2)) && roomContextLIZLLL.yn1().getValue().booleanValue()) {
                        ((IMiddlewareOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)).showMiniAppExplainCard();
                    }
                    roomContextLIZLLL.yn1().setValue(Boolean.FALSE);
                }
                c1116204Ib.LJIIZILJ.lambda$put$1("data_common_casting_show", Boolean.FALSE);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com21.r.cas1.cas9", "oseiucas", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIILLIIL(C1116204Ib c1116204Ib, String str, String str2) {
        String str3;
        HashMap map = new HashMap();
        Room room = c1116204Ib.LJIJ;
        if (room != null) {
            map.put("anchor_id", room.getOwnerUserIdString());
        }
        map.put("room_id", String.valueOf(c1116204Ib.LIZJ));
        int i = C04JP.LIZ[C04IU.LIZJ(c1116204Ib).LIZLLL.LJIILLIIL.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str3 = "video_live";
            } else {
                str3 = "third_party";
            }
        } else {
            str3 = "voice_live";
        }
        map.put("live_type", str3);
        map.put("cast_scene", str);
        map.put("cast_biz_value", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenprojection_audience_side_show", map, Room.class, C274780Aj3.class);
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Activity activity;
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJIIL(context.LJIJ, context.LJIIZILJ);
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK && ((C1128904My) c1128804Mx).LIZ.intValue() == 1 && (activity = context.LJIIIZ) != null && !activity.isFinishing() && !activity.isDestroyed() && !((C04YA) context.LJII).isDestroyed() && !context.LJII.isDetached()) {
            RoomContext roomContextLIZLLL = C04IU.LIZLLL(context);
            if (C04OS.LIZ.getValue().LIZIZ() == 2) {
                roomContextLIZLLL.Qn1().setValue(Boolean.FALSE);
            }
            roomContextLIZLLL.Nn1().setValue(Boolean.FALSE);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
