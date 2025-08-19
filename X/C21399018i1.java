package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.ugc.timemanager.TimeManagerForceServerTime;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.18i1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21399018i1 {
    public static final /* synthetic */ KProperty[] LJIIIIZZ;
    public final ReadWriteProperty LIZ;
    public final ReadWriteProperty LIZIZ;
    public final C21399218i3 LIZJ;
    public final C21399118i2 LIZLLL;
    public boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final CopyOnWriteArrayList<InterfaceC21399418i5> LJII;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C21399018i1.class), "mTimeInterval", "getMTimeInterval()J");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C21399018i1.class), "mTravelInterval", "getMTravelInterval()J");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJIIIIZZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final long LIZ() {
        return ((Number) this.LIZ.getValue(this, LJIIIIZZ[0])).longValue();
    }

    public final long LIZIZ() {
        if (LIZ() <= 0) {
            return 0L;
        }
        C21399218i3 c21399218i3 = this.LIZJ;
        if (c21399218i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIStorageApi");
        }
        long jLIZIZ = c21399218i3.LIZIZ("last_server_time");
        long jElapsedRealtime = SystemClock.elapsedRealtime() + LIZ();
        if (jElapsedRealtime < jLIZIZ) {
            return 0L;
        }
        return jElapsedRealtime;
    }

    public C21399018i1(Context context) {
        Delegates delegates = Delegates.INSTANCE;
        ReadWriteProperty readWritePropertyNotNull = delegates.notNull();
        this.LIZ = readWritePropertyNotNull;
        ReadWriteProperty readWritePropertyNotNull2 = delegates.notNull();
        this.LIZIZ = readWritePropertyNotNull2;
        this.LJII = new CopyOnWriteArrayList<>();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
            C21399218i3 c21399218i3 = new C21399218i3(applicationContext);
            this.LIZJ = c21399218i3;
            long jLIZIZ = c21399218i3.LIZIZ("time_interval");
            KProperty<?>[] kPropertyArr = LJIIIIZZ;
            readWritePropertyNotNull.setValue(this, kPropertyArr[0], Long.valueOf(jLIZIZ));
            this.LIZLLL = new C21399118i2();
            this.LJFF = c21399218i3.LIZ();
            readWritePropertyNotNull2.setValue(this, kPropertyArr[1], Long.valueOf(c21399218i3.LIZIZ("local_test_travel_time") - System.currentTimeMillis()));
            TimeManagerForceServerTime.LIZJ.getClass();
            Lazy lazy = TimeManagerForceServerTime.LIZIZ;
            KProperty[] kPropertyArr2 = TimeManagerForceServerTime.LIZ;
            this.LJI = ((Boolean) lazy.getValue()).booleanValue();
            return;
        }
        throw new IllegalArgumentException("context is null while storage api is null");
    }
}
