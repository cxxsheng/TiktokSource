package X;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.LocusId;
import android.os.Bundle;
import android.view.Display;

/* renamed from: X.1CLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232991CLe {
    public static Display LIZ(ContextWrapper contextWrapper) {
        return contextWrapper.getDisplay();
    }

    public static void LIZIZ(Activity activity, C443310HJu c443310HJu, Bundle bundle) {
        LocusId locusId;
        if (c443310HJu == null) {
            locusId = null;
        } else {
            locusId = c443310HJu.LIZIZ;
        }
        activity.setLocusContext(locusId, bundle);
    }
}
