package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340300DFp implements IECPlayerHostService {
    public static final C340300DFp LIZIZ = new C340300DFp();
    public final /* synthetic */ IECPlayerHostService LIZ;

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

    public C340300DFp() {
        IECPlayerHostService iECHostPlayerService;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        this.LIZ = (iEShoppingHostService == null || (iECHostPlayerService = iEShoppingHostService.getIECHostPlayerService()) == null) ? new IECPlayerHostService() { // from class: X.0DGT
            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void interceptVideoPlay(boolean z, String eventType, String owner, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(owner, "owner");
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void interruptResumePlayerOnResume(boolean z, Context context) {
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final boolean isPlaying() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void pauseVideoPlaying() {
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void pauseVideoPlaying(View view) {
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final boolean playerPlaying() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final boolean playerViewPlaying() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final boolean poolPlayerPlaying() {
                return false;
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void recoverAudio() {
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void recoverVideo() {
            }

            @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
            public final void tryPlayCurrentAweme() {
            }
        } : iECHostPlayerService;
    }
}
