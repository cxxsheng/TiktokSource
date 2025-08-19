package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.constant.DTraitEnum;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0IAB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAB {
    public volatile Future<String> LIZ;
    public final C0IA0 LIZIZ;
    public final C0IA9 LIZJ;
    public final Map<String, C466390IAo> LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final Object LJFF = new Object();

    public C0IAB(Context context, C0IAH c0iah, C0IAE c0iae) {
        C0IA2 c0ia0;
        C0IA6 c0ia6 = new C0IA6(context, c0iah);
        DTraitEnum dTraitEnum = DTraitEnum.COLLECT;
        int[] iArr = C466360IAl.LIZ;
        int i = iArr[dTraitEnum.ordinal()];
        C0IA2 c0ia02 = null;
        if (i != 1) {
            if (i != 2) {
                c0ia0 = null;
            } else {
                c0ia0 = new C0IA9(context, c0ia6, c0iah, c0iae);
            }
        } else {
            c0ia0 = new C0IA0(context, c0ia6, c0iah);
        }
        this.LIZIZ = (C0IA0) c0ia0;
        int i2 = iArr[DTraitEnum.FACTOR.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                c0ia02 = new C0IA9(context, c0ia6, c0iah, c0iae);
            }
        } else {
            c0ia02 = new C0IA0(context, c0ia6, c0iah);
        }
        this.LIZJ = (C0IA9) c0ia02;
        this.LIZLLL = new ConcurrentHashMap();
    }

    public final Map<String, String> LIZ(final String str, final DTraitRiskType dTraitRiskType, final int i) throws ExecutionException, InterruptedException, TimeoutException {
        String str2;
        HashMap map = new HashMap();
        this.LIZ = C0HH1.LIZLLL.LIZIZ(new Object[0]).submit(new Callable<String>() { // from class: X.0IAn
            @Override // java.util.concurrent.Callable
            public final String call() {
                C0IA9 c0ia9 = this.d.LIZJ;
                if (c0ia9 == null) {
                    return "";
                }
                c0ia9.LJI(str);
                return this.d.LIZJ.LJII(str, dTraitRiskType, i);
            }
        });
        try {
            C0IAC.LJ("get_dtrait");
            String str3 = this.LIZ.get(i, TimeUnit.MILLISECONDS);
            if (!TextUtils.isEmpty(str3)) {
                map.put("x-tt-device-dtrait", str3);
            }
            C0IA9 c0ia9 = this.LIZJ;
            String str4 = "";
            if (c0ia9.LJ == null) {
                str2 = "";
            } else {
                str2 = c0ia9.LJ.LIZJ;
            }
            if (!TextUtils.isEmpty(str2)) {
                C0IA9 c0ia92 = this.LIZJ;
                if (c0ia92.LJ != null) {
                    str4 = c0ia92.LJ.LIZJ;
                }
                map.put("x-tt-device-dtrait-token", str4);
            }
            Logger.debug();
            C0IAC.LJFF("get_dtrait");
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.DTraitProcessor", "generateDTrait", "java/lang/Exception", ProfileManager.VERSION);
            C0IAC.LJFF("get_dtrait");
            DTraitLogLevel dTraitLogLevel = DTraitLogLevel.ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDTrait# error: ");
            sb.append(e.getMessage());
            C0IAC.LIZJ(dTraitLogLevel, str, "get_dtrait", StringBuilderCache.release(sb), e);
            return map;
        }
    }
}
