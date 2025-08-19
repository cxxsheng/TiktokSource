package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0RdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704430RdO {
    public static volatile C704430RdO LIZIZ;
    public final SharedPreferences LIZ;

    public C704430RdO(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "asve_sp", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.LIZ = sharedPreferences;
    }

    @JvmStatic
    public static final C704430RdO LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ == null) {
            synchronized (Reflection.getOrCreateKotlinClass(C704430RdO.class)) {
                if (LIZIZ == null) {
                    LIZIZ = new C704430RdO(context);
                }
            }
        }
        C704430RdO c704430RdO = LIZIZ;
        Intrinsics.checkNotNull(c704430RdO);
        return c704430RdO;
    }

    public final void LIZIZ(int i) {
        InterfaceC705590RfG interfaceC705590RfG = new InterfaceC705590RfG() { // from class: X.0RdP
            @Override // X.InterfaceC705590RfG
            public final void LIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC705590RfG
            public final void LIZIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC705590RfG
            public final long getALogSimpleWriteFuncAddr() {
                return 0L;
            }

            @Override // X.InterfaceC705590RfG
            public final void logD(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC705590RfG
            public final void logE(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraAntiShakeV1 -> setCameraAntiShakeMode: mode = ");
        sb.append(i);
        interfaceC705590RfG.logD(StringBuilderCache.release(sb));
        InterfaceC705590RfG interfaceC705590RfG2 = new InterfaceC705590RfG() { // from class: X.0RdP
            @Override // X.InterfaceC705590RfG
            public final void LIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC705590RfG
            public final void LIZIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC705590RfG
            public final long getALogSimpleWriteFuncAddr() {
                return 0L;
            }

            @Override // X.InterfaceC705590RfG
            public final void logD(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC705590RfG
            public final void logE(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }
        };
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CameraAntiShakeV1 -> setCameraAntiShakeMode: ");
        sb2.append(Log.getStackTraceString(new RuntimeException()));
        interfaceC705590RfG2.logD(StringBuilderCache.release(sb2));
        this.LIZ.edit().putInt("key_camera_shake_mode", i).apply();
    }
}
