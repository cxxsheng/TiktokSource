package X;

import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SBA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RoundedCornerMaskView maskView, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        float fMin = Math.min(i2, C706770RhA.LJIIIZ(maskView.getContext()));
        float f = 0.09f * fMin;
        int i4 = (int) (fMin / 0.75f);
        maskView.LIZ(f, i + ((i3 - i4) / 2), i4);
    }
}
