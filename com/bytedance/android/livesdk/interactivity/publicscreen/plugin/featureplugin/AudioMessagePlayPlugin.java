package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin;

import X.AbstractC1587520rIx;
import X.AbstractC15876063j;
import X.C0UVR;
import X.C1529005rx;
import X.C1576690r1U;
import X.C1576700r1V;
import X.C1588620rKj;
import X.C1588650rKm;
import X.C1588670rKo;
import X.C1588680rKp;
import X.C1588690rKq;
import X.C274780Aj3;
import X.C442650HHg;
import X.C944170aZI;
import X.InterfaceC1588520rKZ;
import X.InterfaceC1588610rKi;
import X.InterfaceC1588630rKk;
import X.InterfaceC1590880rON;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.plugin.FeaturePluginType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin.AudioMessagePlayPlugin;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.bytedance.android.livesdk.interactivity.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes27.dex */
public final class AudioMessagePlayPlugin implements C0UVR, InterfaceC1590880rON, Observer<KVData> {
    public final PublicScreenContext a;
    public final DataCenter b;
    public final FeaturePluginType c;
    public final C1588620rKj d;
    public final boolean e;
    public final CompositeDisposable f;
    public boolean g;
    public InterfaceC1588630rKk h;

    @Override // X.C0UVR
    public final void onLoad() {
    }

    @Override // X.C0UVR
    public final void onUnload() {
    }

    @Override // X.C0UVR
    public final FeaturePluginType getType() {
        return this.c;
    }

    public final void LJI() {
        C944170aZI.LIZJ("AudioMessagePresenter stopPlayAudio");
        ALogger.i("AudioMessagePlayPlugin", "stopPlayAudio");
        InterfaceC1588630rKk interfaceC1588630rKk = this.h;
        if (interfaceC1588630rKk != null) {
            interfaceC1588630rKk.RQ0();
        }
    }

    @Override // X.C0UVR
    public final void onDestroy() {
        this.a.tb0(this.d);
        this.f.clear();
        this.b.removeObserver(this);
        InterfaceC1588630rKk interfaceC1588630rKk = this.h;
        if (interfaceC1588630rKk != null) {
            interfaceC1588630rKk.ge1(this);
        }
    }

    @Override // X.C0UVR
    public final void onInit() {
        this.b.observeForever("cmd_widget_loaded", this);
        this.a.zh0(this.d);
        LJ(C1588690rKq.class, new AConsumerS119S0100000_32(this, 373));
        LJ(C1529005rx.class, new AConsumerS119S0100000_32(this, 374));
        LJ(ClearScreenEvent.class, new AConsumerS119S0100000_32(this, 375));
    }

    public final void onEvent(ClearScreenEvent clearScreenEvent) {
        this.g = clearScreenEvent.cleared;
    }

    public final void onEvent(C1529005rx e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LJI();
    }

    @Override // X.InterfaceC1590880rON
    public final void LIZ(C1588680rKp audioInfo) {
        String str;
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        if ((audioInfo instanceof C1588670rKo) && (str = audioInfo.LIZ) != null && str.length() != 0) {
            C944170aZI.LIZJ("AudioMessagePresenter Notify Audio Chat Play End");
            AudioChatUpdateMessage audioChatUpdateMessageLIZ = C1576700r1V.LIZ(audioInfo.LIZ);
            audioChatUpdateMessageLIZ.updateField = 2;
            audioChatUpdateMessageLIZ.readStatus = 1;
            LJII(audioChatUpdateMessageLIZ);
        }
    }

    @Override // X.InterfaceC1590880rON
    public final void LIZIZ(C1588680rKp audioInfo) {
        String str;
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        if ((audioInfo instanceof C1588670rKo) && (str = audioInfo.LIZ) != null && str.length() != 0) {
            C944170aZI.LIZJ("AudioMessagePresenter Notify Audio Chat Play Start");
            AudioChatUpdateMessage audioChatUpdateMessageLIZ = C1576700r1V.LIZ(audioInfo.LIZ);
            audioChatUpdateMessageLIZ.updateField = 2;
            audioChatUpdateMessageLIZ.readStatus = 2;
            LJII(audioChatUpdateMessageLIZ);
        }
    }

