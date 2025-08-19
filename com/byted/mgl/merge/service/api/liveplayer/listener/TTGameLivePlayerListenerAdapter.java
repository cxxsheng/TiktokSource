package com.byted.mgl.merge.service.api.liveplayer.listener;

import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TTGameLivePlayerListenerAdapter implements IGameTTLivePlayerListener {
    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onCompletion() {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onError(IGameTTLivePlayer.LiveError error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onFirstFrame(boolean z) {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onLivePlayerPrepared() {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onMonitorLog(JSONObject jSONObject) {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onPlayStateChanged(IGameTTLivePlayer.PlayerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onResolutionDegrade(String str) {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onSeiUpdate(String str) {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onStallEnd() {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onStallStart() {
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
    public void onVideoSizeChanged(int i, int i2) {
    }
}
