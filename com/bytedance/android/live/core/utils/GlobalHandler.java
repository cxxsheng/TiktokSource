package com.bytedance.android.live.core.utils;

import X.AbstractC2351911GvC;
import X.C2351921GvD;
import X.C2351961GvH;
import X.HandlerC2267081Dhf;
import X.RunnableC2351951GvG;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.cmc.setting.CMCSettings;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;

/* loaded from: classes48.dex */
public class GlobalHandler {
    public static HandlerC2267081Dhf LIZ;
    public static C2351921GvD LIZIZ;

    public static boolean LIZ() {
        if (!CMCSettings.LIVE_CMC_CONFIG.getValue().LIZ || Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return false;
        }
        return true;
    }

    public static Handler LIZIZ() {
        if (LIZ == null) {
            synchronized (GlobalHandler.class) {
                if (LIZ == null) {
                    HandlerC2267081Dhf handlerC2267081Dhf = new HandlerC2267081Dhf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(handlerC2267081Dhf, "GlobalHandler_getMainHandler_sMainHandler");
                    HandlerC2267081Dhf handlerC2267081Dhf2 = handlerC2267081Dhf;
                    LIZ = handlerC2267081Dhf2;
                    LIZIZ = new C2351921GvD(handlerC2267081Dhf2);
                }
            }
        }
        return LIZ;
    }

    public static void LJFF(Runnable runnable) {
        LIZIZ().post(runnable);
    }

    public static void LIZJ(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        LIZIZ().postAtTime(runnable, 5L);
    }

    public static void LIZLLL(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        LIZIZ().postAtTime(runnable, 3L);
    }

    public static void LJ(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Message messageObtain = Message.obtain(LIZIZ(), runnable);
        ALogger.i("SlideTaskDelay", "setAsynchronous true");
        messageObtain.setAsynchronous(true);
        LIZIZ().sendMessageAtTime(messageObtain, 3L);
    }

    public static void cmcRestoreTasksAndResumeDispatch(String str) {
        int iIntValue;
        if (!TextUtils.isEmpty(str) && LIZ()) {
            LIZIZ();
            C2351921GvD c2351921GvD = LIZIZ;
            Integer num = c2351921GvD.LIZ.get(str);
            if (num != null && (iIntValue = num.intValue()) != -1) {
                AbstractC2351911GvC abstractC2351911GvC = c2351921GvD.LIZLLL;
                abstractC2351911GvC.LIZLLL.remove(Integer.valueOf(iIntValue));
                abstractC2351911GvC.LJ(iIntValue);
            }
        }
    }

    public static void cmcUnloadTasksAndPauseDispatch(String str) {
        if (!TextUtils.isEmpty(str) && LIZ()) {
            LIZIZ();
            C2351921GvD c2351921GvD = LIZIZ;
            int iLIZ = c2351921GvD.LIZ(str);
            if (iLIZ != -1) {
                AbstractC2351911GvC abstractC2351911GvC = c2351921GvD.LIZLLL;
                if (iLIZ == -1) {
                    abstractC2351911GvC.getClass();
                    return;
                }
                abstractC2351911GvC.LIZJ.getClass();
                QmiHandler.removeMessages2(abstractC2351911GvC.LIZ, iLIZ);
                abstractC2351911GvC.LIZJ.getClass();
                abstractC2351911GvC.LIZLLL.add(Integer.valueOf(iLIZ));
                abstractC2351911GvC.LJFF();
            }
        }
    }

    public static void cmcUnloadTasksAndReleaseDispatch(String str) {
        if (!TextUtils.isEmpty(str) && LIZ()) {
            LIZIZ();
            C2351921GvD c2351921GvD = LIZIZ;
            Integer numRemove = c2351921GvD.LIZ.remove(str);
            c2351921GvD.LIZJ.getClass();
            if (numRemove != null && numRemove.intValue() != -1) {
                C2351961GvH c2351961GvHRemove = c2351921GvD.LIZIZ.remove(numRemove);
                if (c2351961GvHRemove != null) {
                    ArrayList<RunnableC2351951GvG> arrayList = c2351961GvHRemove.LIZJ;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    c2351961GvHRemove.getClass();
                    c2351961GvHRemove.LIZ = -1;
                }
                AbstractC2351911GvC abstractC2351911GvC = c2351921GvD.LIZLLL;
                int iIntValue = numRemove.intValue();
                abstractC2351911GvC.LIZLLL.remove(Integer.valueOf(iIntValue));
                if (iIntValue != -1) {
                    abstractC2351911GvC.LIZJ.getClass();
                    QmiHandler.removeMessages2(abstractC2351911GvC.LIZ, iIntValue);
                    abstractC2351911GvC.LIZJ.getClass();
                    abstractC2351911GvC.LJFF();
                }
            }
        }
    }

