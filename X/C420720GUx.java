package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420720GUx implements InterfaceC720540S8b, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final Function0<Unit> b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C420720GUx.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC720540S8b
    public final void LIZ() {
        this.a.LJII(null, CreationData.class);
        ((Activity) this.c.getValue(this, d[0])).finish();
    }

    @Override // X.InterfaceC720540S8b
    public final void LIZJ() {
        new C422500Gaj(this.a, (FragmentActivity) this.c.getValue(this, d[0])).LIZ(this.b);
    }

    public /* synthetic */ C420720GUx(ObjectContainer objectContainer) {
        this(objectContainer, AFLambdaS305S0000000_9.get$arr$(791));
    }

    @Override // X.InterfaceC720540S8b
    public final void LIZIZ(Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        onSuccess.invoke();
    }

    public C420720GUx(ObjectContainer diContainer, Function0<Unit> beforeActivityFinish) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(beforeActivityFinish, "beforeActivityFinish");
        this.a = diContainer;
        this.b = beforeActivityFinish;
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
    }
}
