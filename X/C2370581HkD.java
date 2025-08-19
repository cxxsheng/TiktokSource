package X;

import Y.ARunnableS388S0100000_52;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1HkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370581HkD implements InterfaceC1891590zDO {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;
    public C2370611HkG LJ;

    public C2370581HkD(C2370571HkC c2370571HkC) {
        this.LIZ = c2370571HkC.LIZ;
        this.LIZIZ = c2370571HkC.LIZIZ;
        this.LIZJ = c2370571HkC.LIZJ;
        this.LIZLLL = c2370571HkC.LIZLLL;
    }

    public final void LIZ(C1891360zD1 c1891360zD1) throws NumberFormatException {
        final int i;
        int iIntValue;
        int iIntValue2;
        final C2370611HkG c2370611HkGLIZ;
        int i2;
        String str;
        ScheduledExecutorService scheduledExecutorService = C2370591HkE.LIZLLL;
        final C2370591HkE c2370591HkE = C2178831A8w.LIZ;
        final String str2 = this.LIZ;
        final Map<String, String> map = this.LIZIZ;
        final Map<String, String> map2 = this.LIZJ;
        final String str3 = this.LIZLLL;
        final C1891410zD6 c1891410zD6 = new C1891410zD6(c1891360zD1);
        c2370591HkE.getClass();
        if (map2.containsKey("task:retrycount") && (str = map2.get("task:retrycount")) != null) {
            try {
                i = Integer.parseInt(str.trim());
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ima.ima50", "getRetryCount", "java/lang/NumberFormatException", ProfileManager.VERSION);
                throw new IllegalArgumentException("无效的整数格式: ".concat(str), e);
            }
        } else {
            i = 0;
        }
        C2370551HkA c2370551HkA = c2370591HkE.LIZIZ;
        if (c2370551HkA.LJIIIIZZ != null && !c2370551HkA.LJIIIIZZ.isEmpty()) {
            iIntValue = c2370551HkA.LJIIIIZZ.get(i >= c2370551HkA.LJIIIIZZ.size() ? c2370551HkA.LJIIIIZZ.size() - 1 : i).intValue();
        } else {
            iIntValue = c2370551HkA.LJFF.get(i >= c2370551HkA.LJFF.size() ? c2370551HkA.LJFF.size() - 1 : i).intValue();
        }
        C2370551HkA c2370551HkA2 = c2370591HkE.LIZIZ;
        if (c2370551HkA2.LJIIIZ != null && !c2370551HkA2.LJIIIZ.isEmpty()) {
            iIntValue2 = c2370551HkA2.LJIIIZ.get(i >= c2370551HkA2.LJIIIZ.size() ? c2370551HkA2.LJIIIZ.size() - 1 : i).intValue();
        } else {
            iIntValue2 = c2370551HkA2.LJI.get(i >= c2370551HkA2.LJI.size() ? c2370551HkA2.LJI.size() - 1 : i).intValue();
        }
        map2.put("task:connect_timeout", String.valueOf(iIntValue));
        map2.put("read:timeout", String.valueOf(iIntValue2));
        if (i > 0) {
            C2370551HkA c2370551HkA3 = c2370591HkE.LIZIZ;
            if (c2370551HkA3.LJIIJ == 0) {
                i2 = c2370551HkA3.LJII;
            } else {
                i2 = c2370551HkA3.LJIIJ;
            }
            long j = i2;
            for (int i3 = 0; i3 < i; i3++) {
                j *= 2;
            }
            final long jMin = Math.min(Math.min(j, 5000L), 5000L);
            final AtomicReference atomicReference = new AtomicReference();
            c2370611HkGLIZ = new C2370611HkG();
            final ScheduledFuture<?> scheduledFutureSchedule = C2370591HkE.LIZLLL.schedule(new Runnable(str2, map, map2, str3, c1891410zD6, atomicReference, c2370611HkGLIZ, i, jMin) { // from class: X.1HkF
                public final /* synthetic */ String b;
                public final /* synthetic */ Map c;
                public final /* synthetic */ Map d;
                public final /* synthetic */ C2370691HkO e;
                public final /* synthetic */ AtomicReference f;
                public final /* synthetic */ C2370611HkG g;
                public final /* synthetic */ int h;
                public final /* synthetic */ long i;

                {
                    this.e = c1891410zD6;
                    this.f = atomicReference;
                    this.g = c2370611HkGLIZ;
                    this.h = i;
                    this.i = jMin;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C2370591HkE c2370591HkE2 = this.a;
                    String str4 = this.b;
                    Map map3 = this.c;
                    Map map4 = this.d;
                    C2370691HkO c2370691HkO = this.e;
                    AtomicReference atomicReference2 = this.f;
                    C2370611HkG c2370611HkG = this.g;
                    int i4 = this.h;
                    long j2 = this.i;
                    C2370611HkG c2370611HkGLIZ2 = c2370591HkE2.LIZ(str4, map3, map4, c2370691HkO);
                    atomicReference2.set(c2370611HkGLIZ2);
                    Objects.requireNonNull(c2370611HkGLIZ2);
                    c2370611HkG.LIZIZ = new ARunnableS388S0100000_52(c2370611HkGLIZ2, 12);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" xupangpang execute delay task i ");
                    sb.append(i4);
                    sb.append(" delayms ");
                    sb.append(j2);
                    TTVideoEngineLog.d("Image.Loader", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" xupangpang execute delay task url ");
                    sb2.append(str4);
                    TTVideoEngineLog.d("Image.Loader", StringBuilderCache.release(sb2));
                }
            }, jMin, TimeUnit.MILLISECONDS);
            c2370611HkGLIZ.LIZIZ = new Runnable() { // from class: X.1HkH
                @Override // java.lang.Runnable
                public final void run() {
                    ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                    AtomicReference atomicReference2 = atomicReference;
                    C2370691HkO c2370691HkO = c1891410zD6;
                    scheduledFuture.cancel(true);
                    if (atomicReference2.get() != null) {
                        ((C2370611HkG) atomicReference2.get()).LIZ();
                    } else {
                        C2370591HkE.LIZLLL.execute(new ARunnableS388S0100000_52(c2370691HkO, 13));
                    }
                }
            };
        } else {
            c2370611HkGLIZ = c2370591HkE.LIZ(str2, map, map2, c1891410zD6);
        }
        this.LJ = c2370611HkGLIZ;
    }
}
