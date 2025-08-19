package X;

import android.text.TextUtils;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl$rtcIRTCRoomEventHandler$1;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.video.IVideoSink;

/* renamed from: X.0xS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1823840xS7 {
    public C0P0B LIZ;
    public C1824180xSf LIZIZ;
    public C1818070xIo LIZJ;
    public String LIZLLL;

    public final int LIZJ(IVideoSink iVideoSink, String str) {
        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.LIZLLL, str, StreamIndex.STREAM_INDEX_MAIN);
        if (this.LIZLLL == null) {
            XrRtcLogger.LIZ.LIZJ("BaseRtcEngineHelper", "setupRemoteVideoSink fail, roomId == null");
        }
        return this.LIZ.LJII(remoteStreamKey, iVideoSink, VideoPixelFormat.I420);
    }

    public static void LIZIZ(String str, boolean z) {
        C942780aX3 c942780aX3 = new C942780aX3();
        c942780aX3.LJFF("is_success", z);
        c942780aX3.LJ("library_name", str, InterfaceC940690aTg.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xr_load_rtc_library_result", c942780aX3.LIZ, "com.bytedance.android.xr.business.newlivecore.BaseRtcEngineHelper", "com.bytedance.android.xr.business.newlivecore.BaseRtcEngineHelper", "logLibraryLoadEvent", "(ZLjava/lang/String;)V", "0");
    }

    public final void LIZ(String str, XrCallingCoreImpl$rtcIRTCRoomEventHandler$1 xrCallingCoreImpl$rtcIRTCRoomEventHandler$1) {
        RTCRoom rTCRoomCreateRTCRoom;
        this.LIZLLL = str;
        if (this.LIZ != null && !TextUtils.isEmpty(str)) {
            C0P0B c0p0b = this.LIZ;
            if (c0p0b.LIZ != null) {
                rTCRoomCreateRTCRoom = c0p0b.LIZ.createRTCRoom(str);
            } else {
                rTCRoomCreateRTCRoom = null;
            }
            if (this.LIZIZ == null && rTCRoomCreateRTCRoom != null) {
                this.LIZIZ = new C1824180xSf(rTCRoomCreateRTCRoom);
            }
            C1824180xSf c1824180xSf = this.LIZIZ;
            if (c1824180xSf != null && xrCallingCoreImpl$rtcIRTCRoomEventHandler$1 != null) {
                c1824180xSf.LIZ.setRTCRoomEventHandler(xrCallingCoreImpl$rtcIRTCRoomEventHandler$1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC1823840xS7(final android.content.Context r20, java.lang.String r21, com.ss.bytertc.engine.handler.IRTCEngineEventHandler r22, X.C1818070xIo r23, java.lang.String r24, X.C1824280xSp r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1823840xS7.<init>(android.content.Context, java.lang.String, com.ss.bytertc.engine.handler.IRTCEngineEventHandler, X.0xIo, java.lang.String, X.0xSp):void");
    }
}
