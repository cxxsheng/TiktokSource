package X;

import android.view.MotionEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.RecordListenerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R1D, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1D implements C0R4O, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R1D.class, "controlProgressApiComponent", "getControlProgressApiComponent()Lcom/ss/android/ugc/gamora/recorder/progress/ControlProgressApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0R4O
    public final C0R00 Ie() {
        C0R1F c0r1f = (C0R1F) this.b.getValue(this, c[0]);
        if (c0r1f != null) {
            return c0r1f.Ie();
        }
        return null;
    }

    @Override // X.C0R4O
    public final void LIZ() {
        RecordListenerImpl recordListenerImplUN0;
        C0R1F c0r1f = (C0R1F) this.b.getValue(this, c[0]);
        if (c0r1f != null && (recordListenerImplUN0 = c0r1f.UN0()) != null) {
            recordListenerImplUN0.b.setVisibility(8);
            Function0<Unit> function0 = recordListenerImplUN0.j;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public C0R1D(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0R1F.class);
    }

    @Override // X.C0R4O
    public final boolean LIZIZ(MotionEvent event) {
        C0R00 c0r00Ie;
        Intrinsics.checkNotNullParameter(event, "event");
        C0R1F c0r1f = (C0R1F) this.b.getValue(this, c[0]);
        if (c0r1f == null || (c0r00Ie = c0r1f.Ie()) == null) {
            return false;
        }
        return c0r00Ie.onTouchEvent(event);
    }
}
