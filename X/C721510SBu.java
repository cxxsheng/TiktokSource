package X;

import Y.AObjectS155S0100000_17;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721510SBu implements InterfaceC736620SoD, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC736620SoD
    public final void LIZIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InfiniWindowsPreviewApi LIZJ() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C721510SBu.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC736620SoD
    public final C711610Roy f9() {
        Rect rectK20 = LIZJ().k20();
        C736770SoS c736770SoS = (C736770SoS) LIZJ().f9().getValue();
        if (c736770SoS != null) {
            return LIZLLL(c736770SoS, rectK20.width(), rectK20.height());
        }
        return null;
    }

    public C721510SBu(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // X.InterfaceC736620SoD
    public final void LIZ(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZJ().f9().observe(owner, new C865603Jr(new ALambdaS490S0200000_17(this, (C721510SBu) observer, (Observer<C711610Roy>) 371)));
    }

    public final C711610Roy LIZLLL(C736770SoS c736770SoS, int i, int i2) {
        return new C711610Roy(c736770SoS.LIZIZ, c736770SoS.LIZJ, LIZJ().k20().width(), LIZJ().k20().height(), c736770SoS.LIZLLL, i, i2, c736770SoS.LJ);
    }
}
