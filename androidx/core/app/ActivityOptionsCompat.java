package androidx.core.app;

import X.C1EAO;
import X.C1EAP;
import X.C1EAQ;
import X.C1EAR;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.util.Pair;

/* loaded from: classes46.dex */
public class ActivityOptionsCompat {
    public Bundle toBundle() {
        return null;
    }

    public static ActivityOptionsCompat makeSceneTransitionAnimation(Activity activity, Pair<View, String>... pairArr) {
        android.util.Pair[] pairArr2;
        if (pairArr != null) {
            pairArr2 = new android.util.Pair[pairArr.length];
            for (int i = 0; i < pairArr.length; i++) {
                Pair<View, String> pair = pairArr[i];
                pairArr2[i] = android.util.Pair.create(pair.first, pair.second);
            }
        } else {
            pairArr2 = null;
        }
        return new C1EAQ(C1EAO.LIZIZ(activity, pairArr2));
    }

    public static C1EAQ LIZ(View view, int i, int i2) {
        return new C1EAQ(C1EAR.LIZIZ(view, 0, 0, i, i2));
    }

    public static C1EAQ LIZIZ(int i, int i2, Context context) {
        return new C1EAQ(C1EAP.LIZ(context, i, i2));
    }

    public static ActivityOptionsCompat makeSceneTransitionAnimation(Activity activity, View view, String str) {
        return new C1EAQ(C1EAO.LIZ(activity, view, str));
    }

    public static C1EAQ LIZJ(View view, int i, int i2, int i3, int i4) {
        return new C1EAQ(C1EAP.LIZIZ(view, i, i2, i3, i4));
    }
}
