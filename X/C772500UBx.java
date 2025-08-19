package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.EditDataHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0UBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772500UBx implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public EditDataHolder c;
    public String d;
    public boolean e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ImageTemplateParams LIZ() {
        return (ImageTemplateParams) this.b.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C772500UBx.class, "activityParams", "getActivityParams()Lcom/ss/android/ugc/aweme/imgtemplate/ImageTemplateParams;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public C772500UBx(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ImageTemplateParams.class);
    }
}
