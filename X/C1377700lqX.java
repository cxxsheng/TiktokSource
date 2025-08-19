package X;

import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377700lqX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new LinearInterpolator());
        animationSet.setFillAfter(false);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 10.0f, 1, 0.5f, 1, 0.5f);
        long j = 100;
        rotateAnimation.setDuration(j);
        animationSet.addAnimation(rotateAnimation);
        RotateAnimation rotateAnimation2 = new RotateAnimation(10.0f, -20.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation2.setStartOffset(j);
        rotateAnimation2.setDuration(j);
        animationSet.addAnimation(rotateAnimation2);
        RotateAnimation rotateAnimation3 = new RotateAnimation(-20.0f, 20.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation3.setStartOffset(CameraPositionSearchWaitTime.DEFAULT);
        rotateAnimation3.setDuration(j);
        animationSet.addAnimation(rotateAnimation3);
        RotateAnimation rotateAnimation4 = new RotateAnimation(20.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation4.setStartOffset(300);
        rotateAnimation4.setDuration(j);
        animationSet.addAnimation(rotateAnimation4);
        imageView.startAnimation(animationSet);
    }
}
