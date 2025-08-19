package X;

import android.graphics.PointF;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729720Sd5 implements InterfaceC680210QfQ, InterfaceC739580Ssz {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC739580Ssz
    public final C689040Qtf<String> LIZ() {
        InterfaceC729730Sd6 interfaceC729730Sd6LIZIZ = LIZIZ();
        if (interfaceC729730Sd6LIZIZ != null) {
            return interfaceC729730Sd6LIZIZ.OB0();
        }
        return null;
    }

    public final InterfaceC729730Sd6 LIZIZ() {
        return (InterfaceC729730Sd6) this.b.getValue(this, c[0]);
    }

    @Override // X.InterfaceC739580Ssz
    public final InterfaceC739630St4 lf() {
        InterfaceC729730Sd6 interfaceC729730Sd6LIZIZ = LIZIZ();
        if (interfaceC729730Sd6LIZIZ != null) {
            return interfaceC729730Sd6LIZIZ.lf();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C729720Sd5.class, "shareToStoryApi", "getShareToStoryApi()Lcom/ss/android/ugc/aweme/tools/infini/forward/InfiniShareToStoryApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC739580Ssz
    public final void H0(InterfaceC1921570zzk performer) {
        Intrinsics.checkNotNullParameter(performer, "performer");
        InterfaceC729730Sd6 interfaceC729730Sd6LIZIZ = LIZIZ();
        if (interfaceC729730Sd6LIZIZ != null) {
            interfaceC729730Sd6LIZIZ.H0(performer);
        }
    }

    public C729720Sd5(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC729730Sd6.class);
    }

    @Override // X.InterfaceC739580Ssz
    public final PointF ec(PointF normalized) {
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        InterfaceC729730Sd6 interfaceC729730Sd6LIZIZ = LIZIZ();
        if (interfaceC729730Sd6LIZIZ != null) {
            return interfaceC729730Sd6LIZIZ.ec(normalized);
        }
        return null;
    }
}
