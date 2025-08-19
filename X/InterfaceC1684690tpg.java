package X;

import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;

/* renamed from: X.0tpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1684690tpg extends OnUIPlayListener {
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPausePlay(String str);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPlayCompleted(String str);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPlayProgressChange(String str, long j, long j2);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onResumePlay(String str);
}
