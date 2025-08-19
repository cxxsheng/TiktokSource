package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C1134604Pd;
import X.C1451170nl2;
import X.C1606010rmm;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C183P;
import X.C2359291HGy;
import X.C2474609g5;
import X.C2487409i9;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1420710mxu;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ViewUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.VerifyCodeWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.verify.VerificationCodeApi;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VerifyCodeWidget extends LiveRecyclableWidget implements OnMessageListener {
    public boolean b;
    public boolean c;
    public Disposable d;
    public boolean e;
    public final CompositeDisposable a = new CompositeDisposable();
    public final String f = "VerifyCodeWidget.Channel";
    public String g = "";

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a209";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.a.clear();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Kg() {
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null) {
            HashMap map = new HashMap();
            map.put("_param_live_platform", "live");
            map.put("anchor_id", room.getOwnerUserIdString());
            map.put("live_type", Ig(room));
            map.put("notice_type", this.g);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_verification_code_notice", map, new Object[0]);
        }
    }

    public final String Ig(Room room) {
        int i = C1134604Pd.LIZ[room.getStreamType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "undefined";
                    }
                    return "game";
                }
                return "third_party";
            }
            return "voice_live";
        }
        return "video_live";
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null) {
            if (iMessage.getIntType() == MessageType.VERIFY_CODE_MESSAGE.getIntType()) {
                if (iMessage instanceof C2474609g5) {
                    this.b = false;
                    uh((C2474609g5) iMessage);
                    return;
                } else if (iMessage == null) {
                    return;
                }
            }
            if (iMessage.getIntType() != MessageType.VERIFY_DECISION_CODE_MESSAGE.getIntType() || !(iMessage instanceof C2487409i9)) {
                return;
            }
            this.e = false;
            vh((C2487409i9) iMessage);
        }
    }

    public final void Jg(int i) {
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null) {
            HashMap map = new HashMap();
            map.put("_param_live_platform", "live");
            map.put("anchor_id", room.getOwnerUserIdString());
            switch (i) {
                case 0:
                    map.put("type", "pass");
                    break;
                case 1:
                case 2:
                    map.put("type", "notpass");
                    break;
                case 3:
                case 4:
                case 5:
                    map.put("type", "shutdown");
                    break;
                case 6:
                    map.put("type", "timeout");
                    break;
                default:
                    map.put("type", "shutdown");
                    break;
            }
            map.put("live_type", Ig(room));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_verification_code_close", map, new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<C1451170nl2> interfaceC1162204ZtSo1;
        Observable<C1451170nl2> observableOnValueChanged;
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        this.b = false;
        Disposable disposableSubscribe = null;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.VERIFY_CODE_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.VERIFY_DECISION_CODE_MESSAGE.getIntType(), this);
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        RoomContext roomContext = (RoomContext) c1627510sLSLJFF;
        if (roomContext != null && (interfaceC1162204ZtSo1 = roomContext.so1()) != null && (observableOnValueChanged = interfaceC1162204ZtSo1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1081), 475));
        }
        this.d = disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b A[PHI: r1 r4
      0x001b: PHI (r1v2 long) = (r1v9 long), (r1v10 long) binds: [B:7:0x0019, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]
      0x001b: PHI (r4v0 java.lang.String) = (r4v3 java.lang.String), (r4v4 java.lang.String) binds: [B:7:0x0019, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh(final X.C2474609g5 r8) {
        /*
            r7 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r7.dataCenter
            java.lang.String r0 = "data_room"
            r6 = 0
            java.lang.Object r5 = r1.get(r0, r6)
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r5
            if (r5 == 0) goto L6a
            long r1 = r5.getId()
            java.lang.String r4 = r5.getOwnerUserIdString()
            if (r4 != 0) goto L1b
        L17:
            java.lang.String r4 = "0"
            if (r5 == 0) goto L25
        L1b:
            com.bytedance.android.live.base.model.user.User r0 = r5.getOwner()
            if (r0 == 0) goto L25
            java.lang.String r6 = r0.getSecUid()
        L25:
            com.bytedance.android.live.network.LiveClient r3 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.verify.VerificationCodeApi> r0 = com.bytedance.android.livesdk.verify.VerificationCodeApi.class
            java.lang.Object r0 = r3.getService(r0)
            com.bytedance.android.livesdk.verify.VerificationCodeApi r0 = (com.bytedance.android.livesdk.verify.VerificationCodeApi) r0
            io.reactivex.Observable r1 = r0.requestVerificationCode(r4, r6, r1)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            com.bytedance.android.livesdk.chatroom.viewmodule.VerifyCodeWidget$requestVerificationCode$d$1 r1 = new com.bytedance.android.livesdk.chatroom.viewmodule.VerifyCodeWidget$requestVerificationCode$d$1
            r1.<init>()
            Y.AConsumerS117S0100000_30 r3 = new Y.AConsumerS117S0100000_30
            r0 = 475(0x1db, float:6.66E-43)
            r3.<init>(r1, r0)
            r0 = 107(0x6b, float:1.5E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r2
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 475(0x1db, float:6.66E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r7.a
            r0.add(r1)
            return
        L6a:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.VerifyCodeWidget.uh(X.09g5):void");
    }

    public final void vh(final C2487409i9 c2487409i9) {
        long j;
        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZySl1;
        RoomStatsMessage value;
        String string;
        if (c2487409i9 == null) {
            return;
        }
        final Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0OoB
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        IHostVerify iHostVerifyLJIIIIZZ = C1606010rmm.LIZIZ.LJIIIIZZ();
        Activity requestActivity = ViewUtils.getRequestActivity(this.context);
        String str = c2487409i9.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        iHostVerifyLJIIIIZZ.showCaptchaV2(requestActivity, str, new InterfaceC1420710mxu() { // from class: X.0nlm
            @Override // X.InterfaceC1420710mxu
            public final void onSuccess() {
                VerifyCodeWidget verifyCodeWidget = this.LIZ;
                String checkReason = c2487409i9.b;
                Intrinsics.checkNotNullExpressionValue(checkReason, "checkReason");
                verifyCodeWidget.Lg(checkReason, true);
            }

            @Override // X.InterfaceC1420710mxu
            public final void onFailure(int i) {
                VerifyCodeWidget verifyCodeWidget = this.LIZ;
                String checkReason = c2487409i9.b;
                Intrinsics.checkNotNullExpressionValue(checkReason, "checkReason");
                verifyCodeWidget.Lg(checkReason, false);
                if (!value2.booleanValue()) {
                    VerifyCodeWidget verifyCodeWidget2 = this.LIZ;
                    if (!verifyCodeWidget2.e) {
                        verifyCodeWidget2.e = true;
                        verifyCodeWidget2.vh(c2487409i9);
                    }
                }
            }
        });
        if (value2.booleanValue()) {
            j = c2487409i9.c;
            if (j <= 0) {
                j = 60;
            }
        } else {
            j = 30;
        }
        this.a.add(Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(281), 475), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(109), 475)));
        if (!this.e) {
            String checkReason = c2487409i9.b;
            Intrinsics.checkNotNullExpressionValue(checkReason, "checkReason");
            C1627510sLS c1627510sLS = null;
            Room room = (Room) this.dataCenter.get("data_room", (String) null);
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
            if (c1627510sLSLJFF instanceof RoomContext) {
                c1627510sLS = c1627510sLSLJFF;
            }
            MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS;
            if (room != null) {
                HashMap map = new HashMap();
                map.put("anchor_id", room.getOwnerUserIdString());
                map.put("room_id", room.getIdStr());
                if (middlewareRoomContext != null && (interfaceC1162704ZySl1 = middlewareRoomContext.sl1()) != null && (value = interfaceC1162704ZySl1.getValue()) != null && (string = Long.valueOf(value.getTotal()).toString()) != null) {
                    str2 = string;
                }
                map.put("watch_ucnt", str2);
                map.put("check_reason", checkReason);
                C2359291HGy.LIZLLL().sendLog("livesdk_man_machine_check_show", map, new Object[0]);
            }
        }
    }

    public final void Lg(String str, boolean z) {
        String string;
        String str2;
        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZySl1;
        RoomStatsMessage value;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        C1627510sLS c1627510sLS = null;
        Room room = (Room) dataCenter.get("data_room", (String) null);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (c1627510sLSLJFF instanceof RoomContext) {
            c1627510sLS = c1627510sLSLJFF;
        }
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS;
        if (room != null) {
            HashMap map = new HashMap();
            map.put("anchor_id", room.getOwnerUserIdString());
            map.put("room_id", room.getIdStr());
            if (middlewareRoomContext == null || (interfaceC1162704ZySl1 = middlewareRoomContext.sl1()) == null || (value = interfaceC1162704ZySl1.getValue()) == null || (string = Long.valueOf(value.getTotal()).toString()) == null) {
                string = "";
            }
            map.put("watch_ucnt", string);
            map.put("check_reason", str);
            if (z) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            map.put("check_result", str2);
            C2359291HGy.LIZLLL().sendLog("livesdk_man_machine_check_result", map, new Object[0]);
        }
    }

    public final void th(C2474609g5 c2474609g5, int i) {
        if (this.b) {
            return;
        }
        this.a.add(((VerificationCodeApi) LiveClient.get().getService(VerificationCodeApi.class)).reportVerificationResult(c2474609g5.a, c2474609g5.getMessageId(), i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(280), 475), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(106), 475)));
    }
}
