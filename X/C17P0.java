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
/* renamed from: X.17P0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17P0 extends JsonObjectAccessor {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final C02PC LIZIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C17P0.class, "sendGiftScheme", "getSendGiftScheme()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17P0(JsonObject src) {
        super(src);
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZIZ = new C02PC("send_gift_scheme", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)));
    }
}
