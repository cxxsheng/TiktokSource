package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750920TQx {
    public static final float LIZIZ(AwemeDraft awemeDraft) {
        int iLLIIL;
        int iLLIIJLIL;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LLIIL() > 0 && awemeDraft.LLIIJLIL() > 0) {
            iLLIIL = awemeDraft.LLIIL();
            iLLIIJLIL = awemeDraft.LLIIJLIL();
        } else {
            iLLIIL = OpenOptimizeTakePhotoMaxW.OPTION_W;
            iLLIIJLIL = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        return iLLIIL / iLLIIJLIL;
    }

    public static final C750940TQz LIZ(AwemeDraft awemeDraft) {
        Pair pair;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LLIIL() > 0 && awemeDraft.LLIIJLIL() > 0) {
            pair = new Pair(Integer.valueOf(awemeDraft.LLIIL()), Integer.valueOf(awemeDraft.LLIIJLIL()));
        } else {
            pair = new Pair(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
        }
        return new C750940TQz(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), LIZIZ(awemeDraft));
    }
}
