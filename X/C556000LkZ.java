package X;

import android.graphics.Bitmap;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.avatar.DuxAvatarQueueShape;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0LkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556000LkZ {
    public final DuxAvatar.AvatarSize LIZ;
    public final DuxAvatarQueueShape LIZIZ;
    public final ArrayList<Bitmap> LIZJ;
    public final int LIZLLL;

    public C556000LkZ() {
        this(null, null, 0, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C556000LkZ) {
            return CheckNpe.checkEqual(((C556000LkZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuxAvatarInParam:%s,%s,%s,%s", LIZ());
    }

    public C556000LkZ(DuxAvatar.AvatarSize avatarSize, ArrayList avatarBitmapQueue, int i, int i2) {
        DuxAvatarQueueShape shape;
        avatarSize = (i2 & 1) != 0 ? DuxAvatar.AvatarSize.DP_16 : avatarSize;
        if ((i2 & 2) != 0) {
            shape = DuxAvatarQueueShape.Queue;
        } else {
            shape = null;
        }
        avatarBitmapQueue = (i2 & 4) != 0 ? new ArrayList() : avatarBitmapQueue;
        i = (i2 & 8) != 0 ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : i;
        Intrinsics.checkNotNullParameter(avatarSize, "avatarSize");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(avatarBitmapQueue, "avatarBitmapQueue");
        this.LIZ = avatarSize;
        this.LIZIZ = shape;
        this.LIZJ = avatarBitmapQueue;
        this.LIZLLL = i;
    }
}
