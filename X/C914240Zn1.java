package X;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914240Zn1 {
    @JvmStatic
    public static final InnerContextEntity LIZ(Activity activity, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        HashMap<String, String> mobParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        InnerContextEntity innerContextEntity = new InnerContextEntity(activity);
        innerContextEntity.LJII = C1152804Wd.LIZ(innerFloatExtra);
        if (innerFloatExtra != null) {
            mobParams = innerFloatExtra.getMobParams();
        } else {
            mobParams = null;
        }
        innerContextEntity.LJIIIIZZ = mobParams;
        innerContextEntity.LJFF = innerFloatExtra;
        return innerContextEntity;
    }

    @JvmStatic
    public static final InnerContextEntity LIZIZ(DialogFragment fragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        HashMap<String, String> mobParams;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InnerContextEntity innerContextEntity = new InnerContextEntity(fragment, frameLayout, innerFloatExtra);
        innerContextEntity.LJII = C1152804Wd.LIZ(innerFloatExtra);
        if (innerFloatExtra != null) {
            mobParams = innerFloatExtra.getMobParams();
        } else {
            mobParams = null;
        }
        innerContextEntity.LJIIIIZZ = mobParams;
        innerContextEntity.LJFF = innerFloatExtra;
        return innerContextEntity;
    }
}
