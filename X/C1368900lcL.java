package X;

import android.app.Activity;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelViewModel;
import com.bytedance.creativex.recorder.filter.panel.RecordFilterPanelScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterViewAndBoxCombiner;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0lcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1368900lcL extends UiComponent<FilterPanelViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts g;
    public final ObjectContainer h;
    public final int i;
    public final String j;
    public final InterfaceC1366800lYx k;
    public final InterfaceC1369000lcV l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3280m;
    public boolean n;
    public final Lazy o;
    public final Function1<Lifecycle, FilterPanelViewModel> p;
    public final C1368890lcK q;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final boolean u0() {
        return this.f3280m;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, FilterPanelViewModel> x0() {
        return this.p;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1368900lcL.class, "context", "getContext()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        RecordFilterPanelScene recordFilterPanelScene = (RecordFilterPanelScene) this.o.getValue();
        if (recordFilterPanelScene.j) {
            FilterViewAndBoxCombiner filterViewAndBoxCombiner = recordFilterPanelScene.i;
            if (filterViewAndBoxCombiner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("combiner");
                filterViewAndBoxCombiner = null;
            }
            filterViewAndBoxCombiner.LIZ();
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.n) {
            this.g.add(this.i, (Scene) this.o.getValue(), "RecordFilterPanelScene");
            this.n = true;
        }
        RecordFilterPanelScene recordFilterPanelScene = (RecordFilterPanelScene) this.o.getValue();
        recordFilterPanelScene.getClass();
        new ALambdaS913S0100000_29(recordFilterPanelScene, 50).invoke(recordFilterPanelScene.f7487m.getValue());
        if (recordFilterPanelScene.n) {
            C1476405jT.LIZ.LIZ();
        }
    }

    public final C0R72 D0() {
        MutableLiveData mutableLiveDataSZ0;
        List<C0R72> list;
        c0r72 = null;
        Object objLJII = this.h.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R23 c0r23 = (C0R23) ((InterfaceC419010GOi) objLJII).B41(C0R23.class);
        if (c0r23 != null && (mutableLiveDataSZ0 = c0r23.SZ0()) != null && (list = (List) mutableLiveDataSZ0.getValue()) != null) {
            for (C0R72 c0r72 : list) {
                if (Intrinsics.areEqual(c0r72.LIZ, this.j)) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return c0r72;
    }

    public /* synthetic */ C1368900lcL(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer, Function1 function1) {
        this(abstractC2274651Dts, objectContainer, "build_in", null, null, false, function1);
    }

    public C1368900lcL(AbstractC2274651Dts parentScene, ObjectContainer diContainer, String filterSourceName, InterfaceC1366800lYx interfaceC1366800lYx, InterfaceC1369000lcV interfaceC1369000lcV, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(filterSourceName, "filterSourceName");
        this.g = parentScene;
        this.h = diContainer;
        this.i = R.id.voj;
        this.j = filterSourceName;
        this.k = interfaceC1366800lYx;
        this.l = interfaceC1369000lcV;
        this.f3280m = z;
        C680170QfM.LIZ(diContainer, Activity.class);
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 64));
        this.p = new ALambdaS913S0100000_29(this, 41);
        C1368890lcK c1368890lcK = new C1368890lcK(0);
        this.q = c1368890lcK;
        if (function1 != null) {
            function1.invoke(c1368890lcK);
        }
    }
}
