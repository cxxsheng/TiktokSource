package X;

import com.ss.android.ugc.aweme.property.VideoQualityDowngradeChangelog;
import com.ss.android.ugc.aweme.property.VideoQualityDowngradeMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754690TcG {
    public static final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (VideoQualityDowngradeChangelog.LIZ()) {
            block.invoke();
        }
    }

    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (((Boolean) VideoQualityDowngradeMob.LIZ.getValue()).booleanValue()) {
            block.invoke();
        }
    }
}
