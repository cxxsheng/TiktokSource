package X;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683430Qkc extends UIRootComponent<InterfaceC682600QjH> implements InterfaceC682600QjH {
    public static final /* synthetic */ KProperty<Object>[] b;
    public ObjectContainer a;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int layoutId() {
        return R.layout.__res_0x7f0d1edf;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int viewId() {
        return R.id.vo4;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        open();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C683430Qkc.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        b = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.UIRootComponent
    public final void buildUIComponents() {
        InterfaceC681350QhG interfaceC681350QhG;
        Object service = ServiceManager.get().getService(InterfaceC683440Qkd.class);
        Intrinsics.checkNotNull(service);
        ((InterfaceC683440Qkd) service).LIZ(this);
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(getContainerGroupScene()).LJFF();
        Intrinsics.checkNotNull(objectContainerLJFF);
        this.a = objectContainerLJFF;
        Activity activityRequireActivity = getContainerGroupScene().requireActivity();
        if ((activityRequireActivity instanceof AbstractActivityC706820RhF) && activityRequireActivity != null) {
            ((AbstractActivityC706820RhF) activityRequireActivity).yc0();
        }
        ObjectContainer objectContainer = this.a;
        if (objectContainer != null && (interfaceC681350QhG = (InterfaceC681350QhG) objectContainer.LJIILIIL(null, InterfaceC681350QhG.class)) != null) {
            interfaceC681350QhG.Q51(true);
        }
        Log.INSTANCE.d("aigc_record", "show mask corners");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C683430Qkc(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        new MutableLiveData();
        C680170QfM.LIZ(getDiContainer(), ShortVideoContext.class);
    }
}
