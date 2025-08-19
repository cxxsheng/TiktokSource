package X;

import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;

/* renamed from: X.0z2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884960z2h implements ImageOriginListener {
    public int LIZ = 1;

    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
    public final void onImageLoaded(String str, int i, boolean z) {
        this.LIZ = i;
    }
}
