package X;

import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325971FuS {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC2326061Fub LIZIZ() {
        return (InterfaceC2326061Fub) ECSdk.INSTANCE.getService(InterfaceC2326061Fub.class);
    }

    public static void LIZLLL(String monitorKey) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        InterfaceC2326061Fub interfaceC2326061FubLIZIZ = LIZIZ();
        if (interfaceC2326061FubLIZIZ != null) {
            interfaceC2326061FubLIZIZ.report(monitorKey);
        }
    }

    public static String LIZ(String business) {
        String strCreate;
        Intrinsics.checkNotNullParameter(business, "business");
        InterfaceC2326061Fub interfaceC2326061FubLIZIZ = LIZIZ();
        if (interfaceC2326061FubLIZIZ == null || (strCreate = interfaceC2326061FubLIZIZ.create(business)) == null) {
            return "";
        }
        return strCreate;
    }

    public static void LJFF(String monitorKey, String key) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC2326061Fub interfaceC2326061FubLIZIZ = LIZIZ();
        if (interfaceC2326061FubLIZIZ != null) {
            interfaceC2326061FubLIZIZ.LIZJ(monitorKey, key);
        }
    }

    public static void LIZJ(Object value, String monitorKey, String key) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC2326061Fub interfaceC2326061FubLIZIZ = LIZIZ();
        if (interfaceC2326061FubLIZIZ != null) {
            interfaceC2326061FubLIZIZ.LIZ(value, monitorKey, key);
        }
    }

    public static void LJ(long j, String monitorKey, String key) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC2326061Fub interfaceC2326061FubLIZIZ = LIZIZ();
        if (interfaceC2326061FubLIZIZ != null) {
            interfaceC2326061FubLIZIZ.LIZIZ(j, monitorKey, key);
        }
    }
}
