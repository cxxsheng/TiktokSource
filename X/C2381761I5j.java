package X;

import Y.AConsumerS128S0100000_41;
import Y.AObjectS187S0100000_52;
import android.content.Context;
import com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent;
import com.bytedance.android.live.base.model.message.ILinkChannelMessage;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.api.IChannelLinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.base.im.RoomChannelIMManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioMixingType;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.MediaPlayerConfig;
import com.ss.bytertc.engine.data.MediaPlayerCustomSource;
import com.ss.bytertc.engine.utils.AudioFrame;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S2100100_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381761I5j implements OnMessageListener {
    public final C1E2J a;
    public final Context b;
    public final IChannelLinkService c;
    public final InterfaceC2381801I5n d;
    public final C1I5V e;
    public final CompositeDisposable f;
    public boolean g;
    public InterfaceC1580420r7V h;
    public boolean i;
    public boolean j;
    public C1I5I k;
    public ILivePlayerClient l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5022m;
    public final PluginProperty<Map<String, String>> n;
    public final PluginProperty<Map<String, Boolean>> o;
    public IRoomEventHub p;
    public final AObjectS187S0100000_52 q;
    public final AObjectS187S0100000_52 r;
    public final AObjectS187S0100000_52 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS187S0100000_52 f5023t;
    public final AObjectS187S0100000_52 u;
    public final AObjectS187S0100000_52 v;
    public final AObjectS187S0100000_52 w;

    public final String LJ() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public final boolean LIZIZ() {
        Map<String, Boolean> mapLIZ = this.o.LIZ();
        if (mapLIZ.containsKey(String.valueOf(this.a.getChannelId().getValue().longValue()))) {
            Boolean bool = mapLIZ.get(String.valueOf(this.a.getChannelId().getValue().longValue()));
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        }
        return true;
    }

    public final int LIZJ() {
        Map<String, String> mapLIZ = this.n.LIZ();
        if (mapLIZ.containsKey(String.valueOf(this.a.getChannelId().getValue().longValue()))) {
            String str = mapLIZ.get(String.valueOf(this.a.getChannelId().getValue().longValue()));
            if (str != null) {
                return Integer.parseInt(str);
            }
            return C0Q6W.LJJ();
        }
        return C0Q6W.LJJ();
    }

    public final void LIZLLL() {
        RoomChannelIMManager roomChannelIMManagerVl;
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEventHub eventHub;
        ILivePlayerClient iLivePlayerClient;
        InterfaceC1580430r7W value = this.a.al1().getValue();
        if (value != null) {
            roomChannelIMManagerVl = value.vl();
        } else {
            roomChannelIMManagerVl = null;
        }
        this.h = roomChannelIMManagerVl;
        if (roomChannelIMManagerVl != null) {
            roomChannelIMManagerVl.LIZIZ(this.a.getChannelId().getValue().longValue(), MessageType.CHANNEL_LINKER.getIntType(), this);
        }
        ILivePlatformPlayerProxy iLivePlatformPlayerProxyCurRoomPlayer = C662830PsU.a.curRoomPlayer();
        if (iLivePlatformPlayerProxyCurRoomPlayer != null) {
            iLivePlayerClientPlayer = iLivePlatformPlayerProxyCurRoomPlayer.player();
        } else {
            iLivePlayerClientPlayer = null;
        }
        this.l = iLivePlayerClientPlayer;
        if (iLivePlayerClientPlayer != null) {
            eventHub = iLivePlayerClientPlayer.getEventHub();
        } else {
            eventHub = null;
        }
        this.p = eventHub;
        int iLIZJ = LIZJ();
        if (!LIZIZ()) {
            iLIZJ = 0;
        }
        this.d.LIZJ(iLIZJ);
        IRoomEventHub iRoomEventHub = this.p;
        if (iRoomEventHub != null) {
            InterfaceC2381841I5r value2 = this.a.el1().getValue();
            if (value2 != null) {
                value2.LJIILLIIL("AudioManager", "--------- playerClient registerLivePlayerEvent");
            }
            iRoomEventHub.getPlayPrepared().observeForever(this.r);
            iRoomEventHub.getStartPullStream().observeForever(this.q);
            iRoomEventHub.getFirstFrame().observeForever(this.s);
            iRoomEventHub.getPlaying().observeForever(this.f5023t);
            iRoomEventHub.getStopped().observeForever(this.u);
            iRoomEventHub.getReset().observeForever(this.v);
            iRoomEventHub.getReleased().observeForever(this.w);
        }
        if (((Boolean) C0Q6Y.LJIIJ.getValue(null, C0Q6Y.LIZ[9])).booleanValue()) {
            this.f5022m = RxUtilKt.LJ(this.c.LJIILJJIL()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS936S0100000_52(this, 9), 3));
            if (this.c.LJIILJJIL().getValue() != null && (!r0.isEmpty()) && (iLivePlayerClient = this.l) != null) {
                LIZ(iLivePlayerClient);
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.l;
        if (iLivePlayerClient2 == null) {
            return;
        }
        LIZ(iLivePlayerClient2);
    }

    public final void LJIIJ(boolean z) {
        if (C0Q6W.LJJI()) {
            this.d.LJIIJ(z);
        }
        this.d.LJIIIZ(z);
    }

    public final void LJIIIIZZ(boolean z) {
        Map<String, Boolean> mapLIZ = this.o.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ);
        mutableMap.put(String.valueOf(this.a.getChannelId().getValue().longValue()), Boolean.valueOf(z));
        PluginProperty<Map<String, Boolean>> pluginProperty = this.o;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mutableMap);
    }

    public final void LJIIIZ(int i) {
        Map<String, String> mapLIZ = this.n.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ);
        mutableMap.put(String.valueOf(this.a.getChannelId().getValue().longValue()), String.valueOf(i));
        PluginProperty<Map<String, String>> pluginProperty = this.n;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mutableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1I5l] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ZYR, X.1I5I, java.lang.Object] */
    public final void LIZ(ILivePlayerClient iLivePlayerClient) {
        if (!this.g) {
            this.g = true;
            final C1E2J c1e2j = this.a;
            final InterfaceC2381801I5n interfaceC2381801I5n = this.d;
            final ?? r0 = new C1I5L() { // from class: X.1I5l
                @Override // X.C1I5L
                public final void LIZ() {
                    Integer numLIZ;
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.CHAT_CHANNEL_LIVE_MIX_VOLUME_VALUE;
                    Integer numLIZ2 = pluginProperty.LIZ();
                    if (numLIZ2 != null && numLIZ2.intValue() == -1) {
                        numLIZ = Integer.valueOf(((Number) C0Q6Y.LJIIIZ.getValue(null, C0Q6Y.LIZ[8])).intValue());
                    } else {
                        numLIZ = pluginProperty.LIZ();
                    }
                    InterfaceC2381801I5n interfaceC2381801I5n2 = this.LIZ.d;
                    Intrinsics.checkNotNull(numLIZ);
                    interfaceC2381801I5n2.LIZ(numLIZ.intValue());
                }
            };
            ?? r4 = new C0ZYR(c1e2j, interfaceC2381801I5n, r0) { // from class: X.1I5I
                public final C1E2J a;
                public final RTCEngine b;
                public final C1I5L c;
                public int d;
                public int e;
                public ByteBuffer i;
                public volatile boolean k;
                public int f = -1;
                public AudioSampleRate g = AudioSampleRate.AUDIO_SAMPLE_RATE_44100;
                public AudioChannel h = AudioChannel.AUDIO_CHANNEL_STEREO;
                public final Object j = new Object();
                public volatile boolean l = false;

                /* renamed from: m, reason: collision with root package name */
                public long f5020m = 0;
                public long n = 0;
                public long o = 0;

                @Override // X.C0ZYR
                public final void LIZJ() {
                    this.a.el1().getValue().LJIILLIIL("AudioProcessor", "call audioClose");
                    if (this.k) {
                        this.k = false;
                        this.l = true;
                        synchronized (this.j) {
                            this.j.notifyAll();
                        }
                        this.b.getMediaPlayer(0).stop();
                    }
                }

                @Override // X.C0ZYR
                public final void LJFF(int i) {
                    this.a.el1().getValue().LJIILLIIL("AudioProcessor", "call audioRelease");
                    this.i = null;
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[PHI: r1
                  0x0010: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0008, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LJI(java.nio.ByteBuffer r2, java.nio.ByteBuffer r3) {
                    /*
                        float r2 = r2.getFloat()
                        r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                        int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                        if (r0 < 0) goto L10
                        r1 = 1065353216(0x3f800000, float:1.0)
                        int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L11
                    L10:
                        r2 = r1
                    L11:
                        r0 = 1191181824(0x46fffe00, float:32767.0)
                        float r2 = r2 * r0
                        int r0 = (int) r2
                        short r0 = (short) r0
                        r3.putShort(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1I5I.LJI(java.nio.ByteBuffer, java.nio.ByteBuffer):void");
                }

                {
                    this.a = c1e2j;
                    this.b = interfaceC2381801I5n.getRtcEngine();
                    this.c = r0;
                }

                @Override // X.C0ZYR
                public final void LJ(ByteBuffer[] byteBufferArr, int i, long j) {
                    this.n = i + this.n;
                    this.o++;
                    if (System.currentTimeMillis() - this.f5020m >= 30000) {
                        InterfaceC2381841I5r value = this.a.el1().getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("call audioProcess， totalSamples: ");
                        sb.append(this.n);
                        sb.append(", calledTotal: ");
                        sb.append(this.o);
                        sb.append(", timestamp: ");
                        sb.append(j);
                        value.LJIILLIIL("AudioProcessor", StringBuilderCache.release(sb));
                        this.f5020m = System.currentTimeMillis();
                        this.n = 0L;
                        this.o = 0L;
                    }
                    int i2 = this.d;
                    if (byteBufferArr != null && i >= 1) {
                        if (i2 == 1) {
                            if (byteBufferArr.length < 1 || byteBufferArr[0] == null) {
                                return;
                            }
                        } else if (i2 == 2 && (byteBufferArr.length < 2 || byteBufferArr[0] == null || byteBufferArr[1] == null)) {
                            return;
                        }
                        int i3 = i2 * i * 2;
                        ByteBuffer byteBuffer = this.i;
                        if (byteBuffer == null || byteBuffer.capacity() < i3) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
                            this.i = byteBufferAllocate;
                            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        }
                        this.i.clear();
                        if (i2 == 1) {
                            ByteBuffer byteBuffer2 = byteBufferArr[0];
                            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
                            int i4 = 0;
                            do {
                                LJI(byteBuffer2, this.i);
                                i4++;
                            } while (i4 < i);
                        } else {
                            if (i2 != 2) {
                                return;
                            }
                            ByteBuffer byteBuffer3 = byteBufferArr[0];
                            ByteBuffer byteBuffer4 = byteBufferArr[1];
                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                            byteBuffer3.order(byteOrder);
                            byteBuffer4.order(byteOrder);
                            int i5 = 0;
                            do {
                                LJI(byteBuffer3, this.i);
                                LJI(byteBuffer4, this.i);
                                i5++;
                            } while (i5 < i);
                        }
                        if (!this.k) {
                            return;
                        }
                        if (this.l) {
                            int i6 = 0;
                            do {
                                this.b.getMediaPlayer(0).pushExternalAudioFrame(new AudioFrame(new byte[23040], 5760, this.g, this.h));
                                i6++;
                            } while (i6 < 2);
                            this.l = false;
                        }
                        this.b.getMediaPlayer(0).pushExternalAudioFrame(new AudioFrame(this.i.array(), i, this.g, this.h));
                    }
                }

                @Override // X.C0ZYR
                public final void LIZLLL(int i, int i2, int i3, int i4) {
                    this.e = i;
                    this.d = i2;
                    this.f = i4;
                    this.g = AudioSampleRate.fromId(i);
                    this.h = AudioChannel.fromId(this.d);
                    InterfaceC2381841I5r value = this.a.el1().getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("call audioOpen, sampleRate = ");
                    sb.append(this.e);
                    sb.append(", channels = ");
                    sb.append(this.d);
                    sb.append(", format = ");
                    sb.append(this.f);
                    sb.append(", audioSampleRate = ");
                    sb.append(this.g);
                    sb.append(", audioChannel = ");
                    sb.append(this.h);
                    value.LJIILLIIL("AudioProcessor", StringBuilderCache.release(sb));
                    MediaPlayerCustomSource mediaPlayerCustomSource = new MediaPlayerCustomSource();
                    MediaPlayerConfig mediaPlayerConfig = new MediaPlayerConfig();
                    mediaPlayerConfig.type = AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT;
                    this.b.getMediaPlayer(0).openWithCustomSource(mediaPlayerCustomSource, mediaPlayerConfig);
                    this.c.LIZ();
                    this.k = true;
                    this.l = true;
                }
            };
            this.k = r4;
            Intrinsics.checkNotNull(r4);
            iLivePlayerClient.setAudioProcessor(r4, true);
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelBindAudioProcessor, new JSONObject());
            InterfaceC2381841I5r value = this.a.el1().getValue();
            if (value != null) {
                value.LJIILLIIL("AudioManager", "call bindAudioProcessor for livePlayer");
                return;
            }
            return;
        }
        InterfaceC2381841I5r value2 = this.a.el1().getValue();
        if (value2 == null) {
            return;
        }
        value2.LJIILLIIL("AudioManager", "call bindAudioProcessor for livePlayer, but already hasBindAudioProcess");
    }

    public final void LJII(ILivePlayerClient iLivePlayerClient) {
        if (this.g) {
            C1I5I c1i5i = this.k;
            Intrinsics.checkNotNull(c1i5i);
            iLivePlayerClient.unbindAudioProcessor(c1i5i, true);
            this.g = false;
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelUnBindAudioProcessor, new JSONObject());
            InterfaceC2381841I5r value = this.a.el1().getValue();
            if (value != null) {
                value.LJIILLIIL("AudioManager", "call unbindAudioProcessor for livePlayer");
                return;
            }
            return;
        }
        InterfaceC2381841I5r value2 = this.a.el1().getValue();
        if (value2 == null) {
            return;
        }
        value2.LJIILLIIL("AudioManager", "call unbindAudioProcessor for livePlayer, but not hasBindAudioProcess");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        IChannelLinkerSilenceContent silenceContent;
        if (iMessage instanceof ILinkChannelMessage) {
            ILinkChannelMessage iLinkChannelMessage = (ILinkChannelMessage) iMessage;
            if (((int) iLinkChannelMessage.getMessageType()) == ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_SILENCE_STATUS.getValue() && (silenceContent = iLinkChannelMessage.getSilenceContent()) != null) {
                long messageId = iLinkChannelMessage.getMessageId();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg_id", messageId);
                jSONObject.put("from_user_id", silenceContent.getFromUserIdString());
                jSONObject.put("to_user_id", silenceContent.getToUserIdString());
                jSONObject.put("silence_status", silenceContent.getSilenceStatus());
                jSONObject.put("silence_source", silenceContent.getSilenceSource());
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelMsgSilence, jSONObject);
                if (Intrinsics.areEqual(silenceContent.getToUserIdString(), LJ())) {
                    if (silenceContent.getSilenceSource() == 1) {
                        if (!Intrinsics.areEqual(silenceContent.getFromUserIdString(), silenceContent.getToUserIdString()) && silenceContent.getSilenceStatus() == 2) {
                            LJIIJ(false);
                            return;
                        }
                        return;
                    }
                    if (silenceContent.getSilenceSource() != 2) {
                        return;
                    }
                    LJIIJ(false);
                }
            }
        }
    }

    public final void LJFF(String targetUserId, String targetUserSecId, String reason) throws JSONException {
        long roomId;
        IRoom value;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(targetUserSecId, "targetUserSecId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (NetworkUtils.LJ(C1621630sBy.LJI())) {
            if (this.i) {
                return;
            }
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            Intrinsics.checkNotNull(interfaceC1591810rPsLJIIJ);
            InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPsLJIIJ.getRoom();
            if (room != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            InterfaceC2381851I5s value2 = this.a.Zk1().getValue();
            if (value2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("target_user_id", targetUserId);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartSilence, jSONObject);
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.i = true;
                Single<C941030aUE<C0A8U>> singleLinkMicSilence = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicSilence(roomId, value2.getChannelId(), ((IBaseUserBase) value2.getOwnerExt().c).getSecUid(), targetUserSecId);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.f.add(singleLinkMicSilence.compose(new C945080aal()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS11S2100100_52(targetUserId, reason, jCurrentTimeMillis, this, 0), 3), new AConsumerS128S0100000_41((Function1) new ALambdaS11S2100100_52(this, targetUserId, reason, jCurrentTimeMillis, 1), 3)));
                return;
            }
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11ae27);
    }

    public final void LJI(String targetUserId, String targetUserSecId, String reason) throws JSONException {
        long roomId;
        IRoom value;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(targetUserSecId, "targetUserSecId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (NetworkUtils.LJ(C1621630sBy.LJI())) {
            if (this.j) {
                return;
            }
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            Intrinsics.checkNotNull(interfaceC1591810rPsLJIIJ);
            InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPsLJIIJ.getRoom();
            if (room != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            InterfaceC2381851I5s value2 = this.a.Zk1().getValue();
            if (value2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("target_user_id", targetUserId);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartUnSilence, jSONObject);
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.j = true;
                Single<C941030aUE<C0A8V>> singleLinkMicUnSilence = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicUnSilence(roomId, value2.getChannelId(), ((IBaseUserBase) value2.getOwnerExt().c).getSecUid(), targetUserSecId);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.f.add(singleLinkMicUnSilence.compose(new C945080aal()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS11S2100100_52(targetUserId, reason, jCurrentTimeMillis, this, 2), 3), new AConsumerS128S0100000_41((Function1) new ALambdaS11S2100100_52(this, targetUserId, reason, jCurrentTimeMillis, 3), 3)));
                return;
            }
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11ae27);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1I5U] */
    public C2381761I5j(C1E2J dataContext, Context context, IChannelLinkService channelLinkService, C1I5Q linkEngine, C2381671I5a audioManagerCallback) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelLinkService, "channelLinkService");
        Intrinsics.checkNotNullParameter(linkEngine, "linkEngine");
        Intrinsics.checkNotNullParameter(audioManagerCallback, "audioManagerCallback");
        this.a = dataContext;
        this.b = context;
        this.c = channelLinkService;
        this.d = linkEngine;
        this.e = audioManagerCallback;
        this.f = new CompositeDisposable();
        PluginProperty<Map<String, String>> CHAT_CHANNEL_LINK_RTC_VOLUME_VALUE_MAP = LiveInfraPluginProperties.CHAT_CHANNEL_LINK_RTC_VOLUME_VALUE_MAP;
        Intrinsics.checkNotNullExpressionValue(CHAT_CHANNEL_LINK_RTC_VOLUME_VALUE_MAP, "CHAT_CHANNEL_LINK_RTC_VOLUME_VALUE_MAP");
        this.n = CHAT_CHANNEL_LINK_RTC_VOLUME_VALUE_MAP;
        PluginProperty<Map<String, Boolean>> CHAT_CHANNEL_LINK_RTC_VOLUME_SWITCH_MAP = LiveInfraPluginProperties.CHAT_CHANNEL_LINK_RTC_VOLUME_SWITCH_MAP;
        Intrinsics.checkNotNullExpressionValue(CHAT_CHANNEL_LINK_RTC_VOLUME_SWITCH_MAP, "CHAT_CHANNEL_LINK_RTC_VOLUME_SWITCH_MAP");
        this.o = CHAT_CHANNEL_LINK_RTC_VOLUME_SWITCH_MAP;
        linkEngine.LIZLLL(new C1I5N() { // from class: X.1I5U
            @Override // X.C1I5N
            public final void LIZJ(List<C2374801Hr1> speakers) {
                Intrinsics.checkNotNullParameter(speakers, "speakers");
            }

            @Override // X.C1I5N
            public final void LJ() {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    interfaceC2381841I5rLIZ.LJIILLIIL("AudioManager", "onFirstLocalAudioFrame");
                }
            }

            @Override // X.C1I5N
            public final void LJFF() {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    interfaceC2381841I5rLIZ.LJIILLIIL("AudioManager", "onFirstRemoteAudioFrame");
                }
            }

            @Override // X.C1I5N
            public final void LIZIZ(boolean z) throws JSONException {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLocalAudioStateChanged, isPublishOpen = ");
                    sb.append(z);
                    interfaceC2381841I5rLIZ.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_publish_open", z);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelOnLocalAudioPublishStateChanged, jSONObject);
                this.LIZ.e.LIZIZ(z);
            }

            @Override // X.C1I5N
            public final void LIZLLL(boolean z) throws JSONException {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLocalAudioStateChanged, isCaptureOpen = ");
                    sb.append(z);
                    interfaceC2381841I5rLIZ.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_capture_open", z);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelOnLocalAudioCaptureStateChanged, jSONObject);
                this.LIZ.e.LIZLLL(z);
            }
        });
        this.q = new AObjectS187S0100000_52(this, 5);
        this.r = new AObjectS187S0100000_52(this, 1);
        this.s = new AObjectS187S0100000_52(this, 0);
        this.f5023t = new AObjectS187S0100000_52(this, 2);
        this.u = new AObjectS187S0100000_52(this, 6);
        this.v = new AObjectS187S0100000_52(this, 4);
        this.w = new AObjectS187S0100000_52(this, 3);
    }
}
