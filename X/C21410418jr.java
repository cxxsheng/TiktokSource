package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21410418jr extends AbstractC1275190jBC implements IActivityLifeObserver {
    public static C21410418jr c;
    public final List<C21410318jq> a = new ArrayList();
    public boolean b;

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
    }

    @Override // X.AbstractC1275190jBC
    public final void dispatchBegin(String msg) {
        super.dispatchBegin(msg);
        if (this.b) {
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                C21410318jq c21410318jq = (C21410318jq) it.next();
                c21410318jq.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (c21410318jq.LJFF) {
                    try {
                        C21410518js c21410518js = c21410318jq.LIZJ;
                        if (c21410518js != null && MainThreadMonitor.LJJII.LIZIZ.LIZIZ()) {
                            c21410518js.LIZLLL = true;
                        }
                        C21410518js c21410518js2 = c21410318jq.LIZIZ;
                        c21410518js2.LIZ = AbstractC1285950jSY.LIZIZ;
                        c21410518js2.LIZIZ = msg;
                        c21410518js2.LIZJ = -1L;
                        c21410518js2.LIZLLL = false;
                        c21410518js2.LJ = false;
                        c21410518js2.LJFF = false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.cre25", "tra1beg", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        super.dispatchEnd(j, j2, j3, j4, z);
        if (this.b) {
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                C21410318jq c21410318jq = (C21410318jq) it.next();
                if (c21410318jq.LJFF) {
                    try {
                        C21410518js c21410518js = c21410318jq.LIZJ;
                        if (c21410518js != null) {
                            if (z) {
                                c21410518js.LJ = true;
                            }
                            if (c21410318jq.LIZLLL.size() > 20000) {
                                c21410318jq.LIZLLL.poll();
                            }
                            c21410318jq.LIZLLL.add(c21410518js);
                            c21410318jq.LIZJ = null;
                        }
                        C21410518js c21410518js2 = c21410318jq.LIZIZ;
                        long j5 = c21410518js2.LIZ;
                        if (j5 >= 0) {
                            long j6 = AbstractC1285950jSY.LIZIZ;
                            c21410518js2.LIZJ = j6;
                            if (j6 - j5 > c21410318jq.LJIIIIZZ) {
                                C21410518js c21410518js3 = new C21410518js(j5, c21410518js2.LIZIZ);
                                c21410518js3.LIZJ = j6;
                                c21410518js3.LJFF = c21410518js2.LJFF;
                                c21410518js3.LIZLLL = c21410518js2.LIZLLL;
                                c21410518js3.LJ = c21410518js2.LJ;
                                c21410318jq.LIZJ = c21410518js3;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.cre25", "tra1end", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
