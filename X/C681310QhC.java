package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681310QhC extends LogicComponent<InterfaceC681350QhG> implements InterfaceC681350QhG, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C681310QhC c;
    public final C680150QfK d;
    public final C692300Qyv<Boolean> e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681310QhC.class, "planCUiApi", "getPlanCUiApi()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AVPerformance.a.step("av_video_record_init", "RecordMaskComponent#onCreateStart");
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        C692300Qyv<Boolean> c692300Qyv = this.e;
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = f;
        abstractC2274651Dts.add(R.id.vo4, new C677240Qad(c692300Qyv, ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).yH(), ((InterfaceC684500QmL) this.d.getValue(this, kPropertyArr[0])).rw()), "RecordMaskScene");
    }

    @Override // X.InterfaceC681350QhG
    public final void Q51(boolean z) {
        this.e.LJFF(Boolean.valueOf(z));
    }

    public C681310QhC(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.e = new C692300Qyv<>(Boolean.TRUE);
    }
}
