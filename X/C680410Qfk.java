package X;

import android.view.View;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Qfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680410Qfk {
    public static Scene LIZ(View view) {
        while (view != null) {
            Scene scene = (Scene) view.getTag(R.id.cvw);
            if (scene != null) {
                return scene;
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }
}
