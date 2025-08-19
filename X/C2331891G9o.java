package X;

import Y.AComparatorS72S0000000_19;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1G9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331891G9o {
    public static final C2331891G9o LIZ = new C2331891G9o();

    public final int LIZIZ(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return LIZ(this, bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), z, false, 8);
    }

    public static int LIZ(C2331891G9o c2331891G9o, Bitmap bitmap, Rect rect, boolean z, boolean z2, int i) {
        List arrayList;
        int i2;
        char c;
        float fAbs;
        char c2;
        float fAbs2;
        float f;
        InterfaceC2331941G9t[] interfaceC2331941G9tArr;
        int width;
        int i3;
        char c3 = 1;
        if ((i & 4) != 0) {
            z = true;
        }
        char c4 = 0;
        if ((i & 8) != 0) {
            z2 = false;
        }
        c2331891G9o.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rect, "rect");
        C2331901G9p c2331901G9p = new C2331901G9p(bitmap);
        ((ArrayList) c2331901G9p.LJ).clear();
        List<C2331921G9r> list = c2331901G9p.LIZIZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        if (c2331901G9p.LIZ != null) {
            if (c2331901G9p.LJFF == null) {
                c2331901G9p.LJFF = new Rect();
            }
            c2331901G9p.LJFF.set(0, 0, c2331901G9p.LIZ.getWidth(), c2331901G9p.LIZ.getHeight());
            if (!c2331901G9p.LJFF.intersect(i4, i5, i6, i7)) {
                Ensure.ensureNotReachHere(new IllegalArgumentException("The given region must intersect with the Bitmap's dimensions."));
            }
        }
        c2331901G9p.LIZJ = 15;
        float f2 = 300;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(bitmap.getWidth() * bitmap.getHeight(), (int) (f2 * RangesKt___RangesKt.coerceAtMost(bitmap.getWidth() / (bitmap.getHeight() * 1.0f), bitmap.getHeight() / (bitmap.getWidth() * 1.0f)) * f2));
        c2331901G9p.LIZLLL = iCoerceAtMost;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = c2331901G9p.LIZ;
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != null) {
            if (iCoerceAtMost > 0 && (width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight()) > (i3 = c2331901G9p.LIZLLL)) {
                double dSqrt = Math.sqrt(i3 / width);
                if (dSqrt > 0.0d) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (int) Math.ceil(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() * dSqrt), (int) Math.ceil(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() * dSqrt), false);
                }
            }
            Rect rect2 = c2331901G9p.LJFF;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != c2331901G9p.LIZ && rect2 != null) {
                double width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() / c2331901G9p.LIZ.getWidth();
                rect2.left = (int) Math.floor(rect2.left * width2);
                rect2.top = (int) Math.floor(rect2.top * width2);
                rect2.right = Math.min((int) Math.ceil(rect2.right * width2), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth());
                rect2.bottom = Math.min((int) Math.ceil(rect2.bottom * width2), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight());
            }
            int width3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight();
            int[] iArr = new int[width3 * height];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, iArr, 0, width3, 0, 0, width3, height);
            Rect rect3 = c2331901G9p.LJFF;
            if (rect3 != null) {
                int iWidth = rect3.width();
                int iHeight = c2331901G9p.LJFF.height();
                int[] iArr2 = new int[iWidth * iHeight];
                for (int i8 = 0; i8 < iHeight; i8++) {
                    Rect rect4 = c2331901G9p.LJFF;
                    System.arraycopy(iArr, ((rect4.top + i8) * width3) + rect4.left, iArr2, i8 * iWidth, iWidth);
                }
                iArr = iArr2;
            }
            int i9 = c2331901G9p.LIZJ;
            if (((ArrayList) c2331901G9p.LJ).isEmpty()) {
                interfaceC2331941G9tArr = null;
            } else {
                ArrayList arrayList2 = (ArrayList) c2331901G9p.LJ;
                interfaceC2331941G9tArr = (InterfaceC2331941G9t[]) arrayList2.toArray(new InterfaceC2331941G9t[arrayList2.size()]);
            }
            C2331991G9y c2331991G9y = new C2331991G9y(iArr, i9, interfaceC2331941G9tArr);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != c2331901G9p.LIZ) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
            }
            arrayList = c2331991G9y.LIZJ;
        } else {
            Ensure.ensureNotReachHere(new AssertionError());
            arrayList = new ArrayList();
        }
        List<C2331921G9r> list2 = c2331901G9p.LIZIZ;
        C2331911G9q c2331911G9q = new C2331911G9q(arrayList, list2);
        int size = ((ArrayList) list2).size();
        int i10 = 0;
        while (true) {
            char c5 = 2;
            if (i10 >= size) {
                break;
            }
            C2331921G9r c2331921G9r = c2331911G9q.LIZIZ.get(i10);
            int length = c2331921G9r.LIZJ.length;
            float f3 = 0.0f;
            for (int i11 = 0; i11 < length; i11++) {
                float f4 = c2331921G9r.LIZJ[i11];
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length2 = c2331921G9r.LIZJ.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    float[] fArr = c2331921G9r.LIZJ;
                    float f5 = fArr[i12];
                    if (f5 > 0.0f) {
                        fArr[i12] = f5 / f3;
                    }
                }
            }
            RenamedArrayMap renamedArrayMap = c2331911G9q.LIZJ;
            int size2 = c2331911G9q.LIZ.size();
            int i13 = 0;
            float f6 = 0.0f;
            C2331961G9v c2331961G9v = null;
            while (i13 < size2) {
                C2331961G9v c2331961G9v2 = c2331911G9q.LIZ.get(i13);
                float[] fArrLIZIZ = c2331961G9v2.LIZIZ();
                float f7 = fArrLIZIZ[c3];
                float[] fArr2 = c2331921G9r.LIZ;
                if (f7 >= fArr2[c4] && f7 <= fArr2[c5]) {
                    float f8 = fArrLIZIZ[c5];
                    float[] fArr3 = c2331921G9r.LIZIZ;
                    if (f8 >= fArr3[c4] && f8 <= fArr3[c5] && !c2331911G9q.LIZLLL.get(c2331961G9v2.LIZLLL)) {
                        float[] fArrLIZIZ2 = c2331961G9v2.LIZIZ();
                        C2331961G9v c2331961G9v3 = c2331911G9q.LJ;
                        if (c2331961G9v3 != null) {
                            i2 = c2331961G9v3.LJ;
                        } else {
                            i2 = 1;
                        }
                        float f9 = c2331921G9r.LIZJ[c4];
                        if (f9 > 0.0f) {
                            c = 1;
                            fAbs = (1.0f - Math.abs(fArrLIZIZ2[1] - c2331921G9r.LIZ[1])) * f9;
                        } else {
                            c = 1;
                            fAbs = 0.0f;
                        }
                        float f10 = c2331921G9r.LIZJ[c];
                        if (f10 > 0.0f) {
                            c2 = 2;
                            fAbs2 = f10 * (1.0f - Math.abs(fArrLIZIZ2[2] - c2331921G9r.LIZIZ[c]));
                        } else {
                            c2 = 2;
                            fAbs2 = 0.0f;
                        }
                        float f11 = c2331921G9r.LIZJ[c2];
                        if (f11 > 0.0f) {
                            f = f11 * (c2331961G9v2.LJ / i2);
                        } else {
                            f = 0.0f;
                        }
                        float f12 = fAbs + fAbs2 + f;
                        if (c2331961G9v == null || f12 > f6) {
                            f6 = f12;
                            c2331961G9v = c2331961G9v2;
                        }
                    }
                }
                i13++;
                c3 = 1;
                c4 = 0;
                c5 = 2;
            }
            if (c2331961G9v != null && c2331921G9r.LIZLLL) {
                c2331911G9q.LIZLLL.append(c2331961G9v.LIZLLL, true);
            }
            renamedArrayMap.put(c2331921G9r, c2331961G9v);
            i10++;
            c3 = 1;
            c4 = 0;
        }
        c2331911G9q.LIZLLL.clear();
        if (c2331911G9q.LJ == null) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        int[] iArr3 = new int[3];
        ArrayList arrayList3 = new ArrayList();
        List listUnmodifiableList = Collections.unmodifiableList(c2331911G9q.LIZ);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSwatches(...)");
        arrayList3.addAll(listUnmodifiableList);
        if (arrayList3.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS72S0000000_19(72));
        }
        float f13 = 0.0f;
        while (arrayList3.iterator().hasNext()) {
            f13 += ((C2331961G9v) r1.next()).LJ;
        }
        Iterator it = arrayList3.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            C2331961G9v c2331961G9v4 = (C2331961G9v) it.next();
            if (Math.abs(c2331961G9v4.LJ - r8.LJ) / (r8.LJ * 1.0f) < 0.1f || i14 / f13 < 0.65f) {
                int i15 = c2331961G9v4.LIZLLL;
                int i16 = iArr3[0];
                int i17 = c2331961G9v4.LJ;
                iArr3[0] = i16 + (((i15 >> 16) & 255) * i17);
                iArr3[1] = iArr3[1] + (((i15 >> 8) & 255) * i17);
                iArr3[2] = iArr3[2] + ((i15 & 255) * i17);
                i14 += i17;
            }
        }
        int[] iArr4 = {iArr3[0] / i14, iArr3[1] / i14, iArr3[2] / i14};
        if (z) {
            if (z2) {
                int i18 = 0;
                while (true) {
                    if (iArr4[i18] > 168) {
                        i18++;
                        if (i18 >= 3) {
                            ArraysKt___ArraysJvmKt.fill$default(iArr4, 168, 0, 0, 6, (Object) null);
                            break;
                        }
                    } else {
                        int i19 = 0;
                        while (true) {
                            if (iArr4[i19] >= 31) {
                                break;
                            }
                            i19++;
                            if (i19 >= 3) {
                                ArraysKt___ArraysJvmKt.fill$default(iArr4, 31, 0, 0, 6, (Object) null);
                                break;
                            }
                        }
                    }
                }
            } else {
                int i20 = 0;
                while (true) {
                    if (iArr4[i20] > 168) {
                        i20++;
                        if (i20 >= 3) {
                            break;
                        }
                    } else {
                        int i21 = 0;
                        while (iArr4[i21] < 31) {
                            i21++;
                            if (i21 < 3) {
                            }
                        }
                    }
                }
                ArraysKt___ArraysJvmKt.fill$default(iArr4, 31, 0, 0, 6, (Object) null);
            }
        }
        return Color.rgb(iArr4[0], iArr4[1], iArr4[2]);
    }
}