    public final void LJII(AudioChatUpdateMessage audioChatUpdateMessage) {
        AbstractC1587520rIx<?> abstractC1587520rIxLJIIIIZZ;
        InterfaceC1588610rKi value = this.a.Pz0().getValue();
        if (value != null && (abstractC1587520rIxLJIIIIZZ = value.LJIIIIZZ(new ALambdaS916S0100000_32(audioChatUpdateMessage, 840))) != null) {
            C1576690r1U.LIZIZ(audioChatUpdateMessage, abstractC1587520rIxLJIIIIZZ);
            return;
        }
        InterfaceC1588610rKi value2 = this.a.Pz0().getValue();
        if (value2 != null) {
            value2.LJII(new ALambdaS916S0100000_32(audioChatUpdateMessage, 838), new ALambdaS916S0100000_32(audioChatUpdateMessage, 839));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1588630rKk interfaceC1588630rKk;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epQb;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded")) {
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                Object obj2 = null;
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epQb = roomDataContext.Qb()) != null) {
                    obj2 = (ViewModel) interfaceC1702406epQb.getValue();
                }
                if (!(obj2 instanceof InterfaceC1588630rKk) || (interfaceC1588630rKk = (InterfaceC1588630rKk) obj2) == null) {
                    interfaceC1588630rKk = new AbstractC15876063j() { // from class: X.0rKm
                        @Override // X.InterfaceC1588630rKk
                        public final void EJ0(Context context, C1588670rKo audioInfo) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final void IE(Context context, C1588670rKo audioInfo) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final void RQ0() {
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final void ge1(InterfaceC1590880rON listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final C1588680rKp getPlaying() {
                            return null;
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final boolean isPlaying() {
                            return false;
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final void wg0(InterfaceC2350821GtR liveStream) {
                            Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                        }

                        @Override // X.InterfaceC1588630rKk
                        public final void z41(InterfaceC1590880rON listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }
                    };
                }
                interfaceC1588630rKk.z41(this);
                if (interfaceC1588630rKk instanceof C1588650rKm) {
                    PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
                    PublicScreenTraceMonitor.LIZLLL("get dummy manager");
                }
                this.h = interfaceC1588630rKk;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("widget loaded, audioManager is ");
                sb.append(this.h);
                ALogger.i("AudioMessagePlayPlugin", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC1590880rON
    public final void LIZJ(C1588680rKp audioInfo) {
        String str;
        InterfaceC1588610rKi value;
        int iLJJIJ;
        IAudioChatMessage iAudioChatMessage;
        AbstractC1587520rIx<?> abstractC1587520rIxLJIIL;
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        if ((audioInfo instanceof C1588670rKo) && (str = audioInfo.LIZ) != null && str.length() != 0) {
            AudioChatUpdateMessage audioChatUpdateMessageLIZ = C1576700r1V.LIZ(audioInfo.LIZ);
            audioChatUpdateMessageLIZ.updateField = 2;
            audioChatUpdateMessageLIZ.readStatus = 1;
            LJII(audioChatUpdateMessageLIZ);
            if (this.g) {
                return;
            }
            InterfaceC1588630rKk interfaceC1588630rKk = this.h;
            if ((interfaceC1588630rKk == null || !interfaceC1588630rKk.isPlaying()) && (value = this.a.Pz0().getValue()) != null && (iLJJIJ = value.LJJIJ(new ALambdaS916S0100000_32(audioInfo, 837), new IntRange(-1, -1))) != -1) {
                InterfaceC1588610rKi value2 = this.a.Pz0().getValue();
                Object obj = null;
                if (value2 != null && (abstractC1587520rIxLJIIL = value2.LJIIL(AFLambdaS390S0000000_32.get$arr$(292), new IntRange(iLJJIJ, -1))) != null) {
                    obj = abstractC1587520rIxLJIIL.LIZIZ;
                }
                if ((obj instanceof IAudioChatMessage) && (iAudioChatMessage = (IAudioChatMessage) obj) != null) {
                    C944170aZI.LIZJ("AudioMessagePresenter Auto Play Next Unread Message");
                    LIZLLL(C442650HHg.LIZ(), iAudioChatMessage.getAudioUrl());
                }
            }
        }
    }

    public final void onEvent(C1588690rKq c1588690rKq) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on event:AudioCommentPlayClickEvent,path:");
        sb.append(c1588690rKq.LIZIZ);
        sb.append(",url:");
        sb.append(c1588690rKq.LIZ);
        ALogger.i("AudioMessagePlayPlugin", StringBuilderCache.release(sb));
        InterfaceC1588630rKk interfaceC1588630rKk = this.h;
        C1588680rKp playing = null;
        if (interfaceC1588630rKk != null) {
            playing = interfaceC1588630rKk.getPlaying();
        }
        if (!(playing instanceof C1588670rKo) || playing == null || (str = playing.LIZ) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(c1588690rKq.LIZIZ)) {
            if (TextUtils.equals(c1588690rKq.LIZIZ, str)) {
                LJI();
                return;
            }
            if (TextUtils.isEmpty(c1588690rKq.LIZIZ)) {
                return;
            }
            Application applicationLIZ = C442650HHg.LIZ();
            String str2 = c1588690rKq.LIZIZ;
            if (applicationLIZ != null) {
                if (str2 == null) {
                    PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
                    PublicScreenTraceMonitor.LIZLLL("audio filepath empty");
                } else {
                    C944170aZI.LIZJ("AudioMessagePresenter playAudioUseFilePath");
                    InterfaceC1588630rKk interfaceC1588630rKk2 = this.h;
                    if (interfaceC1588630rKk2 != null) {
                        interfaceC1588630rKk2.EJ0(applicationLIZ, new C1588670rKo(str2));
                    }
                }
            }
            LJFF(c1588690rKq.LIZJ, c1588690rKq.LIZLLL);
            return;
        }
        if (!TextUtils.isEmpty(c1588690rKq.LIZ)) {
            if (TextUtils.equals(c1588690rKq.LIZ, str)) {
                LJI();
            } else {
                if (TextUtils.isEmpty(c1588690rKq.LIZ)) {
                    return;
                }
                LIZLLL(C442650HHg.LIZ(), c1588690rKq.LIZ);
                LJFF(c1588690rKq.LIZJ, c1588690rKq.LIZLLL);
            }
        }
    }

    public final void LIZLLL(Context context, String str) {
        if (context == null) {
            return;
        }
        if (str == null) {
            PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
            PublicScreenTraceMonitor.LIZLLL("audio url empty");
            return;
        }
        C944170aZI.LIZJ("AudioMessagePresenter playAudioUseUrl");
        InterfaceC1588630rKk interfaceC1588630rKk = this.h;
        if (interfaceC1588630rKk != null) {
            interfaceC1588630rKk.IE(context, new C1588670rKo(str));
        }
    }

    public final <T> void LJ(Class<T> cls, Consumer<T> consumer) {
        DisposableKt.bind(RxBus.LIZJ().LIZIZ(cls).subscribe(consumer), this.f);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rKj] */
    public AudioMessagePlayPlugin(DataCenter dataCenter, PublicScreenContext publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = publicScreenContext;
        this.b = dataCenter;
        this.c = FeaturePluginType.AudioMessagePlay;
        this.d = new InterfaceC1588520rKZ() { // from class: X.0rKj
            @Override // X.InterfaceC1588520rKZ
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJFF(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJI(IBaseLiveMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJIIL(AbstractC1587520rIx<?> message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJ(AbstractC1587520rIx<?> message, ShowArea showArea) {
                IRoom iRoom;
                String audioUrl;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(showArea, "showArea");
                if ((message instanceof AudioChatTextMessage) && showArea == ShowArea.Scroll) {
                    C944170aZI.LIZJ("Receive Audio Message");
                    AudioMessagePlayPlugin audioMessagePlayPlugin = this.a;
                    if (!audioMessagePlayPlugin.g) {
                        InterfaceC1588630rKk interfaceC1588630rKk = audioMessagePlayPlugin.h;
                        if (interfaceC1588630rKk != null && interfaceC1588630rKk.isPlaying()) {
                            ALogger.i("AudioMessagePlayPlugin", "newAudioMessageReceived, audioManager.isPlaying() == true");
                            return;
                        }
                        if (!audioMessagePlayPlugin.e || (iRoom = (IRoom) audioMessagePlayPlugin.b.get("data_room")) == null || iRoom.isThirdPartyFlex()) {
                            return;
                        }
                        DataCenter dataCenter2 = audioMessagePlayPlugin.b;
                        Boolean bool = Boolean.TRUE;
                        if (!((Boolean) dataCenter2.get("data_room_audio_comment_enable", (String) bool)).booleanValue() || !((Boolean) audioMessagePlayPlugin.b.get("data_room_audio_comment_auto_play", (String) bool)).booleanValue()) {
                            return;
                        }
                        C944170aZI.LIZJ("Need Auto Play When Receive Message");
                        InterfaceC1588630rKk interfaceC1588630rKk2 = audioMessagePlayPlugin.h;
                        if (interfaceC1588630rKk2 != null && interfaceC1588630rKk2.isPlaying()) {
                            return;
                        }
                        IAudioChatMessage iAudioChatMessage = (IAudioChatMessage) message.LIZIZ;
                        String audioUrl2 = null;
                        if (iAudioChatMessage != null) {
                            audioUrl = iAudioChatMessage.getAudioUrl();
                        } else {
                            audioUrl = null;
                        }
                        if (TextUtils.isEmpty(audioUrl)) {
                            return;
                        }
                        Application applicationLIZ = C442650HHg.LIZ();
                        IAudioChatMessage iAudioChatMessage2 = (IAudioChatMessage) message.LIZIZ;
                        if (iAudioChatMessage2 != null) {
                            audioUrl2 = iAudioChatMessage2.getAudioUrl();
                        }
                        audioMessagePlayPlugin.LIZLLL(applicationLIZ, audioUrl2);
                    }
                }
            }
        };
        Boolean bool = Boolean.FALSE;
        Object obj = dataCenter.get("data_is_anchor", (String) null);
        Boolean bool2 = (Boolean) (obj instanceof Boolean ? obj : null);
        this.e = (bool2 != null ? bool2 : bool).booleanValue();
        this.f = new CompositeDisposable();
    }

    public final void LJFF(long j, String str) {
        String str2;
        Boolean bool = (Boolean) this.b.get("data_is_anchor", (String) Boolean.FALSE);
        HashMap map = new HashMap();
        if (bool.booleanValue()) {
            str2 = "anchor";
        } else {
            str2 = "audience";
        }
        map.put("user_type", str2);
        map.put("duration", String.valueOf(j));
        if (str == null) {
            str = "";
        }
        map.put("prompt", str);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        middlewareLiveLoggerInst.sendLog("livesdk_vocal_message_play", map, c274780Aj3, IRoom.class);
    }
}
