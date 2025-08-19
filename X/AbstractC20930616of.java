package X;

import com.bytedance.android.live.link.data.RevPkState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20930616of {
    public final String LIZ;

    public final String toString() {
        return this.LIZ;
    }

    public final RevPkState LIZ() {
        if (Intrinsics.areEqual(this, C20930916oi.LIZIZ)) {
            return RevPkState.DISABLE;
        }
        if (Intrinsics.areEqual(this, C20930816oh.LIZIZ)) {
            return RevPkState.PK;
        }
        if (Intrinsics.areEqual(this, C20931116ok.LIZIZ)) {
            return RevPkState.PENAL;
        }
        if (Intrinsics.areEqual(this, C20931016oj.LIZIZ)) {
            return RevPkState.FINISHED;
        }
        throw new NoWhenBranchMatchedException();
    }

    public AbstractC20930616of(String str) {
        this.LIZ = str;
    }
}
