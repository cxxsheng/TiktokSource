package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0Qtm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689110Qtm extends LogicComponent<InterfaceC686260QpB> implements InterfaceC680210QfQ, InterfaceC686260QpB {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final FragmentActivity e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C689110Qtm.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C689110Qtm.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.c, (Scene) this.h.getValue(), "FilterSwipeIndicatorScene");
        TimonTransmit.android_view_View_postDelayed(this.a.getView(), new Runnable() { // from class: X.0Qtn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C694510R5y c694510R5ySw0;
                C689110Qtm c689110Qtm = this.a;
                C0R23 c0r23 = (C0R23) c689110Qtm.f.getValue(c689110Qtm, C689110Qtm.j[0]);
                if (c0r23 != null && (c694510R5ySw0 = c0r23.sw0()) != null) {
                    C689110Qtm c689110Qtm2 = this.a;
                    c694510R5ySw0.observe(c689110Qtm2, new AObjectS286S0100000_16(c689110Qtm2, 12));
                }
            }
        }, 100L);
    }

    public C689110Qtm(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.voj;
        this.d = z;
        this.e = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 45));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 46));
    }
}
