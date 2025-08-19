package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view;

import X.AbstractBinderC1450780nkP;
import X.C0BIL;
import X.C2359291HGy;
import X.C301420Bkv;
import X.InterfaceC301470Bl0;
import X.ServiceConnectionC301410Bku;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateRequest;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class StateRequest implements IMirrorState {
    public final InterfaceC301470Bl0 LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public AbstractBinderC1450780nkP LJ;
    public Intent LJFF;
    public C301420Bkv LJI;
    public long LJII;
    public final ServiceConnectionC301410Bku LJIIIIZZ;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final int getType() {
        return 1;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void hide() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(8);
        Object value2 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void show() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(0);
        Object value2 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        ImageModel imageModelGenBy = ImageModel.genBy(C0BIL.LIZ.getValue().LIZ);
        Object value3 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ImageUtil.LJ((ImageView) value3, imageModelGenBy, 0);
        Object value4 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((TextView) value4).setText(R.string.__res_0x7f11b398);
    }

    public final void LIZIZ(Intent intent) {
        boolean z;
        AbstractBinderC1450780nkP abstractBinderC1450780nkP = this.LJ;
        if (abstractBinderC1450780nkP == null) {
            this.LJFF = intent;
            return;
        }
        C301420Bkv c301420Bkv = this.LJI;
        boolean z2 = true;
        if (c301420Bkv != null) {
            z = c301420Bkv.LJIIJJI;
        } else {
            z = true;
        }
        abstractBinderC1450780nkP.setData(intent, z);
        BgBroadcastServiceImpl.setProjectionIntent(null);
        C301420Bkv c301420Bkv2 = this.LJI;
        if (c301420Bkv2 != null) {
            z2 = c301420Bkv2.LJIIJJI;
        }
        abstractBinderC1450780nkP.startStream(z2);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Bku] */
    public StateRequest(InterfaceC301470Bl0 mirrorHost, View containerView) {
        Intrinsics.checkNotNullParameter(mirrorHost, "mirrorHost");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = mirrorHost;
        this.LIZIZ = containerView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 45));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 46));
        this.LJIIIIZZ = new ServiceConnection() { // from class: X.0Bku
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(componentName, iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName name) {
                Intrinsics.checkNotNullParameter(name, "name");
                StateRequest stateRequest = this.a;
                stateRequest.LJ = null;
                stateRequest.LIZ.IF(null);
            }

            public final void LIZ(ComponentName name, IBinder service) throws JSONException {
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                String currentUserIdStr;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(service, "service");
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
                    C936910aNa.LJIIJ("ttlive_anchor_mirror_track", 101, SystemClock.uptimeMillis() - C301430Bkw.LJFF, jSONObject);
                }
                StateRequest stateRequest = this.a;
                AbstractBinderC1450780nkP abstractBinderC1450780nkP = (AbstractBinderC1450780nkP) service;
                stateRequest.LJ = abstractBinderC1450780nkP;
                stateRequest.LIZ.IF(abstractBinderC1450780nkP);
                StateRequest stateRequest2 = this.a;
                Intent intent = stateRequest2.LJFF;
                if (intent != null) {
                    stateRequest2.LIZIZ(intent);
                    stateRequest2.LJFF = null;
                }
            }
        };
    }

    public static void LIZJ(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "wireless");
        linkedHashMap.put("action_name", "wireless_record_permission_dialog_click");
        linkedHashMap.put("result", str);
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        linkedHashMap.put("version", "old");
        linkedHashMap.put("duration", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
