package X;

import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307980BvV extends AbstractC307990BvW {
    @Override // X.AbstractC307990BvW
    public final void LIZ() {
        this.LIZ.lambda$put$1("dynamic_biz_state", new LinkedHashMap());
    }

    public final boolean LIZIZ() {
        C307970BvU c307970BvU = this.LIZIZ;
        if (c307970BvU != null) {
            return Intrinsics.areEqual(c307970BvU.LIZ("is_danmu_game_on"), Boolean.TRUE);
        }
        return false;
    }

    public final boolean LIZJ() {
        C307970BvU c307970BvU = this.LIZIZ;
        if (c307970BvU != null) {
            return Intrinsics.areEqual(c307970BvU.LIZ("is_mic_seat_fold"), Boolean.TRUE);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C307980BvV(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }
}
