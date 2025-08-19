package com.bytedance.android.livesdk.interactivity.asr.widget;

import X.C04YG;
import X.C07Y3;
import X.C1351740lAf;
import X.C1447190nec;
import X.C1576700r1V;
import X.C1578780r4r;
import X.C1580720r7z;
import X.C1588460rKT;
import X.C1592010rQC;
import X.C1636900sab;
import X.C1637570sbg;
import X.C18582079l;
import X.C1906007Rv;
import X.C1950207dh;
import X.C280530AsK;
import X.C300180Biv;
import X.C941030aUE;
import X.C945080aal;
import X.C961760b1f;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1578800r4t;
import X.InterfaceC1578810r4u;
import X.InterfaceC1580710r7y;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC2279481E3z;
import X.InterfaceC918970Zue;
import Y.AConsumerS110S0100000_23;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.asr.api.AnchorAsrRetrofitApi;
import com.bytedance.android.livesdk.interactivity.api.asr.model.SendAnchorAudioResponse;
import com.bytedance.android.livesdk.interactivity.api.asr.utils.AnchorAsrUtils;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.bytedance.android.livesdk.message.model.AudioChatMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class AnchorAsrHintWidget extends LiveRecyclableWidget implements InterfaceC2279481E3z {
    public LottieAnimationView a;
    public HorizontalScrollView b;
    public TextView c;
    public String d;
    public int g;
    public Disposable i;
    public String e = "";
    public boolean f = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 224));
    public final Map<String, C961760b1f> j = new HashMap();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37a3;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1702406ep<InterfaceC1578800r4t> interfaceC1702406epRY0;
        InterfaceC1578800r4t value;
        InterfaceC1578810r4u interfaceC1578810r4uXb1;
        Kg("onUnload");
        reset();
        ((HashMap) this.j).clear();
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = null;
        InterfaceC1580710r7y interfaceC1580710r7yLIZIZ = C1580720r7z.LIZIZ();
        if (interfaceC1580710r7yLIZIZ != null && (interfaceC1702406epRY0 = interfaceC1580710r7yLIZIZ.RY0()) != null && (value = interfaceC1702406epRY0.getValue()) != null && (interfaceC1578810r4uXb1 = value.xb1()) != null) {
            interfaceC1578810r4uXb1.LIZ(this);
        }
    }

    public final void reset() {
        this.g = 0;
        this.e = "";
        this.d = null;
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
            lottieAnimationView.cancelAnimation();
        }
        ManyAnimator.Controller controller = (ManyAnimator.Controller) this.h.getValue();
        if (controller.LIZIZ()) {
            controller.LIZ();
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
    }

    public final void Kg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HintWidget: ");
        sb.append(str);
        C1950207dh.LIZJ(StringBuilderCache.release(sb));
    }

    public final void Lg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HintWidget: ");
        sb.append(str);
        C1950207dh.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (LottieAnimationView) findViewById(R.id.awy);
        this.b = (HorizontalScrollView) findViewById(R.id.fn);
        this.c = (TextView) findViewById(R.id.a5e);
    }

    public final void onResendCommentEvent(C300180Biv c300180Biv) {
        String str;
        Text text;
        C961760b1f c961760b1f = (C961760b1f) ((HashMap) this.j).get(c300180Biv.LIZ);
        String str2 = c300180Biv.LIZ;
        long j = c300180Biv.LIZIZ;
        String str3 = null;
        if (c961760b1f != null) {
            str = c961760b1f.LIZ;
            text = c961760b1f.LIZIZ;
            str3 = c961760b1f.LIZJ;
        } else {
            str = null;
            text = null;
        }
        uh(str2, j, str, text, str3, true);
    }

    @Override // X.InterfaceC2279481E3z
    public final void Ag(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.g == 1 && Intrinsics.areEqual(this.e, id)) {
            reset();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAsrInterrupted id=");
            sb.append(id);
            Kg(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("interrupt failed. state=");
        sb2.append(this.g);
        sb2.append(" curId=");
        sb2.append(this.e);
        sb2.append(" id=");
        sb2.append(id);
        Lg(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Kg("onLoad");
        this.g = 0;
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
        this.i = AnchorAsrUtils.LIZ(new ALambdaS916S0100000_32(this, 505));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C300180Biv.class).as(autoDispose())).LIZ(new AConsumerS110S0100000_23((Function1) new ALambdaS916S0100000_32(this, 506), 5));
    }

    public final void vh(String str) {
        int length;
        Integer numValueOf;
        int length2 = str.length();
        String str2 = this.d;
        if (str2 != null) {
            length = str2.length();
        } else {
            length = 0;
        }
        if (length2 < length) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curResult is longer than result. curLength=");
            String str3 = this.d;
            if (str3 != null) {
                numValueOf = Integer.valueOf(str3.length());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            Lg(StringBuilderCache.release(sb));
            return;
        }
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIL(contentView);
        this.d = str;
        TextView textView = this.c;
        if (textView != null) {
            if (str.length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("...");
                str = StringBuilderCache.release(sb2);
            }
            textView.setText(str);
        }
        HorizontalScrollView horizontalScrollView = this.b;
        if (horizontalScrollView != null) {
            TimonTransmit.android_view_View_post(horizontalScrollView, new Runnable() { // from class: X.0r4q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HorizontalScrollView horizontalScrollView2 = this.a.b;
                    if (horizontalScrollView2 != null) {
                        horizontalScrollView2.fullScroll(66);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    @Override // X.InterfaceC2279481E3z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Nd(X.C1636900sab r15) {
        /*
            r14 = this;
            java.lang.String r0 = "info"
            r12 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r10 = r14
            int r1 = r10.g
            r0 = 1
            if (r1 != r0) goto Lbe
            java.lang.String r1 = r10.e
            java.lang.String r0 = r12.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbe
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onAsrComplete id="
            r1.append(r0)
            java.lang.String r0 = r12.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.Kg(r0)
            java.lang.String r11 = r12.LJIIIIZZ
            if (r11 != 0) goto L33
            r10.reset()
            return
        L33:
            java.lang.String r0 = r12.LJ
            int r1 = r0.length()
            java.lang.String r0 = r12.LIZ
            int r0 = r0.length()
            if (r1 > r0) goto L45
            r10.reset()
            return
        L45:
            r0 = 2
            r10.g = r0
            long r8 = java.lang.System.currentTimeMillis()
            X.1E3n r0 = X.C07Y3.LIZIZ()
            int r3 = r0.LJIILJJIL()
            r7 = 0
            if (r3 <= 0) goto Lad
            X.0r5p r2 = com.bytedance.android.livesdk.interactivity.api.asr.utils.AnchorAsrUtils.LIZIZ()
            if (r2 == 0) goto L6d
            long r0 = r12.LJFF
            java.util.List r1 = r2.LIZLLL(r3, r0)
        L63:
            if (r1 == 0) goto L6d
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()
            java.lang.String r7 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r1)
        L6d:
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.asr.api.AnchorAsrRetrofitApi> r0 = com.bytedance.android.livesdk.interactivity.api.asr.api.AnchorAsrRetrofitApi.class
            java.lang.Object r2 = r1.getService(r0)
            com.bytedance.android.livesdk.interactivity.api.asr.api.AnchorAsrRetrofitApi r2 = (com.bytedance.android.livesdk.interactivity.api.asr.api.AnchorAsrRetrofitApi) r2
            java.lang.String r1 = r12.LJ
            java.lang.String r0 = r12.LIZ
            io.reactivex.Observable r1 = r2.match(r1, r0, r7)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS12S1200100_32 r7 = new kotlin.jvm.internal.ALambdaS12S1200100_32
            r13 = 0
            r7.<init>(r8, r10, r11, r12, r13)
            Y.AConsumerS110S0100000_23 r2 = new Y.AConsumerS110S0100000_23
            r0 = 5
            r2.<init>(r7, r0)
            kotlin.jvm.internal.ALambdaS12S1200100_32 r7 = new kotlin.jvm.internal.ALambdaS12S1200100_32
            r13 = 1
            r7.<init>(r8, r10, r11, r12, r13)
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 5
            r1.<init>(r7, r0)
            r3.subscribe(r2, r1)
            return
        Lad:
            X.0r5p r6 = com.bytedance.android.livesdk.interactivity.api.asr.utils.AnchorAsrUtils.LIZIZ()
            if (r6 == 0) goto L6d
            long r0 = r12.LJFF
            r4 = 5000(0x1388, double:2.4703E-320)
            long r2 = r0 - r4
            java.util.List r1 = r6.LIZJ(r2, r0)
            goto L63
        Lbe:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "complete asr failed. state="
            r1.append(r0)
            int r0 = r10.g
            r1.append(r0)
            java.lang.String r0 = " curId="
            r1.append(r0)
            java.lang.String r0 = r10.e
            r1.append(r0)
            java.lang.String r0 = " id="
            r1.append(r0)
            java.lang.String r0 = r12.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.Lg(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget.Nd(X.0sab):void");
    }

    public static void Jg(IAudioChatMessage iAudioChatMessage, DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        EpisodeInteractivityTracer.LIZ("insert real time message manager");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.insertMessage(iAudioChatMessage, true);
        }
    }

    @Override // X.InterfaceC2279481E3z
    public final void c4(String id, String keyword) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAsrStart id=");
        sb.append(id);
        Kg(StringBuilderCache.release(sb));
        reset();
        this.g = 1;
        this.e = id;
        vh(keyword);
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null) {
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.setMinAndMaxFrame(0, 50);
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public static void Ig(IAudioChatMessage iAudioChatMessage, DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLa;
        IMessageManager value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null) {
            if (roomDataContext.x0()) {
                Jg(iAudioChatMessage, dataCenter);
                EpisodeInteractivityTracer.LIZ("insert seek time message manager");
                IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService2 != null && (roomDataContext2 = iRoomContextService2.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epLa = roomDataContext2.La()) != null && (value = interfaceC1702406epLa.getValue()) != null) {
                    value.insertMessage(iAudioChatMessage, true);
                    return;
                }
                return;
            }
            Jg(iAudioChatMessage, dataCenter);
        }
    }

    @Override // X.InterfaceC2279481E3z
    public final void id(String id, String result) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.g == 1 && Intrinsics.areEqual(this.e, id)) {
            vh(result);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show asr result failed. state=");
        sb.append(this.g);
        sb.append(" curId=");
        sb.append(this.e);
        sb.append(" id=");
        sb.append(id);
        Lg(StringBuilderCache.release(sb));
    }

    public final void th(String str, C1636900sab c1636900sab) {
        C1447190nec.LJIIL++;
        try {
            File file = new File(str);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.w.anc49", "omatfai", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete ");
            sb.append(str);
            sb.append(" failed");
            C1950207dh.LIZIZ(StringBuilderCache.release(sb), e);
            SafetyGuard.ensureNotReachHere("AnchorAsr delete anchor audio failed", null, e);
        }
        if (this.g == 2 && Intrinsics.areEqual(this.e, c1636900sab.LIZLLL)) {
            reset();
        }
        C1906007Rv.LIZIZ(c1636900sab.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [com.bytedance.android.live.base.model.user.IBaseUser] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0rhu, com.bytedance.android.livesdk.message.model.AudioChatMessage, com.bytedance.android.livesdk.message.model.BaseLiveMessage, java.lang.Object] */
    public final void uh(final String str, final long j, final String str2, Text text, String str3, final boolean z) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser iUserFrom;
        AudioChatUpdateMessage audioChatUpdateMessage;
        ?? r0;
        if (str2 == null) {
            C1950207dh.LIZ("send audio comment failed. content is null");
            return;
        }
        if (text == null) {
            C1950207dh.LIZ("send audio comment failed. text is null");
            return;
        }
        if (str3 == null) {
            C1950207dh.LIZ("send audio comment failed. rtfContent is null");
            return;
        }
        if (!new File(str).exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file ");
            sb.append(str);
            sb.append(" not exists");
            C1950207dh.LIZ(StringBuilderCache.release(sb));
            return;
        }
        IUser currentUser = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (r0 = (IBaseUser) dataCenter.get("data_user_in_room")) != 0) {
                currentUser = r0;
            } else {
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                    currentUser = interfaceC1485280oe3User.getCurrentUser();
                }
            }
            if (z) {
                AudioChatUpdateMessage audioChatUpdateMessageLIZ = C1576700r1V.LIZ(str);
                audioChatUpdateMessageLIZ.updateField = 1;
                audioChatUpdateMessage = audioChatUpdateMessageLIZ;
            } else {
                ?? audioChatMessage = new AudioChatMessage();
                CommonMessageData commonMessageData = new CommonMessageData();
                commonMessageData.roomId = roomId;
                commonMessageData.showMsg = true;
                MessageType messageType = MessageType.AUDIO_CHAT;
                commonMessageData.method = messageType.getWsMethod();
                audioChatMessage.setBaseMessage(commonMessageData);
                audioChatMessage.setAudioPath(str);
                audioChatMessage.setAudioDuration(j);
                if (new SettingKey<Boolean>() { // from class: X.080h
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    iUserFrom = currentUser;
                } else {
                    iUserFrom = User.from(currentUser);
                }
                audioChatMessage.setUserInfo(iUserFrom);
                audioChatMessage.setMessageMethod(messageType.getWsMethod());
                audioChatMessage.setReadStatus(1);
                audioChatMessage.isAnchorAsrResult = true;
                audioChatMessage.isLocalInsertMsg = true;
                Intrinsics.checkNotNull(audioChatMessage);
                audioChatUpdateMessage = audioChatMessage;
            }
            audioChatUpdateMessage.setSendStatus(2);
            C1588460rKT.LIZLLL(audioChatUpdateMessage, PSMessageAction.SYSTEM);
            if (currentUser != null && C280530AsK.LIZIZ(currentUser.getIdString())) {
                audioChatUpdateMessage.setMessageIdentity((MessageIdentity) ((HashMap) C1351740lAf.LIZ).get(currentUser.getIdString()));
            }
            Ig(audioChatUpdateMessage, this.dataCenter);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C1578780r4r c1578780r4r = new C1578780r4r(roomId, j, str2, str3, str);
            AnchorAsrRetrofitApi anchorAsrRetrofitApi = (AnchorAsrRetrofitApi) LiveClient.get().getService(AnchorAsrRetrofitApi.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("room_id", String.valueOf(c1578780r4r.LIZ));
            map.put("audio_duration", String.valueOf(c1578780r4r.LIZIZ));
            String str4 = c1578780r4r.LIZJ;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            map.put(MiPushMessage.KEY_CONTENT, str4);
            String str6 = c1578780r4r.LIZLLL;
            if (str6 != null) {
                str5 = str6;
            }
            map.put("rtf_content", str5);
            Observable<C941030aUE<SendAnchorAudioResponse>> observableSendAudioChat = anchorAsrRetrofitApi.sendAudioChat(map, new TypedFile("application/octet-stream", new File(c1578780r4r.LJ)));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableSendAudioChat.compose(new C945080aal());
            Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
            observableCompose.subscribe(new AConsumerS110S0100000_23((Function1) new Function1<C941030aUE<SendAnchorAudioResponse>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget$sendAudioComment$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<SendAnchorAudioResponse> c941030aUE) throws JSONException {
                    C941030aUE<SendAnchorAudioResponse> c941030aUE2 = c941030aUE;
                    AnchorAsrHintWidget anchorAsrHintWidget = this.this$0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("send anchor audio comment success. cost=");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    anchorAsrHintWidget.Kg(StringBuilderCache.release(sb2));
                    SendAnchorAudioResponse sendAnchorAudioResponse = c941030aUE2.data;
                    User user = sendAnchorAudioResponse.c;
                    AudioChatUpdateMessage audioChatUpdateMessageLIZ2 = C1576700r1V.LIZ(str);
                    boolean z2 = z;
                    String str7 = str2;
                    long j2 = j;
                    long j3 = jCurrentTimeMillis;
                    audioChatUpdateMessageLIZ2.isResend = z2;
                    audioChatUpdateMessageLIZ2.sendStatus = 0;
                    audioChatUpdateMessageLIZ2.msgId = String.valueOf(sendAnchorAudioResponse.a);
                    audioChatUpdateMessageLIZ2.content = str7;
                    audioChatUpdateMessageLIZ2.setRtfContent(sendAnchorAudioResponse.b);
                    audioChatUpdateMessageLIZ2.updateField = 13;
                    MessageIdentity messageIdentity = new MessageIdentity();
                    messageIdentity.setShowIdentity(sendAnchorAudioResponse.e);
                    messageIdentity.setIdentityLabel(sendAnchorAudioResponse.f);
                    audioChatUpdateMessageLIZ2.setMessageIdentity(messageIdentity);
                    if (user != null && C280530AsK.LIZIZ(user.getIdStr())) {
                        ((HashMap) C1351740lAf.LIZ).put(user.getIdStr(), messageIdentity);
                    }
                    audioChatUpdateMessageLIZ2.userInfo = sendAnchorAudioResponse.c;
                    audioChatUpdateMessageLIZ2.updateField |= 16;
                    audioChatUpdateMessageLIZ2.audioDuration = j2;
                    audioChatUpdateMessageLIZ2.setHttpSendTime(j3);
                    C1588460rKT.LIZLLL(audioChatUpdateMessageLIZ2, PSMessageAction.SYSTEM);
                    AnchorAsrHintWidget.Ig(audioChatUpdateMessageLIZ2, this.this$0.dataCenter);
                    AnchorAsrHintWidget anchorAsrHintWidget2 = this.this$0;
                    if (anchorAsrHintWidget2.f) {
                        anchorAsrHintWidget2.f = false;
                        if (C07Y3.LIZ.LIZ().booleanValue()) {
                            RxBus.LIZJ().LIZ(new C18582079l());
                        }
                    }
                    ((HashMap) this.this$0.j).remove(str);
                    C1592010rQC.LJFF(InteractivityMonitor.Event.AnchorAsrSendComment, c941030aUE2.logId, jCurrentTimeMillis);
                    return Unit.INSTANCE;
                }
            }, 5), new AConsumerS110S0100000_23((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget$sendAudioComment$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                    Throwable th2 = th;
                    Intrinsics.checkNotNull(th2);
                    C1950207dh.LIZIZ("send audio comment failed", th2);
                    AudioChatUpdateMessage audioChatUpdateMessageLIZ2 = C1576700r1V.LIZ(str);
                    boolean z2 = z;
                    long j2 = j;
                    audioChatUpdateMessageLIZ2.isResend = z2;
                    audioChatUpdateMessageLIZ2.sendStatus = 1;
                    audioChatUpdateMessageLIZ2.updateField = 1;
                    audioChatUpdateMessageLIZ2.audioDuration = j2;
                    AnchorAsrHintWidget.Ig(audioChatUpdateMessageLIZ2, this.dataCenter);
                    C1592010rQC.LJ(InteractivityMonitor.Event.AnchorAsrSendComment, th2, jCurrentTimeMillis);
                    return Unit.INSTANCE;
                }
            }, 5));
        }
    }
}
