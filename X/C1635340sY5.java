package X;

import android.view.View;
import com.bytedance.android.livesdk.gift.platform.business.normal.anim.compat.ObjectAnimatorCompat;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635340sY5 {
    public static ObjectAnimatorCompat LIZ(View view, String method, float f, float f2) {
        Intrinsics.checkNotNullParameter(method, "method");
        ObjectAnimatorCompat objectAnimatorCompat = new ObjectAnimatorCompat();
        objectAnimatorCompat.setTarget(view);
        ((ArrayList) objectAnimatorCompat.b).add(method);
        objectAnimatorCompat.d = f;
        objectAnimatorCompat.e = f2;
        return objectAnimatorCompat;
    }
}
