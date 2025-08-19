package com.bytedance.android.ec.host.api.player;

/* loaded from: classes53.dex */
public interface IHostAudioMuteService {
    void addMuteStatusChangeListener(IHostMuteStatusChangeListener iHostMuteStatusChangeListener);

    boolean isGlobalMute();

    void removeMuteStatusChangeListener(IHostMuteStatusChangeListener iHostMuteStatusChangeListener);

    void setGlobalMuteExternal(boolean z);
}
