package X;

import com.bytedance.android.live.link.data.RevPkResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20962916ts {
    public final RevPkResult LIZ() {
        if (Intrinsics.areEqual(this, C20963516ty.LIZ)) {
            return RevPkResult.UNFINISHED;
        }
        if (Intrinsics.areEqual(this, C20963316tw.LIZ)) {
            return RevPkResult.LEFT_WON;
        }
        if (Intrinsics.areEqual(this, C20963416tx.LIZ)) {
            return RevPkResult.RIGHT_WON;
        }
        if (Intrinsics.areEqual(this, C20963216tv.LIZ)) {
            return RevPkResult.EVEN;
        }
        throw new NoWhenBranchMatchedException();
    }
}
