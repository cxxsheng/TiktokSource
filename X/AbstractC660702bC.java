package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.02bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC660702bC {
    public final boolean LIZ;
    public final List<InterfaceC661302bI> LIZIZ = new LinkedList();
    public int LIZJ;

    public abstract Pair<C658702as, Boolean> LIZJ(int i, Choreographer choreographer);

    public abstract int LIZLLL();

    public boolean LJFF() {
        return true;
    }

    public abstract boolean LJI();

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("{");
        int iLIZLLL = LIZLLL();
        if (iLIZLLL != 1) {
            if (iLIZLLL != 2) {
                if (iLIZLLL != 3) {
                    str = "POLICY_UNKNOW";
                } else {
                    str = "POLICY_RH";
                }
            } else {
                str = "POLICY_R";
            }
        } else {
            str = "POLICY_H";
        }
        sb.append(str);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public AbstractC660702bC(boolean z) {
        this.LIZ = z;
    }

    public final C658702as LIZ(int i, final Choreographer choreographer) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return new C658702as(this, choreographer) { // from class: X.02ao
                public Object LJI;

                @Override // X.C658702as
                public final void LIZ() {
                    C631202Rn.LIZIZ(this.LIZJ, this.LJFF, this.LJI);
                    this.LJ = true;
                }

                @Override // X.C658702as
                public final boolean LIZIZ() {
                    Field fieldLIZIZ;
                    boolean z;
                    try {
                        fieldLIZIZ = C625802Pl.LIZIZ(this.LIZJ.getClass(), "mDisplayEventReceiver");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.qmi.vsync.inject.ReceiverInjector", "onPrepare", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LIZLLL = false;
                    }
                    if (fieldLIZIZ == null) {
                        this.LIZLLL = false;
                        return false;
                    }
                    Object objLJI = C625802Pl.LJI(fieldLIZIZ, this.LIZJ);
                    Pair<Method, Method> pairLIZLLL = LIZLLL(objLJI);
                    if (pairLIZLLL != null) {
                        this.LJFF = C631202Rn.LIZ(fieldLIZIZ);
                        Object objLJ = LJ(objLJI, pairLIZLLL);
                        this.LJI = objLJ;
                        if (objLJ != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LIZLLL = z;
                    }
                    return this.LIZLLL;
                }

                /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final android.util.Pair<java.lang.reflect.Method, java.lang.reflect.Method> LIZLLL(java.lang.Object r16) throws java.lang.SecurityException {
                    /*
                        Method dump skipped, instructions count: 268
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C658302ao.LIZLLL(java.lang.Object):android.util.Pair");
                }

                public final Object LJ(Object obj, Pair<Method, Method> pair) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ReceiverBridge").getDeclaredConstructor(Looper.class, Object.class, Pair.class, C658302ao.class).newInstance(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), obj, pair, this);
                }
            };
        }
        return new C658702as(this, choreographer) { // from class: X.02ap
            public HandlerC658802at LJI;

            @Override // X.C658702as
            public final void LIZ() {
                C631202Rn.LIZIZ(this.LIZJ, this.LJFF, this.LJI);
                this.LJ = true;
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [X.02at] */
            @Override // X.C658702as
            public final boolean LIZIZ() {
                Field fieldLIZIZ;
                try {
                    fieldLIZIZ = C625802Pl.LIZIZ(Choreographer.class, "mHandler");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.qmi.vsync.inject.HandlerInjector", "onPrepare", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL = false;
                }
                if (fieldLIZIZ == null) {
                    this.LIZLLL = false;
                    return false;
                }
                final Handler handler = (Handler) C625802Pl.LJI(fieldLIZIZ, this.LIZJ);
                if (handler != null && TextUtils.equals(handler.getClass().getName(), "android.view.Choreographer$FrameHandler")) {
                    Choreographer choreographer2 = this.LIZJ;
                    final Object objLJI = C625802Pl.LJI(C625802Pl.LIZIZ(choreographer2.getClass(), "mDisplayEventReceiver"), choreographer2);
                    if (objLJI == null) {
                        this.LIZLLL = false;
                        return false;
                    }
                    this.LJFF = C631202Rn.LIZ(C625802Pl.LIZIZ(Choreographer.class, "mHandler"));
                    final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    this.LJI = new Handler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, this, handler, objLJI) { // from class: X.02at
                        public final C658402ap LIZ;
                        public final Handler LIZIZ;
                        public final Object LIZJ;

                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            this.LIZIZ.handleMessage(message);
                        }

                        @Override // android.os.Handler
                        public final boolean sendMessageAtTime(Message message, long j) {
                            Object obj = this.LIZJ;
                            if (obj != null && message.getCallback() == obj) {
                                LIZJ(j, 0);
                                C658402ap c658402ap = this.LIZ;
                                Handler handler2 = this.LIZIZ;
                                c658402ap.LIZIZ.getClass();
                                C661402bJ c661402bJLIZ = C661402bJ.LIZ();
                                if (!((ArrayList) c661402bJLIZ.LJFF).isEmpty()) {
                                    Iterator it = ((ArrayList) c661402bJLIZ.LJFF).iterator();
                                    while (it.hasNext()) {
                                        if (((InterfaceC658902au) it.next()).LIZ(message, j, handler2)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                            return super.sendMessageAtTime(message, j);
                        }

                        {
                            this.LIZ = this;
                            this.LIZIZ = handler;
                            this.LIZJ = objLJI;
                        }
                    };
                    this.LIZLLL = true;
                    return this.LIZLLL;
                }
                this.LIZLLL = false;
                return false;
            }
        };
    }

    public final void LIZIZ(int i, C658702as c658702as) {
        boolean z;
        int i2;
        SystemClock.uptimeMillis();
        if (c658702as.LIZLLL && !c658702as.LJ) {
            c658702as.LIZ();
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        this.LIZJ = i2;
        LJ(i, 3, z);
    }

    public final void LJ(final int i, final int i2, final boolean z) {
        if (this.LIZIZ.isEmpty()) {
            return;
        }
        C661402bJ.LIZ().LIZ.postDelayed(new Runnable(i, i2, z) { // from class: X.02bH
            public final /* synthetic */ boolean b;

            {
                this.b = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC660702bC abstractC660702bC = this.a;
                boolean z2 = this.b;
                Iterator<InterfaceC661302bI> it = abstractC660702bC.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onResult(z2);
                }
                ((LinkedList) abstractC660702bC.LIZIZ).clear();
            }
        }, 0L);
    }
}
