package X;

import android.content.Context;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690850Qwa extends LogicComponent<InterfaceC691150Qx4> implements InterfaceC691150Qx4, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C685530Qo0 c;
    public final C690890Qwe d;
    public final C688160QsF e;
    public final C688880QtP f;
    public final C694510R5y<Boolean> g;
    public final C690850Qwa h;
    public final C694510R5y i;

    @Override // X.InterfaceC691150Qx4
    public final C694510R5y GN0() {
        return this.i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC690840QwZ s0() {
        return (InterfaceC690840QwZ) this.d.getValue(this, j[2]);
    }

    public final InterfaceC688860QtN t0() {
        return (InterfaceC688860QtN) this.f.getValue(this, j[4]);
    }

    public final Context u0() {
        return (Context) this.b.getValue(this, j[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC690840QwZ.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC690840QwZ.class, new ALambdaS900S0100000_16(this, 218));
        }
        if (this.a.LIZLLL(InterfaceC688860QtN.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688860QtN.class, new ALambdaS900S0100000_16(this, 219));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C690850Qwa.class, "contextMayNull", "getContextMayNull()Landroid/content/Context;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C690850Qwa.class, "toolbarApiComponent", "getToolbarApiComponent()Lcom/ss/android/ugc/gamora/recorder/toolbar/refactory/ToolbarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C690850Qwa.class, "beautyApiComponent", "getBeautyApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ckbeauty/CKRecordBeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C690850Qwa.class, "beautyPanelApiComponent", "getBeautyPanelApiComponent()Lcom/ss/android/ugc/aweme/top/component/CKBeautyPanelApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C690850Qwa.class, "beautyRootApiComponent", "getBeautyRootApiComponent()Lcom/ss/android/ugc/aweme/component/beauty/CKRecordBeautyRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    @Override // X.InterfaceC691150Qx4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void nO(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C690850Qwa.nO(android.view.View):void");
    }

    public C690850Qwa(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, Context.class);
        this.c = new C685530Qo0(diContainer);
        this.d = new C690890Qwe(diContainer);
        this.e = new C688160QsF(diContainer);
        this.f = new C688880QtP(diContainer);
        C694510R5y<Boolean> c694510R5y = new C694510R5y<>();
        this.g = c694510R5y;
        this.h = this;
        this.i = c694510R5y;
    }
}
