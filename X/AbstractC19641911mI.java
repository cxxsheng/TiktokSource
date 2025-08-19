package X;

import X.AbstractC19641911mI;
import com.bytedance.android.gamecp.host_api.model.user.FollowParams;

/* renamed from: X.11mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19641911mI<T extends AbstractC19641911mI<T>> extends AbstractC19642011mJ<AbstractC19641911mI<T>> {
    public long LIZIZ;

    public abstract FollowParams LIZIZ();

    @Override // X.AbstractC19642011mJ
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public abstract FollowParams.Builder LIZ();

    public T setRoomId(long j) {
        this.LIZIZ = j;
        return LIZ();
    }
}
