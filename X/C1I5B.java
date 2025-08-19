package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;

/* renamed from: X.1I5B, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I5B implements InterfaceC1389740m9x {
    public final /* synthetic */ IPhotoProcessService.IPhotoServiceListener LIZ = null;
    public final /* synthetic */ PhotoContext LIZIZ;

    public C1I5B(PhotoContext photoContext) {
        this.LIZIZ = photoContext;
    }

    @Override // X.InterfaceC1389740m9x
    public final void onFinish(Bitmap bitmap) {
        if (bitmap == null) {
            IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener = this.LIZ;
            if (iPhotoServiceListener != null) {
                iPhotoServiceListener.onSaved(-1, null);
                return;
            }
            return;
        }
        C1301720jrz.LIZJ(new C1I59(this, bitmap));
    }
}
