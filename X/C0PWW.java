package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.config.KtvMidiSwitchDefaultStatusConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PWW, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWW extends C1627510sLS {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f1950t;
    public Integer k;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f1951m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Boolean> p;
    public final C951570alE q;
    public final C951570alE r;
    public final MutableLiveData<C0PV8> s;
    public final NextLiveData<Long> b = new NextLiveData<>();
    public final NextLiveData<Long> c = new NextLiveData<>();
    public final NextLiveData<Long> d = new NextLiveData<>();
    public final NextLiveData<Long> e = new NextLiveData<>();
    public final MutableLiveData<Long> f = new MutableLiveData<>();
    public final MutableLiveData<Long> g = new MutableLiveData<>();
    public final MutableLiveData<Long> h = new MutableLiveData<>();
    public List<Pair<Long, String>> i = new ArrayList();
    public final NextLiveData<Integer> j = new NextLiveData<>();
    public final MutableLiveData<List<Long>> l = new MutableLiveData<>();

    public final Long Zk1() {
        return this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0PWW.class, "showOrHideAdjustDialogEvent", "getShowOrHideAdjustDialogEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0PWW.class, "permitUser", "getPermitUser()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        f1950t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C0PWW() {
        boolean zBooleanValue;
        boolean z;
        boolean z2;
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        Boolean bool = Boolean.TRUE;
        nextLiveData.setValue(bool);
        this.f1951m = nextLiveData;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        PluginProperty<Boolean> pluginProperty = C0C07.LJJJ;
        if (!pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, bool);
            if (!C270760AcZ.LJIIIIZZ()) {
                PluginProperty<Boolean> pluginProperty2 = C0C07.LJJIZ;
                if (((KtvMidiSwitchDefaultStatusConfig) C668970Q5s.LLLLLZ.getValue(null, C668970Q5s.LIZ[202])).getAudienceStatus() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, boolValueOf);
            } else {
                PluginProperty<Boolean> pluginProperty3 = C0C07.LJJIZ;
                if (((KtvMidiSwitchDefaultStatusConfig) C668970Q5s.LLLLLZ.getValue(null, C668970Q5s.LIZ[202])).getAnchorStatus() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, boolValueOf2);
            }
            Boolean boolLIZ = C0C07.LJJIZ.LIZ();
            Intrinsics.checkNotNull(boolLIZ);
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            Boolean boolLIZ2 = C0C07.LJJIZ.LIZ();
            Intrinsics.checkNotNull(boolLIZ2);
            zBooleanValue = boolLIZ2.booleanValue();
        }
        mutableLiveData.setValue(Boolean.valueOf(zBooleanValue));
        this.n = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(Boolean.valueOf(C0C09.LIZ() == 1));
        this.o = mutableLiveData2;
        this.p = new MutableLiveData<>(Boolean.FALSE);
        this.q = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.r = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.s = new MutableLiveData<>();
    }
}
