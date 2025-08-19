package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423870Gcw {
    public static final void LIZ(Function0<Unit> experimentBlock) {
        Intrinsics.checkNotNullParameter(experimentBlock, "experimentBlock");
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            experimentBlock.invoke();
        }
    }

    public static final int LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static final Drawable LIZLLL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable;
    }

    public static final void LIZIZ(Function0<Unit> doOnLight, Function0<Unit> doOnDark, boolean z) {
        Intrinsics.checkNotNullParameter(doOnLight, "doOnLight");
        Intrinsics.checkNotNullParameter(doOnDark, "doOnDark");
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            if (TiktokSkinHelper.isNightMode()) {
                doOnDark.invoke();
                return;
            } else {
                doOnLight.invoke();
                return;
            }
        }
        if (!z) {
            return;
        }
        doOnDark.invoke();
    }
}
