package X;

import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692100Qyb extends AbstractC692230Qyo {
    @Override // X.AbstractC692230Qyo
    public final LivePhotoState LIZ() {
        int i = C691990QyQ.LIZ[this.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return this.LIZ;
                        }
                        return LivePhotoState.END;
                    }
                    return LivePhotoState.NORMAL_SHOOT;
                }
                return LivePhotoState.INFINI_JUMP_NEXT;
            }
            return LivePhotoState.GO_NEXT_PAGE;
        }
        return LivePhotoState.WAITING_PHOTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C692100Qyb(LivePhotoState originState) {
        super(originState);
        Intrinsics.checkNotNullParameter(originState, "originState");
    }
}
