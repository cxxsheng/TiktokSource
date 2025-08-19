package com.bytedance.android.ec.core.anchorv3;

import android.os.Looper;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public abstract class BasePdpMessageOptWorker {
    public static Field LJFF;
    public static final Lazy<Field> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(140));
    public static final Lazy<Field> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(141));
    public static final Lazy<Field> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(139));
    public boolean LIZ;
    public Printer LIZIZ;
    public Boolean LIZJ;
    public boolean LIZLLL;
    public final List<Function1<Boolean, Unit>> LJ = new ArrayList();

    public abstract void LIZ(Object obj);

    public abstract void LIZIZ();

    public abstract void LIZJ(boolean z);

    public abstract void LIZLLL();

    public abstract void LJ(boolean z);

    public abstract void LJI();

    public abstract void LJIIIIZZ();

    public final void LJFF() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            boolean z = PdpMessageOpt.LIZ;
            ForceDoFrameMessage.INSTANCE.forceDoFrame();
        }
    }

    public final void LJII() throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        Printer printer = null;
        try {
            Field value = LJIIIIZZ.getValue();
            if (value != null) {
                obj = value.get(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            } else {
                obj = null;
            }
            if (obj instanceof Printer) {
                printer = (Printer) obj;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion", "gcur1log10", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LIZIZ = printer;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(new Printer() { // from class: X.0DbL
            @Override // android.util.Printer
            public final void println(String str) {
                Boolean boolValueOf;
                Printer printer2 = this.LIZ.LIZIZ;
                if (printer2 != null) {
                    printer2.println(str);
                }
                if (this.LIZ.LIZJ == null) {
                    Intrinsics.checkNotNull(str);
                    boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(str, "<", false, 2, null));
                } else {
                    boolValueOf = Boolean.valueOf(!r0.booleanValue());
                }
                this.LIZ.LIZJ = boolValueOf;
                if (PdpMessageOpt.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loopMessage isAfter=");
                    sb.append(boolValueOf);
                    sb.append(' ');
                    sb.append(str);
                    PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
                }
                if (boolValueOf.booleanValue()) {
                    this.LIZ.LIZLLL();
                }
            }
        });
    }
}
