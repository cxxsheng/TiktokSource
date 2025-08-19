package X;

import android.app.Activity;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355850DqW {
    public final InterfaceC355980Dqj LIZ;

    public C355850DqW(InterfaceC355980Dqj platformContainerDelegate) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        this.LIZ = platformContainerDelegate;
    }

    public final void LIZ(String str) {
        Activity containerContext = this.LIZ.getContainerContext();
        if (str == null) {
            str = "";
        }
        ECLiveHybridUtil.LIZLLL(containerContext, str, null, false, true);
    }
}
