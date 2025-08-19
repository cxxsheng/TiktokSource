package X;

import com.bytedance.android.anya.MVIState;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17ZH, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZH extends MVIState<C17ZH> {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17ZH.class, "effectPath", "getEffectPath()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17ZH.class, "effectInformation", "getEffectInformation()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        LIZJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C17ZH() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LIZJ;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(MapsKt__MapsKt.emptyMap(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
    }
}
