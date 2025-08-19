package X;

import android.animation.Animator;
import android.view.View;
import com.ss.android.ugc.aweme.im.abtest.IMSendErrorIconStyleBugfixSetting;
import com.ss.android.ugc.exview.ImImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;

/* renamed from: X.08IT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08IT {
    public static final Collection<View> LIZ;
    public static Animator LIZIZ;

    static {
        Collection<View> arrayList;
        if (((Boolean) IMSendErrorIconStyleBugfixSetting.LIZ.getValue()).booleanValue()) {
            arrayList = new LinkedHashSet<>();
        } else {
            arrayList = new ArrayList<>();
        }
        LIZ = arrayList;
    }

    public static void LIZ(ImImageView imImageView) {
        if (imImageView == null) {
            return;
        }
        Collection<View> collection = LIZ;
        collection.remove(imImageView);
        imImageView.setRotation(0.0f);
        if (collection.isEmpty()) {
            Animator animator = LIZIZ;
            if (animator != null) {
                animator.cancel();
            }
            LIZIZ = null;
        }
    }
}
