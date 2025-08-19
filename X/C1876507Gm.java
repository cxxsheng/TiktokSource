package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.07Gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1876507Gm extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final MutableLiveData<ReplayUpdatePaidData> b;
    public final C951570alE c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1876507Gm.class, "paidCardLoadAction", "getPaidCardLoadAction()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public C1876507Gm() {
        MutableLiveData<ReplayUpdatePaidData> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.b = mutableLiveData;
        this.c = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
