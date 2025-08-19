package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323180kQb implements IPlayerManager.PlayHost {
    public long a;

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final C1ISL LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final /* synthetic */ boolean LLLLIILLL(String str) {
        return IPlayerManager.PlayHost.CC.$default$useSurfaceView(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final /* synthetic */ InterfaceC20065613Wh LLLLIL() {
        return IPlayerManager.PlayHost.CC.$default$getAudioProcessorListener(this);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final Long LLLLIIL() {
        return Long.valueOf(this.a);
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final List<Surface> LLLLIILL() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.video.IPlayerManager.PlayHost
    public final boolean LLLLIIIILLL() {
        if (this.a > 0) {
            return true;
        }
        return false;
    }
}