    public static void insertFrontQueue(String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Handler handlerLIZIZ = LIZIZ();
        if (LIZ() && CMCSettings.LIVE_CMC_CONFIG.getValue().LIZIZ) {
            if (!LIZIZ.LIZIZ(5L, runnable, str)) {
                handlerLIZIZ.postAtTime(runnable, 5L);
                return;
            }
            return;
        }
        handlerLIZIZ.postAtTime(runnable, 5L);
    }

    public static void insertFrontQueueHighPriority(String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Handler handlerLIZIZ = LIZIZ();
        if (LIZ() && CMCSettings.LIVE_CMC_CONFIG.getValue().LIZIZ) {
            if (!LIZIZ.LIZIZ(3L, runnable, str)) {
                handlerLIZIZ.postAtTime(runnable, 3L);
                return;
            }
            return;
        }
        handlerLIZIZ.postAtTime(runnable, 3L);
    }

    public static void post(String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Handler handlerLIZIZ = LIZIZ();
        if (LIZ()) {
            if (!LIZIZ.LIZIZ(SystemClock.uptimeMillis(), runnable, str)) {
                handlerLIZIZ.post(runnable);
                return;
            }
            return;
        }
        handlerLIZIZ.post(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void removeCallbacks(java.lang.String r6, java.lang.Runnable r7) {
        /*
            if (r7 != 0) goto L3
            return
        L3:
            android.os.Handler r4 = LIZIZ()
            boolean r0 = LIZ()
            if (r0 == 0) goto L84
            X.1GvD r5 = com.bytedance.android.live.core.utils.GlobalHandler.LIZIZ
            X.1GvL r0 = r5.LIZJ
            r0.getClass()
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r5.LIZ
            java.lang.Object r1 = r0.get(r6)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r0 = -1
            if (r1 == 0) goto L80
            int r6 = r1.intValue()
            if (r6 == r0) goto L80
            java.util.HashMap<java.lang.Integer, X.1GvH> r1 = r5.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r1.get(r0)
            X.1GvH r0 = (X.C2351961GvH) r0
            if (r0 == 0) goto L7b
            X.1GvG r3 = r0.LIZ(r7)
            if (r3 != 0) goto L69
        L39:
            java.util.HashMap<java.lang.Integer, X.1GvH> r0 = r5.LIZIZ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 == r6) goto L43
            java.lang.Object r0 = r1.getValue()
            X.1GvH r0 = (X.C2351961GvH) r0
            if (r0 == 0) goto L43
            X.1GvG r3 = r0.LIZ(r7)
            if (r3 == 0) goto L43
        L69:
            X.1GvC r1 = r5.LIZLLL
            if (r3 == 0) goto L7d
            X.1GvL r0 = r1.LIZJ
            r0.getClass()
            android.os.Handler r0 = r1.LIZ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r3)
            r1.LIZLLL(r3)
            return
        L7b:
            r3 = 0
            goto L39
        L7d:
            r1.getClass()
        L80:
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r4, r7)
            return
        L84:
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r4, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.GlobalHandler.removeCallbacks(java.lang.String, java.lang.Runnable):void");
    }

    public static void postDelayed(String str, Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        Handler handlerLIZIZ = LIZIZ();
        if (LIZ()) {
            if (!LIZIZ.LIZIZ(SystemClock.uptimeMillis() + j, runnable, str)) {
                handlerLIZIZ.postDelayed(runnable, j);
                return;
            }
            return;
        }
        handlerLIZIZ.postDelayed(runnable, j);
    }
}
