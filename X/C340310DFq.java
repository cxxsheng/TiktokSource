package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340310DFq implements IECPlayerHostService {
    public static final C340310DFq LIZIZ = new C340310DFq();
    public final /* synthetic */ IECPlayerHostService LIZ = C2399551Ipq.LIZIZ.getIECHostPlayerService();

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void interceptVideoPlay(boolean z, String eventType, String owner, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ.interceptVideoPlay(z, eventType, owner, fragmentActivity, z2, z3, str);
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void interruptResumePlayerOnResume(boolean z, Context context) {
        this.LIZ.interruptResumePlayerOnResume(z, context);
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void pauseVideoPlaying() {
        this.LIZ.pauseVideoPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void pauseVideoPlaying(View view) {
        this.LIZ.pauseVideoPlaying(view);
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean playerPlaying() {
        return this.LIZ.playerPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean playerViewPlaying() {
        return this.LIZ.playerViewPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean poolPlayerPlaying() {
        return this.LIZ.poolPlayerPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void recoverAudio() {
        this.LIZ.recoverAudio();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void recoverVideo() {
        this.LIZ.recoverVideo();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void tryPlayCurrentAweme() {
        this.LIZ.tryPlayCurrentAweme();
    }
}
