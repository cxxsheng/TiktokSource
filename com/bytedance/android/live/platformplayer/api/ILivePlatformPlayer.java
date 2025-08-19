package com.bytedance.android.live.platformplayer.api;

import X.AbstractC904960ZVj;
import X.C1122604Kn;
import X.C903750ZQs;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;

/* loaded from: classes23.dex */
public interface ILivePlatformPlayer extends ILivePlatformPlayerProxy {
    void LJJLIIIJ();

    AbstractC904960ZVj LJJLIIIJILLIZJL();

    boolean LJJLIIIJJI(Context context, Bundle bundle);

    ILivePlayerClient LJJLIIIJJIZ(boolean z);

    void LJJLIIIJL();

    boolean LJJLIIIJLJLI();

    boolean LJJLIIIJLLLLLLLZ(EndReason.USER_CLOSE user_close);

    LivePlayerView LJJLIIJ(Context context, long j, boolean z, boolean z2, boolean z3, boolean z4);

    void LJJLIL(C1122604Kn c1122604Kn);

    boolean LJJLJ(String str, RoomSession roomSession);

    void LJJLJLI(Bundle bundle);

    boolean LJJLL(LiveMode liveMode, boolean z, boolean z2, boolean z3, boolean z4);

    void LJJZ(EndReason endReason, boolean z);

    boolean LJJZZI();

    boolean LJJZZIII(Context context);

    boolean LJL(Bundle bundle);

    void LJLI(Context context);

    C903750ZQs LJLIIIL();

    Context LJLIIL();

    LivePlayerView getLivePlayerView();

    void log(String str);

    @Override // com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy
    ILivePlayerClient player();

    long roomId();

    void setSession(AbstractC904960ZVj abstractC904960ZVj);

    public static final class DefaultImpls {
        public static /* synthetic */ void resetPlayer$default(ILivePlatformPlayer iLivePlatformPlayer, boolean z, boolean z2, EndReason endReason, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    endReason = null;
                }
                iLivePlatformPlayer.LJJZ(endReason, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetPlayer");
        }
    }
}
