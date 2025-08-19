package X;

import Y.AObjectS165S0100000_28;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailProvicer;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BasicInfoWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0kb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329640kb1 extends CommonWidget {
    public final List<InterfaceC1329650kb2> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f3200m;

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        Iterator<InterfaceC1329650kb2> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    public C1329640kb1() {
        super(0);
        ArrayList arrayList = new ArrayList();
        InterfaceC1329650kb2 interfaceC1329650kb2CreateCommerceHeaderDelegate = ChallengeDetailProvicer.instance.createCommerceHeaderDelegate();
        Intrinsics.checkNotNullExpressionValue(interfaceC1329650kb2CreateCommerceHeaderDelegate, "createCommerceHeaderDelegate(...)");
        arrayList.add(interfaceC1329650kb2CreateCommerceHeaderDelegate);
        this.l = arrayList;
        this.f3200m = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC
    public final void LJIJ(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        AbstractC1330370kcC abstractC1330370kcC;
        AbstractC1330370kcC next;
        WidgetManager widgetManagerLJIIZILJ = LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(widgetManagerLJIIZILJ, "getWidgetManager(...)");
        Field declaredField = WidgetManager.class.getDeclaredField("widgets");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(widgetManagerLJIIZILJ);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.arch.widgets.base.Widget>");
        Iterator it = ((List) obj).iterator();
        while (true) {
            abstractC1330370kcC = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getClass(), BasicInfoWidget.class)) {
                    break;
                }
            } else {
                next = 0;
                break;
            }
        }
        if (next instanceof AbstractC1330370kcC) {
            abstractC1330370kcC = next;
        }
        BasicInfoWidget basicInfoWidget = (BasicInfoWidget) abstractC1330370kcC;
        if (basicInfoWidget == null) {
            return;
        }
        MediatorLiveData mediatorLiveDataLIZJ = C282360AvH.LIZJ(LJIJI().p);
        MutableLiveData<Unit> target = basicInfoWidget.p;
        Intrinsics.checkNotNullParameter(mediatorLiveDataLIZJ, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        mediatorLiveData.addSource(mediatorLiveDataLIZJ, new C284630Ayw(new ALambdaS227S0300000_4(booleanRef, (Ref.BooleanRef) mediatorLiveData, (MediatorLiveData<Object>) objectRef, (Ref.ObjectRef<Object>) 13)));
        mediatorLiveData.addSource(target, new C284630Ayw(new ALambdaS227S0300000_4(booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<Object>) mediatorLiveData, (MediatorLiveData<Object>) 14)));
        mediatorLiveData.observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 26));
    }
}
