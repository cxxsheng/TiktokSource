package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644460P9l {
    public InterfaceC313390CAc LIZ;
    public Client LIZIZ;
    public RTCRoom LIZJ;
    public C644440P9j LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public InterfaceC644530P9s LJII;
    public InterfaceC644540P9t LJIIIIZZ;
    public boolean LJI = true;
    public final C644500P9p LJIIIZ = new ILiveStream.ILiveStreamInfoListener() { // from class: X.0P9p
        @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
        public final /* synthetic */ void onInfo(int i, int i2, String str) {
            ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
        }

        @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
        public final void onInfo(int i, int i2, int i3) {
            if (i != 8) {
                if (i != 9) {
                    if (i == 30) {
                        ALogger.i("AdventureLinkEngine", "MSG_INFO_CAPTURE_FIRST_FRAME");
                        InterfaceC644540P9t interfaceC644540P9t = this.a.LJIIIIZZ;
                        if (interfaceC644540P9t != null) {
                            interfaceC644540P9t.LJ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                ALogger.i("AdventureLinkEngine", "MSG_INFO_AUDIO_STOPED_CAPTURE");
                InterfaceC644540P9t interfaceC644540P9t2 = this.a.LJIIIIZZ;
                if (interfaceC644540P9t2 == null) {
                    return;
                }
                interfaceC644540P9t2.LIZLLL(false);
                return;
            }
            ALogger.i("AdventureLinkEngine", "MSG_INFO_AUDIO_STARTED_CAPTURE");
            InterfaceC644540P9t interfaceC644540P9t3 = this.a.LJIIIIZZ;
            if (interfaceC644540P9t3 == null) {
                return;
            }
            interfaceC644540P9t3.LIZLLL(true);
        }
    };
    public final C644480P9n LJIIJ = new AbstractC641380Oyz() { // from class: X.0P9n
        @Override // X.AbstractC641380Oyz
        public final void LIZIZ(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError, err: ");
            sb.append(i);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
        }

        @Override // X.AbstractC641380Oyz
        public final void LJIIIZ(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWarning, warn: ");
            sb.append(i);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
        }

        @Override // X.AbstractC641380Oyz
        public final void LJFF(UserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserJoined, userInfo: ");
            sb.append(JsonUtil.toJSONString(userInfo));
            sb.append(')');
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
            C644460P9l c644460P9l = this.LIZ;
            c644460P9l.LJFF = true;
            InterfaceC644530P9s interfaceC644530P9s = c644460P9l.LJII;
            if (interfaceC644530P9s != null) {
                interfaceC644530P9s.LIZ(userInfo.uid);
            }
        }

        @Override // X.AbstractC641380Oyz
        public final void LJII(String str, MediaStreamType mediaStreamType) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserPublishStream, uid: ");
            sb.append(str);
            sb.append(", type: ");
            sb.append(mediaStreamType);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
        }

        @Override // X.AbstractC641380Oyz
        public final void LJI(String str, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserLeave, uid: ");
            sb.append(str);
            sb.append(", reason: ");
            sb.append(i);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
            C644460P9l c644460P9l = this.LIZ;
            c644460P9l.LJFF = false;
            InterfaceC644530P9s interfaceC644530P9s = c644460P9l.LJII;
            if (interfaceC644530P9s != null) {
                interfaceC644530P9s.LIZIZ(str);
            }
        }

        @Override // X.AbstractC641380Oyz
        public final void LJIIIIZZ(String str, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserUnpublishStream, uid: ");
            sb.append(str);
            sb.append(", type: ");
            sb.append(mediaStreamType);
            sb.append(", reason: ");
            sb.append(streamRemoveReason);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
        }

        @Override // X.AbstractC641380Oyz
        public final void LIZLLL(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomStateChangedWithReason, roomId: ");
            sb.append(str);
            sb.append(", uid: ");
            sb.append(str);
            sb.append(", state: ");
            sb.append(roomState);
            sb.append(", reason: ");
            sb.append(roomStateChangeReason);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb));
            if (roomState == RoomState.LEFT) {
                ALogger.i("AdventureLinkEngine", "onLeaveRoom");
                C644460P9l c644460P9l = this.LIZ;
                c644460P9l.LJ = false;
                InterfaceC644530P9s interfaceC644530P9s = c644460P9l.LJII;
                if (interfaceC644530P9s != null) {
                    interfaceC644530P9s.LJ();
                }
                InterfaceC644540P9t interfaceC644540P9t = this.LIZ.LJIIIIZZ;
                if (interfaceC644540P9t != null) {
                    interfaceC644540P9t.LIZIZ(false);
                    return;
                }
                return;
            }
            if (roomState == RoomState.JOIN_SUCCESS) {
                if (roomStateChangeReason != RoomStateChangeReason.JOIN_ROOM || str == null || str2 == null) {
                    return;
                }
                C644460P9l c644460P9l2 = this.LIZ;
                c644460P9l2.LJ = true;
                InterfaceC644530P9s interfaceC644530P9s2 = c644460P9l2.LJII;
                if (interfaceC644530P9s2 != null) {
                    interfaceC644530P9s2.LIZJ(str, str2);
                }
                C644460P9l c644460P9l3 = this.LIZ;
                InterfaceC644540P9t interfaceC644540P9t2 = c644460P9l3.LJIIIIZZ;
                if (interfaceC644540P9t2 == null) {
                    return;
                }
                interfaceC644540P9t2.LIZIZ(c644460P9l3.LJI);
                return;
            }
            if (roomState != RoomState.JOIN_FAILED) {
                return;
            }
            this.LIZ.LJ = false;
            if (roomStateChangeReason == null) {
                return;
            }
            int iValue = roomStateChangeReason.value();
            InterfaceC644530P9s interfaceC644530P9s3 = this.LIZ.LJII;
            if (interfaceC644530P9s3 == null) {
                return;
            }
            interfaceC644530P9s3.LIZLLL(iValue);
        }
    };

    public final void LIZJ() {
        C644520P9r callback = C644470P9m.LJIIJ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIIZZ = callback;
    }

    public final void LIZLLL() {
        C300390BjG callback = C644470P9m.LJIIIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = callback;
    }

    public final void LIZ() {
        InterfaceC639450Ovs liveStream;
        ALogger.i("AdventureLinkEngine", "destroyEngine");
        RTCRoom rTCRoom = this.LIZJ;
        if (rTCRoom != null) {
            rTCRoom.destroy();
        }
        this.LIZJ = null;
        RTCEngine.destroyRTCEngine();
        InterfaceC313390CAc interfaceC313390CAc = this.LIZ;
        if (interfaceC313390CAc != null && (liveStream = interfaceC313390CAc.getLiveStream()) != null) {
            liveStream.release();
        }
        this.LIZ = null;
        this.LIZIZ = null;
        this.LJ = false;
        this.LJFF = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r12 = this;
            java.lang.String r1 = "AdventureLinkEngine"
            java.lang.String r0 = "pause"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            boolean r0 = r12.LJ
            if (r0 == 0) goto L78
            java.lang.String r0 = "pause start"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            X.0CAc r0 = r12.LIZ
            java.lang.String r3 = "adventure background pause"
            r2 = 0
            if (r0 == 0) goto L5d
            X.0Ovs r8 = r0.getLiveStream()
            if (r8 == 0) goto L5d
            r4 = 9200014(0x8c618e, float:1.2891965E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r1 = 1
            if (r0 != 0) goto L79
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r9[r2] = r0
            r9[r1] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L79
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(ZLjava/lang/String;)V"
            r11.<init>(r2, r0)
            r0 = -1331120241(0xffffffffb0a8b78f, float:-1.2275779E-9)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 9200014(0x8c618e, float:1.2891965E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "setAudioMute"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L79
        L5d:
            X.0CAc r0 = r12.LIZ
            if (r0 == 0) goto L6a
            X.0Ovs r0 = r0.getLiveStream()
            if (r0 == 0) goto L6a
            r0.pause(r3)
        L6a:
            com.ss.bytertc.engine.RTCRoom r0 = r12.LIZJ
            if (r0 == 0) goto L71
            r0.publishStreamAudio(r2)
        L71:
            X.0P9t r0 = r12.LJIIIIZZ
            if (r0 == 0) goto L78
            r0.LIZIZ(r2)
        L78:
            return
        L79:
            r8.LJZL(r1, r3)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C644460P9l.LIZIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r13 = this;
            java.lang.String r1 = "AdventureLinkEngine"
            java.lang.String r0 = "resume"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            boolean r0 = r13.LJ
            if (r0 == 0) goto Lac
            java.lang.String r0 = "resume start"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            X.0CAc r4 = r13.LIZ
            r3 = 1922980294(0x729e59c6, float:6.2729166E30)
            java.lang.String r2 = "adventure background resume"
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L58
            X.0Ovs r9 = r4.getLiveStream()
            if (r9 == 0) goto L58
            r5 = 9200004(0x8c6184, float:1.2891951E-38)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            if (r4 != 0) goto Lb1
            java.lang.Object[] r10 = new java.lang.Object[r1]
            r10[r0] = r2
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r4 != 0) goto Lb1
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r4 = "(Ljava/lang/String;)V"
            r12.<init>(r0, r4)
            r12.setHashTokenValue(r3)
            r12.psm = r0
            r6 = 9200004(0x8c6184, float:1.2891951E-38)
            java.lang.String r7 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r8 = "resume"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r4 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r4 = r4.isIntercept()
            if (r4 == 0) goto Lb1
        L58:
            X.0CAc r4 = r13.LIZ
            if (r4 == 0) goto L9e
            X.0Ovs r9 = r4.getLiveStream()
            if (r9 == 0) goto L9e
            r5 = 9200014(0x8c618e, float:1.2891965E-38)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            if (r4 != 0) goto Lad
            r4 = 2
            java.lang.Object[] r10 = new java.lang.Object[r4]
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r10[r0] = r4
            r10[r1] = r2
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r4 != 0) goto Lad
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r4 = "(ZLjava/lang/String;)V"
            r12.<init>(r0, r4)
            r12.setHashTokenValue(r3)
            r12.psm = r0
            r6 = 9200014(0x8c618e, float:1.2891965E-38)
            java.lang.String r7 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r8 = "setAudioMute"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r3 = r3.isIntercept()
            if (r3 == 0) goto Lad
        L9e:
            com.ss.bytertc.engine.RTCRoom r0 = r13.LIZJ
            if (r0 == 0) goto La5
            r0.publishStreamAudio(r1)
        La5:
            X.0P9t r0 = r13.LJIIIIZZ
            if (r0 == 0) goto Lac
            r0.LIZIZ(r1)
        Lac:
            return
        Lad:
            r9.LJZL(r0, r2)
            goto L9e
        Lb1:
            r9.resume(r2)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C644460P9l.LJ():void");
    }
}
