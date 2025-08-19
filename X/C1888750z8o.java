package X;

import android.graphics.Bitmap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imageutils.BitmapUtil;

/* renamed from: X.0z8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888750z8o {
    public int LIZ;
    public long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C1888890z92 LJ;

    public ResourceReleaser<Bitmap> getReleaser() {
        return this.LJ;
    }

    public synchronized int getCount() {
        return this.LIZ;
    }

    public synchronized int getMaxCount() {
        return this.LIZJ;
    }

    public synchronized int getMaxSize() {
        return this.LIZLLL;
    }

    public synchronized long getSize() {
        return this.LIZIZ;
    }

    public synchronized boolean increase(Bitmap bitmap) {
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        int i = this.LIZ;
        if (i < this.LIZJ) {
            long j = this.LIZIZ;
            long j2 = sizeInBytes;
            if (j + j2 <= this.LIZLLL) {
                this.LIZ = i + 1;
                this.LIZIZ = j + j2;
                return true;
            }
        }
        return false;
    }

    public synchronized void decrease(Bitmap bitmap) {
        boolean z;
        boolean z2;
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        if (this.LIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "No bitmaps registered.");
        long j = sizeInBytes;
        if (j <= this.LIZIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(sizeInBytes), Long.valueOf(this.LIZIZ));
        this.LIZIZ -= j;
        this.LIZ--;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0z92] */
    public C1888750z8o(int i, int i2) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(i2 > 0);
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = new ResourceReleaser<Bitmap>() { // from class: X.0z92
            @Override // com.facebook.common.references.ResourceReleaser
            public void release(Bitmap bitmap) {
                try {
                    this.a.decrease(bitmap);
                } finally {
                    bitmap.recycle();
                }
            }
        };
    }
}
