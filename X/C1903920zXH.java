package X;

import android.graphics.Bitmap;

/* renamed from: X.0zXH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903920zXH implements InterfaceC2348991GqU {
    public final Bitmap LIZ;

    @Override // X.InterfaceC2348991GqU
    public final void close() {
        this.LIZ.recycle();
    }

    @Override // X.InterfaceC2348991GqU
    public final Bitmap get() {
        if (isValid()) {
            return this.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC2348991GqU
    public final boolean isValid() {
        return !this.LIZ.isRecycled();
    }

    public C1903920zXH(Bitmap bitmap) {
        this.LIZ = bitmap;
    }
}
