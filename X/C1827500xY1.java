package X;

import android.content.Intent;
import android.view.TextureView;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcStreamInfo;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcStreamVideoInfo;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.CameraId;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.ScreenMediaType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.AnsMode;
import com.ss.bytertc.engine.type.AudioScenarioType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.0xY1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827500xY1 implements IBdpRtcVideo {
    public final RTCEngine LIZ;
    public final List<IBdpRtcVideoEventHandler> LIZIZ = new CopyOnWriteArrayList();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void clearVideoEventHandler() {
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void destroy() {
        RTCEngine.destroyRTCEngineMulti(this.LIZ);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void stopScreenCapture() {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            rTCEngine.stopScreenCapture();
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int startAudioCapture() {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.startAudioCapture();
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int startVideoCapture() {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.startVideoCapture();
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int stopAudioCapture() {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.stopAudioCapture();
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int stopVideoCapture() {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.stopVideoCapture();
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void removeVideoEventHandler(IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler) {
        ((CopyOnWriteArrayList) this.LIZIZ).remove(iBdpRtcVideoEventHandler);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int setAudioPlaybackDevice(int i) {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.setDefaultAudioRoute(AudioRoute.fromId(i));
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int setRuntimeParameters(JSONObject jSONObject) {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.setRuntimeParameters(jSONObject);
        }
        return -1000;
    }

    public C1827500xY1(RTCEngine rTCEngine) {
        this.LIZ = rTCEngine;
        rTCEngine.setRtcVideoEventHandler(new IRTCEngineEventHandler() { // from class: X.0xcD
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onAudioRouteChanged(AudioRoute audioRoute) {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcVideoEventHandler) it.next()).onAudioRouteChanged(audioRoute.toString());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onNetworkTypeChanged(int i) {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcVideoEventHandler) it.next()).onNetworkTypeChanged(i);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
                if (remoteStreamKey == null) {
                    return;
                }
                BdpRtcStreamInfo.Builder builder = new BdpRtcStreamInfo.Builder();
                builder.setRoomId(remoteStreamKey.getRoomId());
                builder.setUid(remoteStreamKey.getUserId());
                builder.setHasVideo(false);
                builder.setHasAudio(true);
                builder.setVideoInfoList(Collections.emptyList());
                BdpRtcStreamInfo bdpRtcStreamInfoBuild = builder.build();
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler = (IBdpRtcVideoEventHandler) it.next();
                    if (iBdpRtcVideoEventHandler != null) {
                        iBdpRtcVideoEventHandler.onFirstRemoteAudioFrame(bdpRtcStreamInfoBuild);
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onUserStartAudioCapture(String str, String str2) {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcVideoEventHandler) it.next()).onUserAudioCaptureStateChanged(str, str2, true);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onUserStartVideoCapture(String str, String str2) {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcVideoEventHandler) it.next()).onUserVideoCaptureStateChanged(str, str2, true);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onUserStopAudioCapture(String str, String str2) {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcVideoEventHandler) it.next()).onUserAudioCaptureStateChanged(str, str2, false);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onUserStopVideoCapture(String str, String str2) {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcVideoEventHandler) it.next()).onUserVideoCaptureStateChanged(str, str2, false);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
                if (remoteStreamKey != null && videoFrameInfo != null) {
                    BdpRtcStreamVideoInfo.Builder builder = new BdpRtcStreamVideoInfo.Builder();
                    builder.setWidth(videoFrameInfo.getWidth());
                    builder.setHeight(videoFrameInfo.getHeight());
                    builder.setRotation(videoFrameInfo.rotation.value());
                    BdpRtcStreamVideoInfo bdpRtcStreamVideoInfoBuild = builder.build();
                    BdpRtcStreamInfo.Builder builder2 = new BdpRtcStreamInfo.Builder();
                    builder2.setRoomId(remoteStreamKey.getRoomId());
                    builder2.setUid(remoteStreamKey.getUserId());
                    boolean z = true;
                    builder2.setHasVideo(true);
                    builder2.setHasAudio(false);
                    if (remoteStreamKey.getStreamIndex() != StreamIndex.STREAM_INDEX_SCREEN) {
                        z = false;
                    }
                    builder2.setScreen(z);
                    builder2.setVideoInfoList(Collections.singletonList(bdpRtcStreamVideoInfoBuild));
                    BdpRtcStreamInfo bdpRtcStreamInfoBuild = builder2.build();
                    Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                    while (it.hasNext()) {
                        IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler = (IBdpRtcVideoEventHandler) it.next();
                        if (iBdpRtcVideoEventHandler != null) {
                            iBdpRtcVideoEventHandler.onFirstRemoteVideoFrameDecoded(bdpRtcStreamInfoBuild);
                        }
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
                if (remoteStreamKey != null && videoFrameInfo != null) {
                    BdpRtcStreamVideoInfo.Builder builder = new BdpRtcStreamVideoInfo.Builder();
                    builder.setWidth(videoFrameInfo.getWidth());
                    builder.setHeight(videoFrameInfo.getHeight());
                    builder.setRotation(videoFrameInfo.rotation.value());
                    BdpRtcStreamVideoInfo bdpRtcStreamVideoInfoBuild = builder.build();
                    BdpRtcStreamInfo.Builder builder2 = new BdpRtcStreamInfo.Builder();
                    builder2.setRoomId(remoteStreamKey.getRoomId());
                    builder2.setUid(remoteStreamKey.getUserId());
                    boolean z = true;
                    builder2.setHasVideo(true);
                    builder2.setHasAudio(false);
                    if (remoteStreamKey.getStreamIndex() != StreamIndex.STREAM_INDEX_SCREEN) {
                        z = false;
                    }
                    builder2.setScreen(z);
                    builder2.setVideoInfoList(Collections.singletonList(bdpRtcStreamVideoInfoBuild));
                    BdpRtcStreamInfo bdpRtcStreamInfoBuild = builder2.build();
                    Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
                    while (it.hasNext()) {
                        IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler = (IBdpRtcVideoEventHandler) it.next();
                        if (iBdpRtcVideoEventHandler != null) {
                            iBdpRtcVideoEventHandler.onFirstRemoteVideoFrameRendered(bdpRtcStreamInfoBuild);
                        }
                    }
                }
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void addVideoEventHandler(IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler) {
        if (!((CopyOnWriteArrayList) this.LIZIZ).contains(iBdpRtcVideoEventHandler)) {
            ((CopyOnWriteArrayList) this.LIZIZ).add(iBdpRtcVideoEventHandler);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final IBdpRtcRoom createRtcRoom(String str) {
        RTCRoom rTCRoomCreateRTCRoom;
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null && (rTCRoomCreateRTCRoom = rTCEngine.createRTCRoom(str)) != null) {
            return new C0P2F(rTCRoomCreateRTCRoom);
        }
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int setAnsMode(Integer num) {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.setAnsMode(AnsMode.fromId(num.intValue()));
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int setAudioScenario(Integer num) {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            return rTCEngine.setAudioScenario(AudioScenarioType.fromId(num.intValue()));
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int switchCamera(boolean z) {
        RTCEngine rTCEngine = this.LIZ;
        if (rTCEngine != null) {
            CameraId cameraId = CameraId.CAMERA_ID_FRONT;
            if (z) {
                cameraId = CameraId.CAMERA_ID_BACK;
            }
            return rTCEngine.switchCamera(cameraId);
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void startScreenCapture(Intent intent) {
        if (this.LIZ != null) {
            VideoEncoderConfig videoEncoderConfig = new VideoEncoderConfig();
            videoEncoderConfig.width = OpenOptimizeTakePhotoMaxW.OPTION_W;
            videoEncoderConfig.height = OpenOptimizeTakePhotoMaxH.OPTION_H;
            videoEncoderConfig.frameRate = 15;
            videoEncoderConfig.maxBitrate = 1600;
            this.LIZ.setScreenVideoEncoderConfig(videoEncoderConfig);
            this.LIZ.startScreenCapture(ScreenMediaType.SCREEN_MEDIA_TYPE_VIDEO_ONLY, intent);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void setLocalVideoCanvas(String str, TextureView textureView, Map<String, Object> map) {
        if (this.LIZ != null) {
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = textureView;
            videoCanvas.renderMode = 1;
            this.LIZ.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final int setVideoEncoderConfig(int i, int i2, int i3) {
        if (this.LIZ != null) {
            VideoEncoderConfig videoEncoderConfig = new VideoEncoderConfig();
            videoEncoderConfig.width = i;
            videoEncoderConfig.height = i2;
            videoEncoderConfig.frameRate = i3;
            videoEncoderConfig.maxBitrate = -1;
            return this.LIZ.setVideoEncoderConfig(videoEncoderConfig);
        }
        return -1000;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo
    public final void setRemoteVideoCanvas(String str, String str2, TextureView textureView, boolean z, Map<String, Object> map) {
        if (this.LIZ != null) {
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = textureView;
            videoCanvas.renderMode = 1;
            StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
            if (z) {
                streamIndex = StreamIndex.STREAM_INDEX_SCREEN;
                videoCanvas.renderMode = 2;
            }
            this.LIZ.setRemoteVideoCanvas(new RemoteStreamKey(str, str2, streamIndex), videoCanvas);
        }
    }
}
