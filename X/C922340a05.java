package X;

import android.animation.Animator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922340a05 {
    public static final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().alpha(0.0f).setDuration(200L).setStartDelay(0L).setListener(new C922320a03(view)).start();
    }

    public static final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTranslationY(UnitUtils.dp2px(15.0d));
        view.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(290L).setListener(new C922320a03(view)).start();
    }

    public static final String LIZLLL(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(" : ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static final void LIZ(SmartImageView smartImageView, Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        smartImageView.animate().alpha(1.0f).setDuration(200L).setStartDelay(0L).setListener(listener).start();
    }

    public static final void LIZJ(SmartImageView smartImageView, Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        smartImageView.animate().alpha(0.0f).setDuration(200L).setStartDelay(0L).setListener(listener).start();
    }
}
