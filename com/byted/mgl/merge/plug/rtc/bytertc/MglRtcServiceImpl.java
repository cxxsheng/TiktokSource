package com.byted.mgl.merge.plug.rtc.bytertc;

import android.content.Context;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.rtc.IMglRtcEngine;
import com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler;
import com.byted.mgl.merge.service.api.rtc.IMglRtcService;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.ConnectionState;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MglRtcServiceImpl implements IMglRtcService {
    public final MglRtcServiceImpl$internalHandler$1 internalHandler = new IRTCEngineEventHandler() { // from class: com.byted.mgl.merge.plug.rtc.bytertc.MglRtcServiceImpl$internalHandler$1
        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onError(int i) {
            IMglRtcEventHandler iMglRtcEventHandler = this.this$0.mglEventHandler;
            if (iMglRtcEventHandler != null) {
                iMglRtcEventHandler.onError(i);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onWarning(int i) {
            IMglRtcEventHandler iMglRtcEventHandler = this.this$0.mglEventHandler;
            if (iMglRtcEventHandler != null) {
                iMglRtcEventHandler.onWarning(i);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onFirstLocalAudioFrame(StreamIndex streamIndex) {
            int iValue;
            IMglRtcEventHandler iMglRtcEventHandler = this.this$0.mglEventHandler;
            if (iMglRtcEventHandler != null) {
                if (streamIndex != null) {
                    iValue = streamIndex.value();
                } else {
                    iValue = 0;
                }
                iMglRtcEventHandler.onFirstLocalAudioFrame(iValue);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
            String str;
            int iValue;
            IMglRtcEventHandler iMglRtcEventHandler = this.this$0.mglEventHandler;
            if (iMglRtcEventHandler != null) {
                if (remoteStreamKey != null) {
                    str = remoteStreamKey.userId;
                    StreamIndex streamIndex = remoteStreamKey.streamIndex;
                    if (streamIndex != null) {
                        iValue = streamIndex.value();
                    }
                    iMglRtcEventHandler.onFirstRemoteAudioFrame(str, iValue);
                }
                str = null;
                iValue = 0;
                iMglRtcEventHandler.onFirstRemoteAudioFrame(str, iValue);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
            if (localAudioPropertiesInfoArr != null) {
                MglRtcServiceImpl mglRtcServiceImpl = this.this$0;
                for (LocalAudioPropertiesInfo localAudioPropertiesInfo : localAudioPropertiesInfoArr) {
                    IMglRtcEventHandler iMglRtcEventHandler = mglRtcServiceImpl.mglEventHandler;
                    if (iMglRtcEventHandler != null) {
                        iMglRtcEventHandler.onAudioVolumeIndication(null, localAudioPropertiesInfo.audioPropertiesInfo.linearVolume, localAudioPropertiesInfoArr.length);
                    }
                }
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onLogReport(String str, JSONObject jSONObject) {
            BdpAppMonitor.log(null, str, jSONObject);
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onUserStartAudioCapture(String str, String str2) {
            IMglRtcEventHandler iMglRtcEventHandler = this.this$0.mglEventHandler;
            if (iMglRtcEventHandler != null) {
                iMglRtcEventHandler.onUserEnableLocalAudio(str2, true);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onUserStopAudioCapture(String str, String str2) {
            IMglRtcEventHandler iMglRtcEventHandler = this.this$0.mglEventHandler;
            if (iMglRtcEventHandler != null) {
                iMglRtcEventHandler.onUserEnableLocalAudio(str2, false);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
            if (remoteAudioPropertiesInfoArr != null) {
                MglRtcServiceImpl mglRtcServiceImpl = this.this$0;
                for (RemoteAudioPropertiesInfo remoteAudioPropertiesInfo : remoteAudioPropertiesInfoArr) {
                    IMglRtcEventHandler iMglRtcEventHandler = mglRtcServiceImpl.mglEventHandler;
                    if (iMglRtcEventHandler != null) {
                        iMglRtcEventHandler.onAudioVolumeIndication(remoteAudioPropertiesInfo.streamKey.userId, remoteAudioPropertiesInfo.audioPropertiesInfo.linearVolume, remoteAudioPropertiesInfoArr.length);
                    }
                }
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
        public void onConnectionStateChanged(int i, int i2) {
            IMglRtcEventHandler iMglRtcEventHandler;
            if (i == ConnectionState.CONNECTION_STATE_LOST.getValue()) {
                IMglRtcEventHandler iMglRtcEventHandler2 = this.this$0.mglEventHandler;
                if (iMglRtcEventHandler2 != null) {
                    iMglRtcEventHandler2.onConnectionLost();
                    return;
                }
                return;
            }
            if (i != ConnectionState.CONNECTION_STATE_DISCONNECTED.getValue() || (iMglRtcEventHandler = this.this$0.mglEventHandler) == null) {
                return;
            }
            iMglRtcEventHandler.onConnectionInterrupted();
        }
    };
    public IMglRtcEventHandler mglEventHandler;
    public IMglRtcEngine mglRtcEngine;

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcService
    public boolean isFeatureSupport() {
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcService
    public IMglRtcEngine createRtcEngine(Context mContext, String appId, IMglRtcEventHandler handler, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(handler, "handler");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc.audio_mode_strategy", new JSONObject("{\"Default\":1,\"ChatRoom\":1,\"GameStreaming\":1,\"Chorus\":1}"));
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = mContext;
        engineConfig.appID = appId;
        engineConfig.parameters = jSONObject;
        RTCEngine rTCEngineCreateRTCEngine = RTCEngine.createRTCEngine(engineConfig, this.internalHandler);
        if (!TextUtils.isEmpty(str)) {
            rTCEngineCreateRTCEngine.setBusinessId(str);
        }
        MglRtcEngineWrapper mglRtcEngineWrapper = new MglRtcEngineWrapper(rTCEngineCreateRTCEngine, handler);
        this.mglRtcEngine = mglRtcEngineWrapper;
        this.mglEventHandler = handler;
        return mglRtcEngineWrapper;
    }
}
