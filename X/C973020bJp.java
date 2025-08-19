package X;

import android.graphics.Bitmap;

/* renamed from: X.0bJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973020bJp implements InterfaceC973030bJq {
    public final /* synthetic */ C973010bJo LIZ;

    public C973020bJp(C973010bJo c973010bJo) {
        this.LIZ = c973010bJo;
    }

    @Override // X.InterfaceC973030bJq
    public final void LIZ(Bitmap bitmap, String str) {
        if (str == null) {
            return;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            this.LIZ.LJFF.put(str, bitmap);
        }
        sendEmptyMessage(1000);
    }
}
