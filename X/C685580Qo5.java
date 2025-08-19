package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterLogicComponent;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685580Qo5 extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] q;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f2043m;
    public final ObjectContainer n;
    public final C680160QfL o;
    public final C680150QfK p;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f113083;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f082686;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f113083;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.FILTER_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return !this.f;
    }

    public final ShortVideoContext LJJJJ() {
        return (ShortVideoContext) this.p.getValue(this, q[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C685580Qo5.class, "filterRootApi", "getFilterRootApi()Lcom/bytedance/creativex/recorder/filter/api/root/FilterRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C685580Qo5.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        if (C685110QnK.LIZ) {
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        this.n.LJIILIIL(null, AwemeFilterLogicComponent.class);
        InterfaceC686840Qq7 interfaceC686840Qq7 = (InterfaceC686840Qq7) this.o.getValue(this, q[0]);
        if (interfaceC686840Qq7 != null) {
            interfaceC686840Qq7.Xb0();
        }
        VideoEditPageMobHelper.LJZ(LJJJJ(), "modify", null, 12);
        C677990Qbq.LIZLLL("filter_panel_show", LJJJJ(), new Pair[0]);
        CreativeMonitorExperiment.LJII("click_filter_entrance", new ALambdaS900S0100000_16(this, 957));
    }

    public C685580Qo5(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f2043m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC686840Qq7.class);
        this.p = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }
}
