package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0ujT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1719280ujT extends LiveDataComponent<BaseChatPanelComponent.BaseChatLiveData> implements DI {
    public static final C1711340uWf k;
    public static final /* synthetic */ KProperty<Object>[] l;
    public final InjectionAware h;
    public final Fragment i;
    public final ReadOnlyProperty j;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final LifecycleOwner getLifeCycleOwner() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent
    public final AbstractC1719310ujW LJIJI() {
        return new BaseChatPanelComponent.BaseChatLiveData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.InterfaceC540820L2v
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivityRequireActivity = this.i.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.InterfaceC566740M4n
    public final Lifecycle getLifecycleCompat() {
        Lifecycle lifecycle = this.i.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uWf] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1719280ujT.class, "panelLogic", "getPanelLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
        k = new Object() { // from class: X.0uWf
        };
    }

    public void LJIJJ() {
        ((PanelApi) this.j.getValue(this, l[0])).addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ujU
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                ((LiveData) this.a.LJIJ().LIZIZ.getValue()).setValue(Integer.valueOf(i));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILLIIL(BaseImComponent parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = this;
        getLifecycleCompat().addObserver(this);
    }

    public C1719280ujT(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.h = injectionAware;
        this.i = (Fragment) injectionAware.get(Fragment.class, null);
        this.j = injectionAware.LJIIIZ(this, PanelApi.class, null);
        LJIILLIIL(this);
    }
}
