package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095830eVu {
    public static Pair<Integer, Integer> LIZ(InterfaceC1095800eVr interfaceC1095800eVr, float f) {
        Intrinsics.checkNotNullParameter(interfaceC1095800eVr, "this");
        return new Pair<>(Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H), Integer.valueOf((int) (OpenOptimizeTakePhotoMaxH.OPTION_H / f)));
    }

    public static void LIZIZ(InterfaceC1095800eVr interfaceC1095800eVr, String[] strArr, String[] strArr2) {
        Intrinsics.checkNotNullParameter(interfaceC1095800eVr, "this");
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            String str = strArr[i2];
            i2++;
            TransmitHandler transmitHandler = C1098040eZT.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initWithCanvas: videoPaths: ");
            sb.append(str);
            sb.append(" exist: ");
            sb.append(C1122590fD4.LIZIZ(str));
            C1098040eZT.LJI(StringBuilderCache.release(sb));
        }
        if (strArr2 != null) {
            int length2 = strArr2.length;
            while (i < length2) {
                String str2 = strArr2[i];
                i++;
                TransmitHandler transmitHandler2 = C1098040eZT.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initWithCanvas: audioPaths: ");
                sb2.append(str2);
                sb2.append(" exist: ");
                sb2.append(C1122590fD4.LIZIZ(str2));
                C1098040eZT.LJI(StringBuilderCache.release(sb2));
            }
        }
    }
}
