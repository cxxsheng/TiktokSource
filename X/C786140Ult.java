package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.pad_impl.performance.base.CpuMonitor;
import com.ss.android.ugc.aweme.pad_impl.performance.base.ExtensionsKt;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadEventDistributorExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ult, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786140Ult implements InterfaceC786170Ulw {
    public static final boolean LJ = PadEventDistributorExperiment.LIZ().LIZLLL();
    public static final float LJFF = PadEventDistributorExperiment.LIZ().LIZIZ();
    public final Context LIZ;
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public final C785900UlV LIZJ;
    public float LIZLLL;

    public final void LIZ() {
        if (LJ && ProcessUtils.isMainProcess(this.LIZ) && !ActivityStack.isAppBackGround()) {
            this.LIZIZ.incrementAndGet();
            CpuMonitor cpuMonitor = CpuMonitor.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PadCpuReceiver-");
            sb.append(this.LIZIZ);
            String scene = StringBuilderCache.release(sb);
            cpuMonitor.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (CpuMonitor.LIZIZ > 0) {
                CpuMonitor.LJFF.offer(new C786190Uly(1, new C786160Ulv(SystemClock.uptimeMillis() + 600000, this, scene)));
                synchronized (cpuMonitor) {
                    if (!CpuMonitor.LIZLLL) {
                        ((InterfaceC786150Ulu) CpuMonitor.LIZJ.getValue()).LIZ(new RunnableC786210Um0(cpuMonitor));
                        CpuMonitor.LIZLLL = true;
                    }
                }
            }
            ExtensionsKt.LIZ("PadCpuReceiver").postDelayed(new Runnable() { // from class: X.0Ulr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C786140Ult c786140Ult = this.a;
                    C785900UlV c785900UlV = c786140Ult.LIZJ;
                    float f = C786140Ult.LJFF;
                    c786140Ult.LIZLLL = c785900UlV.LIZIZ(f);
                    Lazy lazy = ExtensionsKt.LIZJ;
                    Keva keva = (Keva) lazy.getValue();
                    float fLIZIZ = c786140Ult.LIZJ.LIZIZ(f);
                    if (Float.isNaN(fLIZIZ)) {
                        fLIZIZ = 30.0f;
                    }
                    keva.storeFloat("quantile_value", fLIZIZ);
                    ((Keva) lazy.getValue()).storeString("t_digest_centroids", CollectionsKt___CollectionsKt.joinToString$default(c786140Ult.LIZJ.LIZIZ, ";", null, null, 0, null, null, 62, null));
                    c786140Ult.LIZ();
                }
            }, 600000L);
        }
    }

    @Override // X.InterfaceC786170Ulw
    public final void update(final float f) {
        ExtensionsKt.LIZ("PadCpuReceiver").LIZIZ(new Runnable() { // from class: X.0UlX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C785900UlV c785900UlV = this.a.LIZJ;
                float f2 = f;
                synchronized (c785900UlV) {
                    float f3 = Float.MAX_VALUE;
                    if (c785900UlV.LIZJ > Float.MAX_VALUE) {
                        c785900UlV.LIZIZ.clear();
                        c785900UlV.LIZJ = 0.0f;
                    }
                    C785880UlT c785880UlT = null;
                    for (C785880UlT c785880UlT2 : c785900UlV.LIZIZ) {
                        float fAbs = Math.abs(c785880UlT2.LIZ - f2);
                        if (fAbs < f3) {
                            c785880UlT = c785880UlT2;
                            f3 = fAbs;
                        }
                    }
                    z = true;
                    if (c785880UlT != null && f3 <= c785900UlV.LIZ / ((float) Math.sqrt(c785900UlV.LIZJ))) {
                        float f4 = c785880UlT.LIZ;
                        float f5 = c785880UlT.LIZIZ;
                        float f6 = (f4 * f5) + f2;
                        float f7 = f5 + 1;
                        c785880UlT.LIZ = f6 / f7;
                        c785880UlT.LIZIZ = f7;
                    } else {
                        c785900UlV.LIZIZ.add(new C785880UlT(f2, 1.0f));
                    }
                    c785900UlV.LIZJ++;
                    if (c785900UlV.LIZIZ.size() > c785900UlV.LIZ) {
                        c785900UlV.LIZ();
                    }
                }
                C789890Urw c789890Urw = C789890Urw.LIZIZ;
                if (f < this.a.LIZLLL) {
                    z = false;
                }
                c789890Urw.LIZ(new C785930UlY(z));
            }
        });
    }

    public C786140Ult(Context context) {
        this.LIZ = context;
        String string = ((Keva) ExtensionsKt.LIZJ.getValue()).getString("t_digest_centroids", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{";"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (String source : listSplit$default) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (!StringsKt__StringsKt.isBlank(source)) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) source, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                arrayList.add(new C785880UlT(Float.parseFloat((String) listSplit$default2.get(0)), Float.parseFloat((String) listSplit$default2.get(1))));
            }
        }
        C785900UlV c785900UlV = new C785900UlV(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        this.LIZJ = c785900UlV;
        this.LIZLLL = c785900UlV.LIZIZ(LJFF);
    }
}
