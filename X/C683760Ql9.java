package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.RecordPermissionConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ql9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683760Ql9 {
    public static final void LIZ(RecordPermissionConfig recordPermissionConfig, Context context) {
        RecordPermissionConfig recordPermissionConfig2;
        RecordPermissionConfig recordPermissionConfig3;
        RecordPermissionConfig recordPermissionConfig4;
        Intrinsics.checkNotNullParameter(recordPermissionConfig, "<this>");
        if (context != null) {
            int i = 1;
            Boolean boolValueOf = Boolean.valueOf(CreativePermissionManager.LJ(1, context));
            recordPermissionConfig.a = boolValueOf;
            RecordPermissionConfig recordPermissionConfig5 = C683750Ql8.LIZ;
            Boolean bool = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(boolValueOf, bool);
            Keva keva = C683750Ql8.LIZIZ;
            keva.storeBoolean("enable_camera", zAreEqual);
            Boolean boolValueOf2 = Boolean.valueOf(CreativePermissionManager.LIZLLL(1, context));
            recordPermissionConfig.b = boolValueOf2;
            keva.storeBoolean("enable_audio", Intrinsics.areEqual(boolValueOf2, bool));
            Boolean boolValueOf3 = Boolean.valueOf(CreativePermissionManager.LJIIIIZZ(1, context));
            recordPermissionConfig.c = boolValueOf3;
            keva.storeBoolean("enable_storage", Intrinsics.areEqual(boolValueOf3, bool));
            recordPermissionConfig.d = Boolean.valueOf(keva.getBoolean("has_requested_permission", false));
            RecordPermissionConfig recordPermissionConfig6 = C683750Ql8.LIZ;
            if (recordPermissionConfig6 == null || !Intrinsics.areEqual(recordPermissionConfig6.a, bool) || !Intrinsics.areEqual(recordPermissionConfig6.b, bool) || !Intrinsics.areEqual(recordPermissionConfig6.c, bool)) {
                RecordPermissionConfig recordPermissionConfig7 = C683750Ql8.LIZ;
                if (recordPermissionConfig7 != null && Intrinsics.areEqual(recordPermissionConfig7.a, bool) && ((recordPermissionConfig4 = C683750Ql8.LIZ) == null || !Intrinsics.areEqual(recordPermissionConfig4.b, bool))) {
                    i = 2;
                } else if (!keva.getBoolean("has_requested_storage_permission", false) && (recordPermissionConfig3 = C683750Ql8.LIZ) != null && Intrinsics.areEqual(recordPermissionConfig3.c, Boolean.FALSE)) {
                    i = 6;
                } else {
                    RecordPermissionConfig recordPermissionConfig8 = C683750Ql8.LIZ;
                    if (recordPermissionConfig8 != null && Intrinsics.areEqual(recordPermissionConfig8.c, bool)) {
                        i = 5;
                    } else {
                        RecordPermissionConfig recordPermissionConfig9 = C683750Ql8.LIZ;
                        if (recordPermissionConfig9 == null || !Intrinsics.areEqual(recordPermissionConfig9.a, bool) || (recordPermissionConfig2 = C683750Ql8.LIZ) == null || !Intrinsics.areEqual(recordPermissionConfig2.b, bool)) {
                            i = 4;
                        }
                    }
                }
            }
            recordPermissionConfig.e = i;
        }
    }
}
