package X;

import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import java.util.TimeZone;

/* renamed from: X.0ae3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947120ae3 implements InterfaceC947400aeV {
    public final boolean LIZ;

    @Override // X.InterfaceC947400aeV
    public final boolean isPad() {
        return this.LIZ;
    }

    @Override // X.InterfaceC947400aeV
    public final double getScreenWidth() {
        return C1621630sBy.LJJIJ(ScreenUtils.getScreenWidth());
    }

    public C947120ae3() {
        TimeZone.getDefault().getRawOffset();
        this.LIZ = PadConfigUtils.LIZJ();
        C1621630sBy.LJJIJ(ScreenUtils.getScreenWidth());
    }
}
