package X;

import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692160Qyh extends AbstractC692230Qyo {
    @Override // X.AbstractC692230Qyo
    public final LivePhotoState LIZ() {
        int i = C692060QyX.LIZ[this.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            return this.LIZ;
        }
        return LivePhotoState.END;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C692160Qyh(LivePhotoState originState) {
        super(originState);
        Intrinsics.checkNotNullParameter(originState, "originState");
    }
}
