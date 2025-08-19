package X;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199430hD0 {
    public View LIZ;
    public final Animation LIZIZ;
    public final Animation LIZJ;

    public C1199430hD0(Context context, C1199590hDG c1199590hDG) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c1199590hDG;
        this.LIZIZ = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f0104a1);
        this.LIZJ = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f0104a2);
    }
}
