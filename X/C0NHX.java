package X;

import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.keva.Keva;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHX implements IECSPService, C0N4J {
    public static final C0NHX LIZ = new C0NHX();
    public static final Keva LIZIZ = Keva.getRepo("ec-sdk");

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final void erase(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.erase(key);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ.getBoolean(key, z);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ.getInt(key, i);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ.getLong(key, j);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public final void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ.storeString(key, value);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final void setBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.storeBoolean(key, z);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final void setInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.storeInt(key, i);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public final void setLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.storeLong(key, j);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public final String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String string = LIZIZ.getString(key, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final void setStringList(String key, List<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ.storeStringArray(key, (String[]) value.toArray(new String[0]));
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public final List<String> getStringList(String key, List<String> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(list, "default");
        String[] stringArray = LIZIZ.getStringArray(key, (String[]) list.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toList(stringArray);
    }
}
