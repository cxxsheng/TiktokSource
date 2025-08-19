package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.livertc.RTCEngineProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;

/* renamed from: X.0Oz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC641410Oz2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C641780Ozd a;
    public final /* synthetic */ IRTCRoomEventHandler b;
    public final /* synthetic */ Client.RtcBusinessType c;
    public final /* synthetic */ IRTCRoomEventHandlerEx d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RTCRoomConfig f;
    public final /* synthetic */ C641090OyW g;

    @Override // java.lang.Runnable
    public final void run() {
        C641780Ozd c641780Ozd;
        C641090OyW c641090OyW = this.g;
        RTCEngineProxy rTCEngineProxy = c641090OyW.LIZJ;
        if (rTCEngineProxy != null && (c641780Ozd = this.a) != null) {
            c641090OyW.LJJZZI = rTCEngineProxy.createRTCRoomEx(c641780Ozd.LIZLLL);
            RTCRoomEx rTCRoomEx = this.g.LJJZZI;
            if (rTCRoomEx != null) {
                final IRTCRoomEventHandler iRTCRoomEventHandler = this.b;
                rTCRoomEx.setRTCRoomEventHandler(new C0P5Y(iRTCRoomEventHandler) { // from class: X.0Oz1
                    @Override // X.C0P5Y, com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserJoined(UserInfo userInfo) {
                        super.onUserJoined(userInfo);
                        if (userInfo.getUid().equals(this.LIZIZ.g.LJJJJZI)) {
                            AVLog.iow("ClientImpl", "Received my onUserJoined from rtcRoomEx");
                            return;
                        }
                        this.LIZIZ.g.LJJIFFI(userInfo.uid, true);
                        C641090OyW c641090OyW2 = this.LIZIZ.g;
                        c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 1003, 0L, userInfo.getUid());
                    }

                    @Override // X.C0P5Y, com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserLeave(String str, int i) {
                        super.onUserLeave(str, i);
                        if (str.equals(this.LIZIZ.g.LJJJJZI)) {
                            AVLog.iow("ClientImpl", "Received my onUserOffline from rtcRoomEx");
                            return;
                        }
                        this.LIZIZ.g.LJJIFFI(str, false);
                        C641090OyW c641090OyW2 = this.LIZIZ.g;
                        c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 1004, i, str);
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserPublishScreenVideo(String str, String str2, boolean z) {
                        super.onUserPublishScreenVideo(str, str2, z);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mRtcAuxRoom.onUserPublishScreenVideo uid: ");
                        sb.append(str2);
                        sb.append("RoomId: ");
                        sb.append(str);
                        sb.append("isPublish: ");
                        sb.append(z);
                        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
                    }

                    @Override // X.C0P5Y, com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserPublishStreamAudio(String str, String str2, boolean z) {
                        super.onUserPublishStreamAudio(str, str2, z);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mRtcAuxRoom.onUserPublishStreamAudio uid: ");
                        sb.append(str2);
                        sb.append("RoomId: ");
                        sb.append(str);
                        sb.append("isPublish: ");
                        sb.append(z);
                        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
                    }

                    @Override // X.C0P5Y, com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                        super.onRoomStateChangedWithReason(str, str2, roomState, roomStateChangeReason);
                        if (roomState == RoomState.LEFT) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("leaveRoom + roomid：");
                            sb.append(str);
                            sb.append("uid: ");
                            sb.append(str2);
                            AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
                        } else if (roomState == RoomState.JOIN_FAILED) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("joinAuxRoom failed + roomid：");
                            sb2.append(str);
                            sb2.append("uid: ");
                            sb2.append(str2);
                            AVLog.iod("ClientImpl", StringBuilderCache.release(sb2));
                        } else if (roomState == RoomState.JOIN_SUCCESS) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("joinAuxRoom success + roomid：");
                            sb3.append(str);
                            sb3.append("uid: ");
                            sb3.append(str2);
                            AVLog.iod("ClientImpl", StringBuilderCache.release(sb3));
                            RunnableC641410Oz2 runnableC641410Oz2 = this.LIZIZ;
                            if (runnableC641410Oz2.c == Client.RtcBusinessType.PK_CLOUD_GAME) {
                                runnableC641410Oz2.g.LJLILLLLZI = true;
                            }
                        }
                        if (roomState == RoomState.JOIN_SUCCESS && roomStateChangeReason == RoomStateChangeReason.JOIN_ROOM) {
                            C641090OyW c641090OyW2 = this.LIZIZ.g;
                            c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 1001, 0L, new Object[0]);
                        }
                    }
                });
                this.g.LJJZZI.setRTCRoomEventHandlerEx(new C0P2C(this.d));
                if (this.c == Client.RtcBusinessType.PK_CLOUD_GAME) {
                    this.g.LJJZZI.setUserVisibility(false);
                }
                if (this.c == Client.RtcBusinessType.REAL_TIME_CHORUS) {
                    this.g.LJJZZI.setUserVisibility(this.e);
                }
                this.g.LJJZZI.joinRoom(this.a.LIZ, new UserInfo(this.a.LJFF, ""), this.e, this.f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mRtcRoomEx.joinRoom roomId:");
                sb.append(this.a.LIZLLL);
                sb.append(" userId: ");
                sb.append(this.a.LJFF);
                sb.append(" businessType: ");
                sb.append(this.c);
                sb.append(" token = ");
                sb.append(this.a.LIZ);
                AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
            }
        }
    }

    public RunnableC641410Oz2(C641090OyW c641090OyW, C641780Ozd c641780Ozd, C644630PAc c644630PAc, Client.RtcBusinessType rtcBusinessType, C643370P5g c643370P5g, boolean z, RTCRoomConfig rTCRoomConfig) {
        this.g = c641090OyW;
        this.a = c641780Ozd;
        this.b = c644630PAc;
        this.c = rtcBusinessType;
        this.d = c643370P5g;
        this.e = z;
        this.f = rTCRoomConfig;
    }
}
