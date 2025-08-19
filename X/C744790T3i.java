package X;

import android.view.View;
import com.ss.android.ugc.aweme.shortvideo.preview.ArrowLocation;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744790T3i {
    public static C716280RwV LIZ(C744800T3j c744800T3j) {
        DuxPopoverPrompt.ArrowLocation arrowLocation;
        C716280RwV c716280RwV = null;
        if (c744800T3j != null && c744800T3j.LIZ != null) {
            View view = c744800T3j.LIZ;
            Intrinsics.checkNotNull(view);
            int i = c744800T3j.LIZIZ;
            ArrowLocation arrowLocation2 = c744800T3j.LIZJ;
            Intrinsics.checkNotNullParameter(arrowLocation2, "arrowLocation");
            DuxPopoverPrompt.ArrowLocation[] arrowLocationArrValues = DuxPopoverPrompt.ArrowLocation.values();
            int length = arrowLocationArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    arrowLocation = arrowLocationArrValues[i2];
                    if (arrowLocation.toString() == arrowLocation2.toString()) {
                        break;
                    }
                    i2++;
                } else {
                    arrowLocation = DuxPopoverPrompt.ArrowLocation.LEFT;
                    break;
                }
            }
            c716280RwV = new C716280RwV(view, i, arrowLocation);
        }
        return c716280RwV;
    }
}
