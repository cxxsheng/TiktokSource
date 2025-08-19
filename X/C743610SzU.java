package X;

import Y.AObjectS287S0100000_17;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743610SzU extends UiComponent<RecordFlashMobStickerViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, RecordFlashMobStickerViewModel> f2267m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, RecordFlashMobStickerViewModel> x0() {
        return this.f2267m;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.l.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        this.h.show((Scene) this.l.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC684500QmL) this.j.getValue(this, n[0])).rw().observe(this, new AObjectS287S0100000_17(this, 10));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C743610SzU.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C743610SzU.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C743610SzU(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.von;
        this.j = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.k = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 114));
        this.f2267m = new ALambdaS901S0100000_17(this, 79);
    }
}
