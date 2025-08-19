package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0MPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572120MPf implements ReadWriteProperty<Object, Object> {
    public final /* synthetic */ String a = "following_list_toast_has_shown";
    public final /* synthetic */ Object b;

    public C572120MPf(Object obj) {
        this.b = obj;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        Keva keva = C429301ey.LIZ;
        String str = this.a;
        Object obj2 = this.b;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Any");
        Object objLIZIZ = C429301ey.LIZIZ(obj2, str, false);
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.following.utils.KevaExtKt.didKevaDelegate");
        return objLIZIZ;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty<?> property, Object value) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        Keva keva = C429301ey.LIZ;
        C429301ey.LIZJ(value, this.a, false);
    }
}
