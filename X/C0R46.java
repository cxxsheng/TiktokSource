package X;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R46, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0R46 implements C0R44, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C0R45 a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;

    @Override // X.C0R44
    public void LIZ() {
    }

    @Override // X.C0R44
    public final C0R45 getContext() {
        return this.a;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final AppCompatActivity LIZJ() {
        return (AppCompatActivity) this.c.getValue(this, h[0]);
    }

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.d.getValue(this, h[1]);
    }

    public final InterfaceC690730QwO LJ() {
        return (InterfaceC690730QwO) this.g.getValue(this, h[4]);
    }

    public final AwemeRecordControlComponent LJFF() {
        return (AwemeRecordControlComponent) this.e.getValue(this, h[2]);
    }

    public final ShortVideoContext LJI() {
        return (ShortVideoContext) this.f.getValue(this, h[3]);
    }

    public void LJII() {
        C0R45 c0r45 = this.a;
        C0R4D c0r4d = c0r45.LIZIZ;
        if (c0r4d != null) {
            c0r4d.LIZIZ(c0r45);
        }
    }

    @Override // X.C0R44
    public void onExit() {
        C0R45 c0r45 = this.a;
        C0R4D c0r4d = c0r45.LIZIZ;
        if (c0r4d != null) {
            c0r4d.LIZ(c0r45);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R46.class, "activity", "getActivity()Landroidx/appcompat/app/AppCompatActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0R46.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0R46.class, "recordControlApi", "getRecordControlApi()Lcom/ss/android/ugc/aweme/shortvideo/recordcontrol/AwemeRecordControlComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0R46.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0R46.class, "controlProgressRootComponent", "getControlProgressRootComponent()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C0R4D LJIIIIZZ(C0R4X event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return null;
    }

    public C0R4D LJIIJ(C0R4W event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return null;
    }

    public C0R4D LJIIJJI(C694010R4a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return null;
    }

    public C0R4D LJIIL(C0R4Y event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return null;
    }

    public C0R4D LJIILJJIL(C694030R4c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return null;
    }

    public C0R4D LJIILL(C694040R4d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return null;
    }

    public void LJIILLIIL(C0R4Z event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public C0R4D LJIIIZ(C0R4S event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.a.LIZIZ;
    }

    public C0R4D LJIILIIL(C0R4U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.a.LIZIZ;
    }

    public C0R46(C0R45 context, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = context;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, AppCompatActivity.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, AwemeRecordControlComponent.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
    }

    @Override // X.C0R44
    public final C0R4D LIZIZ(InterfaceC690810QwW event, Function1<? super C0R4D, Unit> transition) {
        C0R4D c0r4dLJIIIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (event instanceof C694030R4c) {
            c0r4dLJIIIZ = LJIILJJIL((C694030R4c) event);
        } else if (event instanceof C694040R4d) {
            c0r4dLJIIIZ = LJIILL((C694040R4d) event);
        } else if (event instanceof C694010R4a) {
            c0r4dLJIIIZ = LJIIJJI((C694010R4a) event);
        } else if (event instanceof C0R4W) {
            c0r4dLJIIIZ = LJIIJ((C0R4W) event);
        } else if (event instanceof C0R4Z) {
            LJIILLIIL((C0R4Z) event);
            c0r4dLJIIIZ = null;
        } else if (event instanceof C0R4Y) {
            c0r4dLJIIIZ = LJIIL((C0R4Y) event);
        } else if (event instanceof C0R4X) {
            c0r4dLJIIIZ = LJIIIIZZ((C0R4X) event);
        } else if (event instanceof C0R4U) {
            c0r4dLJIIIZ = LJIILIIL((C0R4U) event);
        } else if (event instanceof C0R4S) {
            c0r4dLJIIIZ = LJIIIZ((C0R4S) event);
        } else {
            c0r4dLJIIIZ = this.a.LIZIZ;
        }
        transition.invoke(c0r4dLJIIIZ);
        return c0r4dLJIIIZ;
    }
}
