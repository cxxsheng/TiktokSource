package X;

import android.app.Activity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateUpdatePackInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428490GkO implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final Activity b;
    public final C680150QfK c;
    public boolean d;
    public final Lazy e;
    public final C680150QfK f;
    public final Lazy g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZ() {
        return (CreationData) this.c.getValue(this, h[0]);
    }

    public final CopyOnWriteArrayList<AigcTemplateUpdatePackInfo> LIZIZ() {
        return (CopyOnWriteArrayList) this.e.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C428490GkO.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C428490GkO.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C428490GkO(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(731));
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(884));
    }
}
