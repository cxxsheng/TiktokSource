package X;

import android.graphics.Rect;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1750406mZ {
    public final boolean LIZ;
    public final Rect LIZIZ;

    public C1750406mZ() {
        this(PaidSceneEnum.PAID_ROOM, false, null);
    }

    public C1750406mZ(PaidSceneEnum paidScene, boolean z, Rect rect) {
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        this.LIZ = z;
        this.LIZIZ = rect;
    }
}
