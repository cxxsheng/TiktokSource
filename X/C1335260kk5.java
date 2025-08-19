package X;

import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0kk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335260kk5 {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public TrendsDetailNetworkState LIZ;
    public final Function0 LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1335260kk5.class, "awemeListEmpty", "getAwemeListEmpty()Z", 0);
        Reflection.property1(propertyReference1Impl);
        LIZJ = new KProperty[]{propertyReference1Impl};
    }

    public final boolean LIZ() {
        return ((Boolean) C1074800dxz.LIZJ(this.LIZIZ, LIZJ[0])).booleanValue();
    }

    public C1335260kk5(Function0<Boolean> awemeListEmpty) {
        Intrinsics.checkNotNullParameter(awemeListEmpty, "awemeListEmpty");
        this.LIZ = TrendsDetailNetworkState.Initial;
        this.LIZIZ = awemeListEmpty;
    }
}
