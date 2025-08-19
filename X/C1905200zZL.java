package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905200zZL implements InterfaceC1007190cCw {
    public static final C1905200zZL LIZ = new C1905200zZL();

    public final Object LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return HostServiceUtilsKt.LJIJJ().getValue(key);
    }

    public final Object LIZ(Class clazz, Object obj, String abKey) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return HostServiceUtilsKt.LJIJJ().LIZJ(abKey, clazz, obj);
    }
}
