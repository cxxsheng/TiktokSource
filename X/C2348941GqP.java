package X;

import com.lynx.canvas.KryptonLoaderService;

/* renamed from: X.1GqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2348941GqP {
    public KryptonLoaderService.DataResolver LIZ;
    public KryptonLoaderService.StreamDelegate LIZIZ;

    public final void LIZ(String str) {
        KryptonLoaderService.StreamDelegate streamDelegate = this.LIZIZ;
        if (streamDelegate != null) {
            streamDelegate.onError(str);
            return;
        }
        KryptonLoaderService.DataResolver dataResolver = this.LIZ;
        if (dataResolver == null) {
            return;
        }
        dataResolver.reject(str);
    }

    public final void LIZIZ(byte[] bArr) {
        KryptonLoaderService.StreamDelegate streamDelegate = this.LIZIZ;
        if (streamDelegate != null) {
            streamDelegate.onStart(bArr.length);
            this.LIZIZ.onData(bArr, 0, bArr.length);
            this.LIZIZ.onEnd();
        } else {
            KryptonLoaderService.DataResolver dataResolver = this.LIZ;
            if (dataResolver == null) {
                return;
            }
            dataResolver.resolve(bArr, 0, bArr.length);
        }
    }
}
