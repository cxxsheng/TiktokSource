package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.collection.RenamedLruCache;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804430wwo {
    public final InterfaceC1804450wwq LIZ;
    public final C1804460wwr LIZIZ;

    public C1804430wwo() {
        this(0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wwr] */
    public C1804430wwo(int i) {
        final InterfaceC1804450wwq interfaceC1804450wwq = new InterfaceC1804450wwq() { // from class: X.0wds
            public final Set<SoftReference<Bitmap>> LIZ;
            public final HashSet<Bitmap.Config> LIZIZ;

            {
                Set<SoftReference<Bitmap>> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
                this.LIZ = setSynchronizedSet;
                HashSet<Bitmap.Config> hashSet = new HashSet<>();
                hashSet.add(Bitmap.Config.ALPHA_8);
                hashSet.add(Bitmap.Config.RGB_565);
                hashSet.add(Bitmap.Config.ARGB_4444);
                hashSet.add(Bitmap.Config.ARGB_8888);
                this.LIZIZ = hashSet;
            }

            @Override // X.InterfaceC1804450wwq
            public final void LIZIZ(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                if (bitmap.isMutable() && this.LIZIZ.contains(bitmap.getConfig())) {
                    this.LIZ.add(new SoftReference<>(bitmap));
                } else {
                    bitmap.recycle();
                }
            }

            @Override // X.InterfaceC1804450wwq
            public final Bitmap LIZ(int i2, int i3, BitmapFactory.Options options) {
                boolean z;
                Intrinsics.checkNotNullParameter(options, "options");
                Set<SoftReference<Bitmap>> set = this.LIZ;
                if (!(!set.isEmpty())) {
                    set = null;
                }
                if (set != null) {
                    synchronized (set) {
                        Iterator<SoftReference<Bitmap>> it = set.iterator();
                        while (it.hasNext()) {
                            Bitmap bitmap = it.next().get();
                            if (bitmap != null) {
                                if (bitmap.isMutable()) {
                                    int i4 = options.inSampleSize;
                                    int i5 = 2;
                                    if (i4 > 0) {
                                        int i6 = (options.outWidth / i4) * (options.outHeight / i4);
                                        Bitmap.Config config = bitmap.getConfig();
                                        Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
                                        int i7 = C1792700wdt.LIZ[config.ordinal()];
                                        if (i7 != 1) {
                                            if (i7 != 2 && i7 != 3) {
                                                i5 = 1;
                                            }
                                        } else {
                                            i5 = 4;
                                        }
                                        if (i6 * i5 <= bitmap.getAllocationByteCount()) {
                                            z = true;
                                        }
                                        z = false;
                                    } else {
                                        int i8 = i2 * i3;
                                        Bitmap.Config config2 = bitmap.getConfig();
                                        Intrinsics.checkNotNullExpressionValue(config2, "getConfig(...)");
                                        int i9 = C1792700wdt.LIZ[config2.ordinal()];
                                        if (i9 != 1) {
                                            if (i9 != 2 && i9 != 3) {
                                                i5 = 1;
                                            }
                                        } else {
                                            i5 = 4;
                                        }
                                        if (i8 * i5 <= bitmap.getAllocationByteCount()) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        it.remove();
                                        return bitmap;
                                    }
                                } else {
                                    it.remove();
                                }
                            }
                        }
                    }
                }
                return null;
            }
        };
        this.LIZ = interfaceC1804450wwq;
        final int i2 = 16;
        this.LIZIZ = new RenamedLruCache<String, SoftReference<Bitmap>>(i2, interfaceC1804450wwq) { // from class: X.0wwr
            public final InterfaceC1804450wwq LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC1804450wwq, "reusePool");
                this.LIZ = interfaceC1804450wwq;
            }

            @Override // androidx.collection.RenamedLruCache
            public final void entryRemoved(boolean z, String key, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
                SoftReference<Bitmap> oldValue = softReference;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                Bitmap bitmap = oldValue.get();
                if (bitmap != null) {
                    this.LIZ.LIZIZ(bitmap);
                }
            }
        };
    }
}
