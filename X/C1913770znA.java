package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0znA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913770znA implements InterfaceC1910710ziE {
    public static final C1913770znA LIZ = new C1913770znA();

    public final boolean LIZ() {
        return HostServiceUtilsKt.LJJJJZ().getBoolean("DitoDecode", "forbidden_3", false);
    }

    public final void LIZJ() {
        HostServiceUtilsKt.LJJJJZ().LIZIZ("DitoDecode", "forbidden_3", true);
    }

    public final String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return HostServiceUtilsKt.LJJJJZ().getString("DitoPresetSizePlugin", key, "");
    }

    public final void LIZLLL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        HostServiceUtilsKt.LJJJJZ().LIZJ("DitoPresetSizePlugin", key, value);
    }
}
