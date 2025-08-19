package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.arch.mvvm.MutableProperty;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21158617kL<T> {
    public final MutableProperty<T> LIZ;

    public C21158617kL(C21158517kK c21158517kK, PropertyOwner target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        C21148117ie.LIZ(target.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21158517kK, 206), 428)), c21158517kK.LJIIIZ.b);
    }
}
