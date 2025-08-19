package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0fKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127470fKw {
    public static boolean LIZ(C1127460fKv now, List imageList) {
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        Iterator it = imageList.iterator();
        while (it.hasNext()) {
            if (LIZIZ(now, (C1127460fKv) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(C1127460fKv now, C1127460fKv image) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(image, "image");
        if (!Intrinsics.areEqual(image.LIZ, now.LIZ) || (((str = image.LIZIZ) != null && !StringsKt__StringsJVMKt.equals$default(str, now.LIZIZ, false, 2, null)) || ((str2 = image.LIZJ) != null && !StringsKt__StringsJVMKt.equals$default(str2, now.LIZJ, false, 2, null)))) {
            return false;
        }
        return true;
    }
}
