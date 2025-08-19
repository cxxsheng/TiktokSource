package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DW2, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DW2 {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return 1.0f;
        }
        return f;
    }

    public static void LIZIZ(AnimatorSet animatorSet, View view, FragmentActivity fragmentActivity, Aweme aweme, KeepSurfaceTextureView keepSurfaceTextureView) {
        boolean zBooleanValue;
        float fLJ;
        float f;
        float screenWidth;
        float fLJIIJJI;
        float screenWidth2;
        float f2;
        float f3;
        float f4;
        float f5;
        MediumVideoRelatedParams mediumVideoRelatedParamsLJI;
        Boolean boolValueOf;
        Intent intent = fragmentActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        RelatedVideoEnterParams relatedVideoEnterParamsLIZ = C0XIT.LIZ(intent);
        if (relatedVideoEnterParamsLIZ != null && (mediumVideoRelatedParamsLJI = relatedVideoEnterParamsLIZ.LJI()) != null && (boolValueOf = Boolean.valueOf(mediumVideoRelatedParamsLJI.LIZIZ())) != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zLJIIIZ = C1DW1.LJIIIZ(aweme);
        float fLIZIZ = C1DW1.LIZIZ(fragmentActivity, aweme);
        AhaUtil.Companion.getClass();
        int screenWidth3 = UIUtils.getScreenWidth(fragmentActivity);
        float screenWidth4 = UIUtils.getScreenWidth(fragmentActivity) / C1DW1.LJ(aweme);
        if (!zLJIIIZ) {
            if (zBooleanValue) {
                screenWidth2 = Math.min(fLIZIZ, UIUtils.getScreenWidth(fragmentActivity) / C1DW1.LJIIJJI(aweme));
            } else {
                screenWidth2 = UIUtils.getScreenWidth(fragmentActivity) / C1DW1.LJIIJJI(aweme);
            }
            fLJ = C1DW1.LJIIJJI(aweme) * screenWidth2;
        } else {
            if (zBooleanValue) {
                if (screenWidth4 >= fLIZIZ) {
                    fLJ = C1DW1.LJ(aweme) * fLIZIZ;
                } else {
                    fLJ = screenWidth3;
                }
                f = fLJ / screenWidth3;
                screenWidth = UIUtils.getScreenWidth(fragmentActivity);
                fLJIIJJI = C1DW1.LJIIJJI(aweme);
            } else {
                if (C1DW1.LJIIIIZZ(fragmentActivity, aweme) >= fLIZIZ) {
                    fLJ = screenWidth3;
                } else {
                    fLJ = C1DW1.LJ(aweme) * fLIZIZ;
                }
                f = fLJ / screenWidth3;
                screenWidth = UIUtils.getScreenWidth(fragmentActivity);
                fLJIIJJI = C1DW1.LJIIJJI(aweme);
            }
            screenWidth2 = f * (screenWidth / fLJIIJJI);
        }
        float fLIZ = LIZ(fLJ / keepSurfaceTextureView.getMeasuredWidth());
        float fLIZ2 = LIZ(screenWidth2 / keepSurfaceTextureView.getMeasuredHeight());
        float screenWidth5 = (UIUtils.getScreenWidth(fragmentActivity) / 2) - (fLJ / 2);
        if (C1DW1.LJIIIZ(aweme)) {
            FakeHorizontalStruct fakeHorizontalStruct = aweme.fakeHorizontalInfo;
            if (fakeHorizontalStruct != null) {
                f5 = (float) fakeHorizontalStruct.top;
            } else {
                f5 = 0.0f;
            }
            f2 = (-f5) * screenWidth2;
        } else {
            f2 = 0.0f;
        }
        if (zLJIIIZ) {
            if (screenWidth4 < fLIZIZ) {
                f3 = fLIZIZ - screenWidth4;
                f4 = (f3 / 2.0f) + f2;
            }
            f4 = f2;
        } else {
            if (screenWidth2 < fLIZIZ) {
                f3 = fLIZIZ - screenWidth2;
                f4 = (f3 / 2.0f) + f2;
            }
            f4 = f2;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "scaleX", keepSurfaceTextureView.getScaleX(), fLIZ));
        arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "scaleY", keepSurfaceTextureView.getScaleY(), fLIZ2));
        arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "translationX", keepSurfaceTextureView.getTranslationX(), screenWidth5));
        arrayList.add(ObjectAnimator.ofFloat(keepSurfaceTextureView, "translationY", keepSurfaceTextureView.getTranslationY(), f4));
        arrayList.add(ObjectAnimator.ofFloat(view, "scaleY", 1.0f, fLIZ2));
        arrayList.add(ObjectAnimator.ofFloat(view, "translationY", 0.0f, f2));
        animatorSet.playTogether(arrayList);
    }
}
