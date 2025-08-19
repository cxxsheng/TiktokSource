package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828710xZy {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Vibrator LIZ;
    public final TransmitHandler LIZIZ;
    public final RunnableC1828720xZz LIZJ;
    public final List<Long> LIZLLL;
    public final List<Integer> LJ;
    public long[] LJFF;
    public int[] LJI;
    public boolean LJII;

    public final void LIZ() {
        this.LJII = false;
        this.LJFF = CollectionsKt___CollectionsKt.toLongArray(this.LIZLLL);
        this.LJI = CollectionsKt___CollectionsKt.toIntArray(this.LJ);
        QmiHandler.removeCallbacks2(this.LIZIZ, this.LIZJ);
        this.LIZ.cancel();
    }

    public final boolean LIZIZ() {
        if ((!this.LIZLLL.isEmpty()) && (!this.LJ.isEmpty())) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        Object objCreateFailure;
        if (Build.VERSION.SDK_INT < 26 || !LIZIZ()) {
            return;
        }
        if (this.LJII) {
            this.LIZ.cancel();
        }
        this.LJII = true;
        System.currentTimeMillis();
        long[] jArr = this.LJFF;
        if (jArr.length != 0 && this.LJI.length != 0) {
            for (long j : jArr) {
                if (j > 0) {
                    try {
                        this.LIZ.vibrate(VibrationEffect.createWaveform(this.LJFF, this.LJI, -1), new AudioAttributes.Builder().setUsage(1).setContentType(0).setFlags(1).build());
                        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
                        objCreateFailure = Boolean.valueOf(this.LIZIZ.postDelayed(this.LIZJ, ArraysKt___ArraysKt.sum(this.LJFF)));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.vib5.vib3", "st", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        return;
                    }
                    return;
                }
            }
        }
        LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0xZz] */
    public C1828710xZy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.LIZ = (Vibrator) systemService;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VibrateHelper_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new Runnable() { // from class: X.0xZz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new long[0];
        this.LJI = new int[0];
    }

    public final void LIZJ(long j) {
        if (LIZIZ() && j > 0 && !((ArrayList) this.LIZLLL).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    int i2 = i + 1;
                    j -= ((Number) it.next()).longValue();
                    if (j < 0) {
                        break;
                    }
                    i = i2;
                    if (j == 0) {
                        break;
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            if (i >= this.LJFF.length) {
                LIZ();
                return;
            }
            ArrayList arrayList = (ArrayList) this.LIZLLL;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList.subList(i, arrayList.size()));
            ArrayList arrayList2 = (ArrayList) this.LJ;
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2.subList(arrayList2.size() - mutableList.size(), ((ArrayList) this.LJ).size()));
            if (j < 0) {
                mutableList.set(0, Long.valueOf(-j));
            }
            if ((i & 1) == 1) {
                mutableList.add(0, 0L);
                mutableList2.add(0, 0);
            }
            this.LJFF = CollectionsKt___CollectionsKt.toLongArray(mutableList);
            this.LJI = CollectionsKt___CollectionsKt.toIntArray(mutableList2);
        }
    }
}
