package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16JG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16JG implements InterfaceC1912210zke {
    public static final C16JG LIZ = new C16JG();

    public final void LIZ(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        HostServiceUtilsKt.LJJJJI().openSchema(context, schema);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1IzD] */
    public final void LIZIZ(Context context, String schema, C16JH config, final InterfaceC2405371IzE callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
        if (interfaceC1507250pDULJJJJI == null) {
            return;
        }
        C166M c166mLJFF = interfaceC1507250pDULJJJJI.LJFF(context, schema);
        c166mLJFF.LIZIZ(config.LIZ, config.LIZIZ);
        Bundle bundle = config.LIZJ;
        if (bundle != null) {
            c166mLJFF.LIZLLL(bundle);
        }
        c166mLJFF.LIZJ(new InterfaceC2405351IzC() { // from class: X.1IzD
            @Override // X.InterfaceC2405351IzC
            public final void onSuccess() {
                callback.onSuccess();
            }

            @Override // X.InterfaceC2405351IzC
            public final void onActionResult(Object obj) {
                callback.onActionResult(obj);
            }

            @Override // X.InterfaceC2405351IzC
            public final void onIntercept(String str) {
                callback.LIZIZ();
            }

            @Override // X.InterfaceC2405351IzC
            public final void onMatched(String str) {
                callback.LIZ();
            }

            @Override // X.InterfaceC2405351IzC
            public final void onMissed(String str) {
                callback.onMissed(str);
            }

            @Override // X.InterfaceC2405351IzC
            public final void onFail(String str, String str2) {
                callback.onFail(str, str2);
            }
        });
        c166mLJFF.LIZ();
    }
}
