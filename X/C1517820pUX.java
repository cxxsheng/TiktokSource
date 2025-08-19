package X;

import android.app.Activity;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pUX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517820pUX extends BaseBulletActivityDelegate {
    public Function0<Boolean> a;

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final boolean shouldInterceptBackPressedEvent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Function0<Boolean> function0 = this.a;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }
}
