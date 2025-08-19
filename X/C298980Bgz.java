package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298980Bgz {
    public final LifecycleOwner LIZ;
    public boolean LIZIZ;
    public C298990Bh0 LIZJ;

    public C298980Bgz(LifecycleOwner liveCycleOwner) {
        Intrinsics.checkNotNullParameter(liveCycleOwner, "liveCycleOwner");
        this.LIZ = liveCycleOwner;
    }

    public final void LIZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLivePlayer, isMute: ");
        sb.append(z);
        sb.append(", source: ");
        sb.append(str);
        sb.append(", isLivePlayerMuteByGuestLink: ");
        sb.append(this.LIZIZ);
        ALogger.i("LiveRoomAudioManger", StringBuilderCache.release(sb));
        if (this.LIZJ == null) {
            this.LIZJ = new C298990Bh0(this.LIZ);
        }
        if (z) {
            C298990Bh0 c298990Bh0 = this.LIZJ;
            if (c298990Bh0 != null) {
                ILivePlayerClient iLivePlayerClientLIZ = c298990Bh0.LIZ();
                if (iLivePlayerClientLIZ != null && iLivePlayerClientLIZ.isMute()) {
                    return;
                }
                ALogger.i("LiveRoomAudioManger", "muteLivePlayer true");
                this.LIZIZ = true;
                C298990Bh0 c298990Bh02 = this.LIZJ;
                if (c298990Bh02 == null) {
                    return;
                }
                c298990Bh02.LIZIZ(true);
                return;
            }
            return;
        }
        if (!this.LIZIZ) {
            return;
        }
        ALogger.i("LiveRoomAudioManger", "muteLivePlayer false");
        this.LIZIZ = false;
        C298990Bh0 c298990Bh03 = this.LIZJ;
        if (c298990Bh03 == null) {
            return;
        }
        c298990Bh03.LIZIZ(false);
    }
}
