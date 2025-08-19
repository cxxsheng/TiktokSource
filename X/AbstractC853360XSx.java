package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.syncmsg.BaseSyncMsgsManager$onReceiveSyncMsg$1;
import com.ss.android.ugc.aweme.homepage.syncmsg.SyncMsgLocalDataHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* renamed from: X.0XSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC853360XSx implements InterfaceC852610XQa {
    public final HashSet<C0XT1> LIZ;
    public final SyncMsgLocalDataHelper LIZIZ;
    public final List<C0XT0> LIZJ;
    public final Object LIZLLL;

    public abstract String LJII();

    @Override // X.InterfaceC852610XQa
    public final void LIZLLL(final C0XT1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0XSz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.remove(handler);
            }
        });
    }

    public AbstractC853360XSx(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = new HashSet<>();
        this.LIZIZ = new SyncMsgLocalDataHelper(repoName);
        this.LIZJ = new ArrayList();
        this.LIZLLL = new Object();
    }

    public final boolean LJIIJ(C852660XQf c852660XQf) {
        String strLIZ = this.LIZIZ.LIZ(c852660XQf.LIZIZ(), c852660XQf.LIZLLL());
        if (TextUtils.isEmpty(strLIZ)) {
            return true;
        }
        try {
            long jOptLong = new JSONObject(strLIZ).optLong("version");
            if (jOptLong <= 0) {
                C1AS5 c1as5 = C1AS5.LIZIZ;
                String strLJII = LJII();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("newMsgVersionValid, localVersion:");
                sb.append(jOptLong);
                sb.append(" <= 0. cmd:");
                sb.append(c852660XQf.LIZIZ());
                sb.append(" res:");
                sb.append(c852660XQf.LIZLLL());
                c1as5.LJIIIIZZ(strLJII, StringBuilderCache.release(sb));
            }
            if (c852660XQf.LJ() > jOptLong) {
                return true;
            }
            C1AS5 c1as52 = C1AS5.LIZIZ;
            String strLJII2 = LJII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("newMsgVersionValid failed, version invalid. cmd:");
            sb2.append(c852660XQf.LIZIZ());
            sb2.append(" res:");
            sb2.append(c852660XQf.LIZLLL());
            sb2.append(" localVersion:");
            sb2.append(jOptLong);
            sb2.append(" newMsgVersion:");
            sb2.append(c852660XQf.LJ());
            c1as52.LJIIIIZZ(strLJII2, StringBuilderCache.release(sb2));
            C853370XSy.LIZJ(false, 1005, c852660XQf, jOptLong);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.syn1.bas94", "nemsveval", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1AS5 c1as53 = C1AS5.LIZIZ;
                String strLJII3 = LJII();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("newMsgVersionValid error.cmd:");
                sb3.append(c852660XQf.LIZIZ());
                sb3.append(" res:");
                sb3.append(c852660XQf.LIZLLL());
                c1as53.LIZIZ(strLJII3, StringBuilderCache.release(sb3), thM1869exceptionOrNullimpl);
                C853370XSy.LIZJ(false, -1, c852660XQf, 0L);
            }
            return false;
        }
    }

    @Override // X.InterfaceC852610XQa
    public final void LJ(final LifecycleOwner lifecycleOwner, final C0XT1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0XSw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner2;
                if (this.LIZ.add(handler) && (lifecycleOwner2 = lifecycleOwner) != null) {
                    lifecycleOwner2.getLifecycle().addObserver(new LifecycleEventObserver(lifecycleOwner2, this, handler) { // from class: X.0XSv
                        public final LifecycleOwner a;
                        public final C0XT1 b;
                        public final /* synthetic */ AbstractC853360XSx c;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                                this.c.LIZLLL(this.b);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(lifecycleOwner2, "mOwner");
                            Intrinsics.checkNotNullParameter(mWrapped, "mWrapped");
                            this.c = abstractC853360XSx;
                            this.a = lifecycleOwner2;
                            this.b = mWrapped;
                        }
                    });
                }
            }
        });
    }

    @Override // X.InterfaceC852610XQa
    public final JSONObject LJI(int i, String res) {
        Intrinsics.checkNotNullParameter(res, "res");
        JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(i, res, true);
        if (jSONObjectLJIIIIZZ == null || jSONObjectLJIIIIZZ.optInt("act") != 1) {
            return null;
        }
        return jSONObjectLJIIIIZZ;
    }

    @Override // X.InterfaceC852610XQa
    public final void LIZJ(long j, List msgs) {
        Intrinsics.checkNotNullParameter(msgs, "msgs");
        if (msgs.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BaseSyncMsgsManager$onReceiveSyncMsg$1(this, msgs, j, null), 2, null);
    }

    @Override // X.InterfaceC852610XQa
    public final void LJFF(int i, long j, String res) {
        Intrinsics.checkNotNullParameter(res, "res");
        synchronized (this.LIZLLL) {
            JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(i, res, false);
            if (jSONObjectLJIIIIZZ != null) {
                if (jSONObjectLJIIIIZZ.optInt("act") == 2) {
                    C1AS5 c1as5 = C1AS5.LIZIZ;
                    String strLJII = LJII();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resetMsg, local has reset. cmd:");
                    sb.append(i);
                    sb.append("  res:");
                    sb.append(res);
                    c1as5.LIZLLL(strLJII, StringBuilderCache.release(sb));
                    return;
                }
                long jOptLong = jSONObjectLJIIIIZZ.optLong("version");
                if (j < jOptLong) {
                    C853370XSy.LIZ(1, j, i, jOptLong, res);
                    C1AS5 c1as52 = C1AS5.LIZIZ;
                    String strLJII2 = LJII();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("resetMsg failed. cmd:");
                    sb2.append(i);
                    sb2.append("  res:");
                    sb2.append(res);
                    sb2.append(" currentVersion:");
                    sb2.append(j);
                    sb2.append(" is smaller  localVersion:");
                    sb2.append(jOptLong);
                    c1as52.LIZLLL(strLJII2, StringBuilderCache.release(sb2));
                    return;
                }
                this.LIZIZ.LIZJ(i, res, jSONObjectLJIIIIZZ);
                C853370XSy.LIZ(0, j, i, jOptLong, res);
                C1AS5 c1as53 = C1AS5.LIZIZ;
                String strLJII3 = LJII();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("resetMsg success. cmd:");
                sb3.append(i);
                sb3.append("  res:");
                sb3.append(res);
                sb3.append("  currentVersion:");
                sb3.append(j);
                sb3.append(" localVersion:");
                sb3.append(jOptLong);
                c1as53.LIZLLL(strLJII3, StringBuilderCache.release(sb3));
            }
        }
    }

    public final JSONObject LJIIIIZZ(int i, String str, boolean z) {
        boolean z2;
        String strLIZ = this.LIZIZ.LIZ(i, str);
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(strLIZ);
                int iOptInt = jSONObject.optInt("cmd");
                String strOptString = jSONObject.optString("res");
                int iOptInt2 = jSONObject.optInt("act");
                long jOptLong = jSONObject.optLong("version");
                Intrinsics.checkNotNull(strOptString);
                int iLJIIIZ = LJIIIZ(iOptInt, iOptInt2, jOptLong, strOptString);
                if (z) {
                    if (iLJIIIZ == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C853370XSy.LIZIZ(iLJIIIZ, jOptLong, str, i, z2, iOptInt2);
                }
                if (iLJIIIZ == 0) {
                    return jSONObject;
                }
                C1AS5 c1as5 = C1AS5.LIZIZ;
                String strLJII = LJII();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLocalMsgData failed, cmd:");
                sb.append(i);
                sb.append(" res:");
                sb.append(str);
                sb.append(". localMsg act:");
                sb.append(iOptInt2);
                sb.append(" localMsgVersion:");
                sb.append(jOptLong);
                c1as5.LJIIIIZZ(strLJII, StringBuilderCache.release(sb));
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.syn1.bas94", "gmsd", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1AS5 c1as52 = C1AS5.LIZIZ;
                    String strLJII2 = LJII();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getMsgData, cmd:");
                    sb2.append(i);
                    sb2.append(", res:");
                    sb2.append(str);
                    c1as52.LIZIZ(strLJII2, StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
                    if (z) {
                        C853370XSy.LIZIZ(1007, 0L, str, i, false, 0);
                    }
                }
            }
        }
        return null;
    }

    public static int LJIIIZ(int i, int i2, long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return 1002;
        }
        if (i <= 0) {
            return 1001;
        }
        if (i2 <= 0) {
            return 1003;
        }
        if (j <= 0) {
            return 1004;
        }
        return 0;
    }
}
