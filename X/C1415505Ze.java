package X;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.05Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1415505Ze {
    public static final List<Animator> LIZ = new ArrayList();

    public static void LIZ(View view) {
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).cancel();
        }
        ((ArrayList) LIZ).clear();
        if (view != null) {
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setEnabled(true);
        }
    }
}
