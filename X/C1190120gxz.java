package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190120gxz extends AbstractC1190110gxy {
    public final C1189990gxm l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1190120gxz(Context context) {
        FragmentActivity fragmentActivity;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C1189990gxm c1189990gxmLIZ = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            c1189990gxmLIZ = C881040YaZ.LIZ(fragmentActivity);
        }
        this.l = c1189990gxmLIZ;
    }
}
