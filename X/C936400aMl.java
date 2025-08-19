package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936400aMl implements InterfaceC910710ZhK {
    public static volatile boolean LIZIZ;
    public static boolean LIZLLL;
    public static final C936400aMl LIZ = new C936400aMl();
    public static final JSONObject LIZJ = new JSONObject();

    public final void LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Omp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LIZIZ();
                return;
            } else {
                TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0aMo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C936400aMl c936400aMl = C936400aMl.LIZ;
                        C936400aMl.LIZIZ();
                    }
                });
                return;
            }
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ();
        } else {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS320S0000000_22.get$arr$(384));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C936400aMl.LIZIZ():void");
    }
}
