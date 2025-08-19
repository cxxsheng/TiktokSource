package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.scene.Scene;

/* renamed from: X.0QOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673870QOo {
    public static C0QNB LIZ(Activity activity, Scene scene) {
        FragmentActivity fragmentActivity;
        C0QNB c0qnb;
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        if (scene != null && (c0qnb = (C0QNB) C0R63.LIZLLL(scene, fragmentActivity, null).get(C0QNB.class)) != null) {
            return c0qnb;
        }
        return (C0QNB) ViewModelProviders.of(fragmentActivity).get(C0QNB.class);
    }
}
