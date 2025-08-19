package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0idF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254140idF implements InterfaceC1255080iel {
    public final /* synthetic */ Ref.BooleanRef LIZ;

    public C1254140idF(Ref.BooleanRef booleanRef) {
        this.LIZ = booleanRef;
    }

    @Override // X.InterfaceC1255080iel
    public final void LIZ(final JSONObject jSONObject) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataFetchSucceed() called with: jsonObject = ");
        sb.append(jSONObject);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        C1254020id3.LJFF.execute(new Runnable() { // from class: X.0idE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZ.element) {
                    Application application = C1254020id3.LIZ;
                    C1254160idH c1254160idH = C1254020id3.LIZLLL;
                    if (c1254160idH != null) {
                        c1254160idH.LIZ = 3;
                    }
                    C1254020id3.LJ.LIZJ = 0L;
                }
                C1254520idr c1254520idr = C1254490ido.LJI;
                JSONObject jSONObject2 = jSONObject;
                c1254520idr.getClass();
                C1254490ido c1254490idoLIZ = C1254520idr.LIZ(jSONObject2);
                Application application2 = C1254020id3.LIZ;
                if (C1254020id3.LJ.LIZ(c1254490idoLIZ)) {
                    final File file = C1254020id3.LIZIZ;
                    if (file != null) {
                        C1254020id3.LJFF.execute(new Runnable() { // from class: X.0icd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws IOException {
                                File file2 = file;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1254020id3.LJ.LIZIZ());
                                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "controlRuleResponseData.toJsonObject().toString()");
                                C0HL2.LIZIZ(file2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        });
                    }
                    if (this.a.LIZ.element) {
                        C1254020id3.LJIILIIL();
                    }
                }
                C1254020id3.LJIIIZ = false;
            }
        });
    }

    @Override // X.InterfaceC1255080iel
    public final void LIZIZ(int i, String str) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataFetchFailed() called with: code = ");
        sb.append(i);
        sb.append(", msg = ");
        sb.append(str);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportControlRuleDataFetchFailed() called with: code = ");
        sb2.append(i);
        sb2.append(", msg = ");
        sb2.append(str);
        logger.i("RouteOutControlReporter", StringBuilderCache.release(sb2));
        Application application = C1254020id3.LIZ;
        C1254020id3.LJIIIZ = false;
    }
}
