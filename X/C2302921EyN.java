package X;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1EyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302921EyN {
    public static volatile long LIZ;
    public static final HashMap<Integer, Integer> LIZIZ = new HashMap<>();

    public static void LIZ(final int i, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        final long jLJJJIL = jCurrentTimeMillis - BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJJIL();
        C2304101F0r c2304101F0r = C2304101F0r.LJ;
        Runnable runnable = new Runnable() { // from class: X.1EyL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLJJJJ;
                if (jLJJJIL >= C2302921EyN.LIZ) {
                    HashMap<Integer, Integer> map = C2302921EyN.LIZIZ;
                    Integer num = map.get(Integer.valueOf(i));
                    if (num != null) {
                        if (num.intValue() > 0) {
                            iLJJJJ = num.intValue();
                        } else {
                            return;
                        }
                    } else {
                        iLJJJJ = BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJJJ();
                    }
                    map.put(Integer.valueOf(i), Integer.valueOf(iLJJJJ - 1));
                    try {
                        Function3<Long, Long, String, Object> uploadALog = BtmHostDependManager.INSTANCE.getUploadALog();
                        if (uploadALog != null) {
                            uploadALog.invoke(Long.valueOf(jLJJJIL), Long.valueOf(jCurrentTimeMillis), str);
                        }
                        C2302921EyN.LIZ = jCurrentTimeMillis;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.ALogUploader$directUpload$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        c2304101F0r.getClass();
        C2304101F0r.LIZIZ(runnable);
    }

    public static void LIZIZ(final int i, final String str) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJJ() == 1 && btmSetting.LIZIZ().LIZJ().LJJJI().contains(Integer.valueOf(i))) {
            final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            final long jLJJJIL = jCurrentTimeMillis - btmSetting.LIZIZ().LIZJ().LJJJIL();
            C2304101F0r c2304101F0r = C2304101F0r.LJ;
            Runnable runnable = new Runnable() { // from class: X.1EyM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLJJJJ;
                    if (jLJJJIL >= C2302921EyN.LIZ) {
                        HashMap<Integer, Integer> map = C2302921EyN.LIZIZ;
                        Integer num = map.get(Integer.valueOf(i));
                        if (num != null) {
                            if (num.intValue() > 0) {
                                iLJJJJ = num.intValue();
                            } else {
                                return;
                            }
                        } else {
                            iLJJJJ = BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJJJ();
                        }
                        map.put(Integer.valueOf(i), Integer.valueOf(iLJJJJ - 1));
                        try {
                            Function3<Long, Long, String, Object> uploadALog = BtmHostDependManager.INSTANCE.getUploadALog();
                            if (uploadALog != null) {
                                uploadALog.invoke(Long.valueOf(jLJJJIL), Long.valueOf(jCurrentTimeMillis), str);
                            }
                            C2302921EyN.LIZ = jCurrentTimeMillis;
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.ALogUploader$upload$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            };
            c2304101F0r.getClass();
            C2304101F0r.LIZIZ(runnable);
        }
    }
}
