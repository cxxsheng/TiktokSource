package X;

import android.graphics.Bitmap;
import androidx.core.graphics.ColorUtils;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.experiment.ProfileBannerCalDownsamplingWidth;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FU5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FU5 {
    public int LIZLLL;
    public final C0FU4 LIZ = new C0FU4(this);
    public final List<C0FU4> LIZIZ = new ArrayList();
    public int LIZJ = 8;
    public final C0FU4[] LJ = new C0FU4[8];

    public final void LIZ(C0FU4 c0fu4) {
        if (c0fu4.f) {
            List<C0FU4> list = this.LIZIZ;
            C0FU4 c0fu42 = new C0FU4(this);
            c0fu42.a = c0fu4.a;
            c0fu42.b = c0fu4.b;
            c0fu42.c = c0fu4.c;
            c0fu42.d = c0fu4.d;
            ((ArrayList) list).add(c0fu42);
            return;
        }
        Iterator it = ArraysKt___ArraysKt.filterNotNull(c0fu4.e).iterator();
        while (it.hasNext()) {
            LIZ((C0FU4) it.next());
        }
    }

    public final void LIZIZ(int i, int i2, Bitmap bitmap) {
        int iIntValue;
        C0FU4 c0fu4;
        int i3;
        int i4;
        int i5;
        List<C0FU4> listFilterNotNull;
        Bitmap bitmap2 = bitmap;
        Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
        this.LIZJ = i;
        Lazy lazy = ProfileBannerCalDownsamplingWidth.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            iIntValue = ((Number) lazy.getValue()).intValue();
        } else {
            iIntValue = 100;
        }
        float fMax = iIntValue / Math.max(bitmap2.getWidth(), bitmap2.getHeight());
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scaleBitmap, 原大小 = (");
        sb.append(bitmap2.getWidth());
        sb.append(" * ");
        sb.append(bitmap2.getHeight());
        sb.append("), 缩放比例 = ");
        sb.append(fMax);
        sb.append(", 缩放后大小: (");
        sb.append(bitmap2.getWidth() * fMax);
        sb.append(" * ");
        sb.append(bitmap2.getHeight() * fMax);
        sb.append(')');
        log.d("OctreeTree", StringBuilderCache.release(sb));
        int i6 = 0;
        if (fMax >= 0.0f) {
            bitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, (int) Math.ceil(bitmap2.getWidth() * fMax), (int) Math.ceil(bitmap2.getHeight() * fMax), false);
            Intrinsics.checkNotNullExpressionValue(bitmap2, "createScaledBitmap(...)");
        }
        int width = bitmap2.getWidth();
        for (int i7 = 0; i7 < width; i7++) {
            int height = bitmap2.getHeight();
            for (int i8 = 0; i8 < height; i8++) {
                int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap2, i7, i8);
                if (Intrinsics.areEqual(this.LIZ.LIZIZ((iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel >> 16) & 255, (iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel >> 8) & 255, iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel & 255, i6), Boolean.TRUE)) {
                    while (this.LIZLLL > i2) {
                        int i9 = this.LIZJ - 1;
                        while (true) {
                            if (i9 > 0) {
                                if (this.LJ[i9] != null) {
                                    break;
                                } else {
                                    i9--;
                                }
                            } else if (i9 < 0) {
                            }
                        }
                        C0FU4[] c0fu4Arr = this.LJ;
                        C0FU4 c0fu42 = c0fu4Arr[i9];
                        if (c0fu42 != null) {
                            c0fu4 = c0fu42.g;
                        } else {
                            c0fu4 = null;
                        }
                        c0fu4Arr[i9] = c0fu4;
                        if (c0fu42 != null) {
                            C0FU4[] c0fu4Arr2 = c0fu42.e;
                            if (c0fu4Arr2 != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(c0fu4Arr2)) != null) {
                                i3 = 0;
                                i4 = 0;
                                i5 = 0;
                                i6 = 0;
                                for (C0FU4 c0fu43 : listFilterNotNull) {
                                    i4 += c0fu43.a;
                                    i5 += c0fu43.b;
                                    i6 += c0fu43.c;
                                    i3 += c0fu43.d;
                                    this.LIZLLL--;
                                }
                            } else {
                                i3 = 0;
                                i4 = 0;
                                i5 = 0;
                                if (c0fu42 != null) {
                                }
                            }
                            c0fu42.f = true;
                            c0fu42.a = i4;
                            c0fu42.b = i5;
                            c0fu42.c = i6;
                            c0fu42.d = i3;
                        }
                        this.LIZLLL++;
                        i6 = 0;
                    }
                }
            }
        }
        LIZ(this.LIZ);
        List<C0FU4> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C0FU4 c0fu44 = (C0FU4) it.next();
            float[] fArr = new float[3];
            int i10 = c0fu44.a;
            int i11 = c0fu44.d;
            int i12 = i10 / i11;
            int i13 = c0fu44.b / i11;
            int i14 = c0fu44.c / i11;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RGB = (");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(", ");
            sb2.append(i14);
            sb2.append(')');
            String strRelease = StringBuilderCache.release(sb2);
            ColorUtils.RGBToHSL(i12, i13, i14, fArr);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("HSL = (");
            sb3.append(fArr[0]);
            sb3.append(", ");
            sb3.append(fArr[1]);
            sb3.append(", ");
            sb3.append(fArr[2]);
            sb3.append(')');
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('[');
            sb4.append(strRelease);
            sb4.append(", ");
            sb4.append(strRelease2);
            sb4.append(", count = ");
            sb4.append(c0fu44.d);
            sb4.append(']');
            arrayList.add(StringBuilderCache.release(sb4));
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        Log log2 = Log.INSTANCE;
        StringBuilder sb5 = new StringBuilder("count总计：");
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        int i15 = 0;
        while (it2.hasNext()) {
            i15 += ((C0FU4) it2.next()).d;
        }
        sb5.append(i15);
        sb5.append(",聚类的结果 = ");
        sb5.append(strJoinToString$default);
        log2.d("OctreeTree", sb5.toString());
    }
}
