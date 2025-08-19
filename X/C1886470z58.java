package X;

import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0z58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886470z58 implements ReadOnlyProperty<Object, IShoppingPerfOptService> {
    public IShoppingPerfOptService a;

    @Override // kotlin.properties.ReadOnlyProperty
    public final IShoppingPerfOptService getValue(Object obj, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        IShoppingPerfOptService iShoppingPerfOptService = this.a;
        if (iShoppingPerfOptService != null) {
            return iShoppingPerfOptService;
        }
        IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService2 == null) {
            return null;
        }
        String simpleName = iShoppingPerfOptService2.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "DefaultImpl_", false, 2, (Object) null)) {
            this.a = iShoppingPerfOptService2;
        }
        return iShoppingPerfOptService2;
    }
}
