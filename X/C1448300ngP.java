package X;

import android.os.Bundle;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.MiniGame;
import com.bytedance.android.live.broadcast.minigame.BroadcastMiniGameInternalService;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.minigame.AudioFrame;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.android.livesdkapi.minigame.LiveStreamCallback;
import com.bytedance.android.livesdkapi.minigame.PushParams;
import com.bytedance.android.livesdkapi.minigame.RoomCreatedCallback;
import com.bytedance.android.livesdkapi.minigame.RoomParams;
import com.bytedance.android.livesdkapi.minigame.SeiMessageType;
import com.bytedance.android.livesdkapi.minigame.VideoFrame;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ngP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448300ngP implements IPushStream {
    public MiniGameStartLiveViewModel LIZ;
    public InterfaceC639450Ovs LIZIZ;
    public final CompositeDisposable LIZJ;
    public final InterfaceC1447900nfl LIZLLL;
    public RoomCreatedCallback LJ;
    public PushParams LJFF;
    public InterfaceC1450130njM LJI;
    public LiveStreamCallback LJII;
    public long LJIIIIZZ;
    public final C0QK5 LJIIIZ;
    public Disposable LJIIJ;

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void changeGameFinish() throws JSONException {
        hideSeiMessage(SeiMessageType.CHANGE_GAME.getCode());
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void pause() {
        C15873063g status;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZIZ;
        if (interfaceC639450Ovs != null && (status = interfaceC639450Ovs.getStatus()) != null && status.LIZ == 3) {
            return;
        }
        InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZIZ;
        if (interfaceC639450Ovs2 != null) {
            interfaceC639450Ovs2.pause("push stream pause");
        }
        InterfaceC1450130njM interfaceC1450130njM = this.LJI;
        if (interfaceC1450130njM != null) {
            interfaceC1450130njM.onPause("anchor_pause");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resume() {
        /*
            r10 = this;
            X.0Ovs r0 = r10.LIZIZ
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L13
            X.063g r0 = r0.getStatus()
            if (r0 == 0) goto L13
            boolean r0 = r0.LIZ()
            if (r0 != r4) goto L13
            return
        L13:
            com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel r0 = r10.LIZ
            if (r0 == 0) goto L2a
            X.04Zt r0 = r0.gl1()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r4) goto L2a
            return
        L2a:
            X.0Ovs r6 = r10.LIZIZ
            if (r6 == 0) goto L6a
            r2 = 9200004(0x8c6184, float:1.2891951E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            java.lang.String r1 = "push stream resume"
            if (r0 != 0) goto L74
            java.lang.Object[] r7 = new java.lang.Object[r4]
            r7[r3] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L74
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r9.<init>(r3, r0)
            r0 = -879104989(0xffffffffcb99ec23, float:-2.0174918E7)
            r9.setHashTokenValue(r0)
            r9.psm = r3
            r3 = 9200004(0x8c6184, float:1.2891951E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "resume"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L74
        L6a:
            X.0njM r1 = r10.LJI
            if (r1 == 0) goto L73
            java.lang.String r0 = "anchor_resume"
            r1.onResume(r0)
        L73:
            return
        L74:
            r6.resume(r1)
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1448300ngP.resume():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stop() {
        /*
            r14 = this;
            X.0Ovs r8 = r14.LIZIZ
            java.lang.String r3 = "()V"
            r1 = 58862584(0x3822bf8, float:7.650808E-37)
            r0 = 0
            if (r8 == 0) goto L3d
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r2 != 0) goto Lc5
            java.lang.Object[] r9 = new java.lang.Object[r0]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r2 != 0) goto Lc5
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r0, r3)
            r11.setHashTokenValue(r1)
            r11.psm = r0
            r5 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "stopVideoCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r2 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r2.isIntercept()
            if (r2 == 0) goto Lc5
        L3d:
            X.0Ovs r10 = r14.LIZIZ
            r2 = 1
            if (r10 == 0) goto L7b
            r6 = 9200013(0x8c618d, float:1.2891964E-38)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10)
            java.lang.String r5 = "start push stream"
            if (r4 != 0) goto Lc1
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r0] = r5
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10, r11)
            if (r4 != 0) goto Lc1
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r4 = "(Ljava/lang/String;)V"
            r13.<init>(r0, r4)
            r13.setHashTokenValue(r1)
            r13.psm = r0
            r7 = 9200013(0x8c618d, float:1.2891964E-38)
            java.lang.String r8 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r9 = "stopAudioCapture"
            java.lang.String r12 = "void"
            com.bytedance.helios.statichook.api.Result r4 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r4 = r4.isIntercept()
            if (r4 == 0) goto Lc1
        L7b:
            X.0Ovs r8 = r14.LIZIZ
            if (r8 == 0) goto Lb2
            r5 = 9200003(0x8c6183, float:1.289195E-38)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto Lbd
            java.lang.Object[] r9 = new java.lang.Object[r0]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto Lbd
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r0, r3)
            r11.setHashTokenValue(r1)
            r11.psm = r0
            r5 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "stop"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lbd
        Lb2:
            X.0njM r0 = r14.LJI
            if (r0 == 0) goto Lb9
            r0.onStop(r2)
        Lb9:
            r14.LIZ()
            return
        Lbd:
            r8.stop()
            goto Lb2
        Lc1:
            r10.LJJJJLI(r5)
            goto L7b
        Lc5:
            r8.stopVideoCapture()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1448300ngP.stop():void");
    }

    public final void LIZ() {
        String ownerUserIdString;
        String idStr;
        String gameId;
        String name;
        String ownerUserIdString2;
        String idStr2;
        String gameId2;
        InterfaceC1162204Zt<MiniGame> interfaceC1162204ZtDl1;
        MiniGame value;
        InterfaceC1162204Zt<MiniGame> interfaceC1162204ZtDl12;
        MiniGame value2;
        InterfaceC1162204Zt<Room> room;
        Room value3;
        InterfaceC1162204Zt<Room> room2;
        Room value4;
        InterfaceC1162204Zt<MiniGame> interfaceC1162204ZtDl13;
        MiniGame value5;
        InterfaceC1162204Zt<MiniGame> interfaceC1162204ZtDl14;
        MiniGame value6;
        InterfaceC1162204Zt<Room> room3;
        Room value7;
        InterfaceC1162204Zt<Room> room4;
        Room value8;
        Pair[] pairArr = new Pair[4];
        MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.LIZ;
        String name2 = null;
        if (miniGameStartLiveViewModel != null && (room4 = miniGameStartLiveViewModel.getRoom()) != null && (value8 = room4.getValue()) != null) {
            ownerUserIdString = value8.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
        MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
        if (miniGameStartLiveViewModel2 != null && (room3 = miniGameStartLiveViewModel2.getRoom()) != null && (value7 = room3.getValue()) != null) {
            idStr = value7.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", idStr);
        MiniGameStartLiveViewModel miniGameStartLiveViewModel3 = this.LIZ;
        if (miniGameStartLiveViewModel3 != null && (interfaceC1162204ZtDl14 = miniGameStartLiveViewModel3.dl1()) != null && (value6 = interfaceC1162204ZtDl14.getValue()) != null) {
            gameId = value6.getGameId();
        } else {
            gameId = null;
        }
        pairArr[2] = TuplesKt.to("mini_game_id", gameId);
        MiniGameStartLiveViewModel miniGameStartLiveViewModel4 = this.LIZ;
        if (miniGameStartLiveViewModel4 != null && (interfaceC1162204ZtDl13 = miniGameStartLiveViewModel4.dl1()) != null && (value5 = interfaceC1162204ZtDl13.getValue()) != null) {
            name = value5.getName();
        } else {
            name = null;
        }
        pairArr[3] = TuplesKt.to("game_name", name);
        C2359291HGy.LIZLLL().sendLog("livesdk_circusee_end", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        String strValueOf = String.valueOf((System.currentTimeMillis() - this.LJIIIIZZ) / 1000);
        Pair[] pairArr2 = new Pair[5];
        MiniGameStartLiveViewModel miniGameStartLiveViewModel5 = this.LIZ;
        if (miniGameStartLiveViewModel5 != null && (room2 = miniGameStartLiveViewModel5.getRoom()) != null && (value4 = room2.getValue()) != null) {
            ownerUserIdString2 = value4.getOwnerUserIdString();
        } else {
            ownerUserIdString2 = null;
        }
        pairArr2[0] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString2));
        MiniGameStartLiveViewModel miniGameStartLiveViewModel6 = this.LIZ;
        if (miniGameStartLiveViewModel6 != null && (room = miniGameStartLiveViewModel6.getRoom()) != null && (value3 = room.getValue()) != null) {
            idStr2 = value3.getIdStr();
        } else {
            idStr2 = null;
        }
        pairArr2[1] = TuplesKt.to("room_id", idStr2);
        MiniGameStartLiveViewModel miniGameStartLiveViewModel7 = this.LIZ;
        if (miniGameStartLiveViewModel7 != null && (interfaceC1162204ZtDl12 = miniGameStartLiveViewModel7.dl1()) != null && (value2 = interfaceC1162204ZtDl12.getValue()) != null) {
            gameId2 = value2.getGameId();
        } else {
            gameId2 = null;
        }
        pairArr2[2] = TuplesKt.to("mini_game_id", gameId2);
        MiniGameStartLiveViewModel miniGameStartLiveViewModel8 = this.LIZ;
        if (miniGameStartLiveViewModel8 != null && (interfaceC1162204ZtDl1 = miniGameStartLiveViewModel8.dl1()) != null && (value = interfaceC1162204ZtDl1.getValue()) != null) {
            name2 = value.getName();
        }
        pairArr2[3] = TuplesKt.to("game_name", name2);
        pairArr2[4] = TuplesKt.to("duration", strValueOf);
        C2359291HGy.LIZLLL().sendLog("livesdk_circusee_duration", MapsKt__MapsKt.mapOf(pairArr2), new Object[0]);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void setStreamCallback(LiveStreamCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LJII = cb;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0QK5] */
    public C1448300ngP(BroadcastMiniGameInternalService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZJ = (CompositeDisposable) service.d.getValue();
        this.LIZLLL = new BroadcastService().getBroadcastCommonService();
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = new InterfaceC631080OiN() { // from class: X.0QK5
            @Override // X.InterfaceC631080OiN
            public final /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
                LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
            }

            @Override // X.InterfaceC631080OiN
            public final void onStreamStart() {
            }

            @Override // X.InterfaceC631080OiN
            public final /* synthetic */ void reportBroadcastSilent(boolean z) {
                LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
            }

            @Override // X.InterfaceC631080OiN
            public final void onNetworkLow() {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onNetworkLow();
                }
            }

            @Override // X.InterfaceC631080OiN
            public final void onReconnect() {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onReconnect();
                }
                ToastUtil.centerToast(R.string.__res_0x7f11a3ff);
                HashMap map = new HashMap();
                map.put(PushMessageHelper.ERROR_TYPE, ProfileManager.VERSION);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
            }

            @Override // X.InterfaceC631080OiN
            public final void onReconnected() {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onReconnected();
                }
                ToastUtil.centerToast(R.string.__res_0x7f11a462);
                HashMap map = new HashMap();
                map.put(PushMessageHelper.ERROR_TYPE, "2");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
            }

            @Override // X.InterfaceC631080OiN
            public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onAudioCaptureChanged(arrayList);
                }
            }

            @Override // X.InterfaceC631080OiN
            public final void onFpsInfo(float f) {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onFpsInfo(f);
                }
            }

            @Override // X.InterfaceC631080OiN
            public final void onInfo(float f) {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onInfo(f);
                }
            }

            @Override // X.InterfaceC631080OiN
            public final void onNetworkStatus(int i) {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onNetworkStatus(i);
                }
            }

            @Override // X.InterfaceC631080OiN
            public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
                LiveStreamCallback liveStreamCallback = this.a.LJII;
                if (liveStreamCallback != null) {
                    liveStreamCallback.onVideoCaptureChanged(arrayList);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x015c  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0175  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0179  */
            @Override // X.InterfaceC631080OiN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStreamEnd(int r22, X.C0QJA r23) {
                /*
                    Method dump skipped, instructions count: 422
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0QK5.onStreamEnd(int, X.0QJA):void");
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void hideSeiMessage(int i) throws JSONException {
        C04MB c04mb = C04MB.LIZ;
        if (!c04mb.getValue().LIZIZ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action_type", "action_hide");
        jSONObject.put("msg_type", i);
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZIZ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.addSeiField("sei_key_timor_live", jSONObject, c04mb.getValue().LIZJ(), true, true);
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void pushAudioFrame(AudioFrame audio) {
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(audio, "audio");
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZIZ;
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
            liveCore.pushAudioFrame(audio.getData(), audio.getSampleHZ(), audio.getChannel(), audio.getBitWidth(), audio.getSampleCount(), audio.getTimestamp());
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void pushVideoFrame(VideoFrame video) {
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZIZ;
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
            liveCore.pushVideoFrame(video.getData(), video.getWidth(), video.getHeight(), video.getColorFormat(), video.getTimestamp());
        }
    }

    public static void LIZIZ(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "type", "live_core_stream_end_close_live");
        BaseMonitor.LJIILIIL(jSONObject, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str);
        C936910aNa.LJIIIIZZ("ttlive_anchor_close_room", 1, jSONObject);
        LiveBroadcastBaseMonitor.LIZ(LiveMode.SCREEN_RECORD, "live_core_stream_end_close_live", i, str);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void showSeiMessage(int i, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C04MB.LIZ.getValue().LIZIZ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action_type", "action_show");
        jSONObject.put("msg_type", i);
        jSONObject.put("msg", msg);
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZIZ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.addSeiField("sei_key_timor_live", jSONObject, -1, true, true);
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void changeGame(String newGameId, String newLiveTitle, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(newGameId, "newGameId");
        Intrinsics.checkNotNullParameter(newLiveTitle, "newLiveTitle");
        Intrinsics.checkNotNullParameter(msg, "msg");
        showSeiMessage(SeiMessageType.CHANGE_GAME.getCode(), msg);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IPushStream
    public final void start(RoomParams roomParams, PushParams pushParams, RoomCreatedCallback cb) {
        InterfaceC1447010neK interfaceC1447010neK;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<MiniGame> interfaceC1162204ZtDl1;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        C15873063g status;
        Intrinsics.checkNotNullParameter(roomParams, "roomParams");
        Intrinsics.checkNotNullParameter(cb, "cb");
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZIZ;
        if (interfaceC639450Ovs != null && (status = interfaceC639450Ovs.getStatus()) != null && status.LIZ()) {
            return;
        }
        MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
        if (miniGameStartLiveViewModel2 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) miniGameStartLiveViewModel2.f5602m.LIZ(miniGameStartLiveViewModel2, MiniGameStartLiveViewModel.v[3])) != null) {
            interfaceC1162304Zu2.setValue(roomParams.getTitle());
        }
        MiniGameStartLiveViewModel miniGameStartLiveViewModel3 = this.LIZ;
        if (miniGameStartLiveViewModel3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) miniGameStartLiveViewModel3.n.LIZ(miniGameStartLiveViewModel3, MiniGameStartLiveViewModel.v[4])) != null) {
            C945150aas c945150aas = new C945150aas();
            c945150aas.LIZJ(roomParams.getCover());
            interfaceC1162304Zu.setValue(c945150aas);
        }
        MiniGameStartLiveViewModel miniGameStartLiveViewModel4 = this.LIZ;
        if (miniGameStartLiveViewModel4 != null && (interfaceC1162204ZtDl1 = miniGameStartLiveViewModel4.dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(new MiniGame(roomParams.getGameId(), roomParams.getGameName()));
        }
        Boolean liveAgreement = roomParams.getLiveAgreement();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(liveAgreement, bool) && (miniGameStartLiveViewModel = this.LIZ) != null && (interfaceC1162204ZtFl1 = miniGameStartLiveViewModel.fl1()) != null) {
            interfaceC1162204ZtFl1.setValue(bool);
        }
        this.LJFF = pushParams;
        this.LJ = cb;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel5 = this.LIZ;
        if (miniGameStartLiveViewModel5 != null && (interfaceC1447010neK = miniGameStartLiveViewModel5.g) != null) {
            interfaceC1447010neK.process();
        }
        this.LJIIIIZZ = System.currentTimeMillis();
    }
}
