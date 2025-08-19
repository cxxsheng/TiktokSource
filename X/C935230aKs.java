package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935230aKs {
    public C935340aL3 LIZ;
    public C935340aL3 LIZIZ;
    public final ConcurrentLinkedQueue<InterfaceC935240aKt> LIZJ = new ConcurrentLinkedQueue<>();
    public int LIZLLL = -2;
    public long LJ = System.currentTimeMillis();
    public int LJFF = -2;

    public final void LIZIZ(int i, int i2) {
        boolean z;
        if (i >= 3 && i2 <= 2 && i2 >= -1) {
            this.LJ = System.currentTimeMillis();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("THREAD: ");
        if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        ALogger.e("wujl", StringBuilderCache.release(sb));
        Iterator<InterfaceC935240aKt> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(i, i2);
        }
    }

    public static int LIZ(int i, int i2, String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        int iHashCode = resolution.hashCode();
        if (iHashCode != 3118) {
            if (iHashCode != 3324) {
                if (iHashCode != 3448) {
                    if (iHashCode != 3665) {
                        if (iHashCode != 115761) {
                            if (iHashCode != 3005871) {
                                if (iHashCode == 106009353 && resolution.equals("orgin")) {
                                    if (i >= 200) {
                                        if (i >= 600) {
                                            return 3;
                                        }
                                    } else {
                                        return 1;
                                    }
                                } else {
                                    return i2;
                                }
                            } else if (!resolution.equals("auto")) {
                                return i2;
                            }
                        } else {
                            if (!resolution.equals("uhd")) {
                                return i2;
                            }
                            if (i >= 400) {
                                if (i >= 900) {
                                    return 3;
                                }
                            } else {
                                return 1;
                            }
                        }
                    } else {
                        if (!resolution.equals("sd")) {
                            return i2;
                        }
                        if (i >= 300) {
                            if (i >= 600) {
                                return 3;
                            }
                        } else {
                            return 1;
                        }
                    }
                } else {
                    if (!resolution.equals("ld")) {
                        return i2;
                    }
                    if (i >= 300) {
                        if (i >= 500) {
                            return 3;
                        }
                    } else {
                        return 1;
                    }
                }
            } else {
                if (!resolution.equals("hd")) {
                    return i2;
                }
                if (i >= 300) {
                    if (i >= 700) {
                        return 3;
                    }
                } else {
                    return 1;
                }
            }
            return 2;
        }
        if (!resolution.equals("ao")) {
            return i2;
        }
        if (i >= 300) {
            if (i < 600) {
                return 2;
            }
            return 3;
        }
        return 1;
    }
}
