package X;

import Y.AObjectS160S0100000_22;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import java.lang.ref.WeakReference;

/* renamed from: X.0Zap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906680Zap {
    public final WeakReference<LivePlayerClient> LIZ;
    public int LIZIZ;
    public IRoomEventHub LIZJ;
    public final C0ZZK LIZLLL = (C0ZZK) LivePlayerService.INSTANCE.getConfig(C0ZZK.class);
    public final AObjectS160S0100000_22 LJ = new AObjectS160S0100000_22(this, 155);
    public final AObjectS160S0100000_22 LJFF = new AObjectS160S0100000_22(this, 154);

    public C906680Zap(LivePlayerClient livePlayerClient) {
        this.LIZ = new WeakReference<>(livePlayerClient);
    }
}
