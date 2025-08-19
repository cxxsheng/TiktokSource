package X;

import Y.AObjectS59S1100000_16;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.0QvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690120QvP implements ByteXGenericLifecycleObserver {
    public final InterfaceC690130QvQ a;
    public final InterfaceC527130Kf6 b;
    public final IMediaController c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZ() {
        if (!this.d) {
            this.d = true;
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            InterfaceC527130Kf6 interfaceC527130Kf6 = this.b;
            ((C0KYC) interfaceC527130Kf6).LIZIZ = compressFormat;
            String strLIZIZ = interfaceC527130Kf6.LIZIZ();
            this.c.LJJIJLIJ(strLIZIZ, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, true, Bitmap.CompressFormat.JPEG, new AObjectS59S1100000_16(this, strLIZIZ, 5), true, -1);
        }
    }

    public C690120QvP(IMediaController iMediaController, InterfaceC690130QvQ interfaceC690130QvQ, C0KYC c0kyc) {
        this.c = iMediaController;
        this.a = interfaceC690130QvQ;
        this.b = c0kyc;
    }
}
