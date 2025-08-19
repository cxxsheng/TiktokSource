package X;

import com.bytedance.android.live.revenue.common.JsonObjectAccessor;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

@JsonAdapter(JsonObjectAccessor.JsonAdapter.class)
/* renamed from: X.17Oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21065817Oz extends JsonObjectAccessor {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final C02PC LIZIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C21065817Oz.class, "scheme", "getScheme()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21065817Oz(JsonObject src) {
        super(src);
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZIZ = new C02PC("scheme", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)));
    }
}
