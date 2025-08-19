package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1DsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273771DsS implements ByteXGenericLifecycleObserver {
    public volatile boolean a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public C2273791DsU j;
    public VideoRecordScene k;
    public Bundle l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f4752m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyView();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        if (this.f) {
            return;
        }
        this.h = false;
        if (this.g) {
            LIZIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        if (this.f) {
            return;
        }
        this.i = false;
        if (this.g) {
            LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (this.f) {
            return;
        }
        this.h = true;
        if (this.g && this.b) {
            LIZJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        if (this.f) {
            return;
        }
        this.i = true;
        if (this.g && this.b) {
            LIZLLL();
        }
    }

    public final void LIZ() {
        C2273791DsU c2273791DsU;
        VideoRecordScene videoRecordScene = this.k;
        if (videoRecordScene != null && (!this.c) && (c2273791DsU = this.j) != null) {
            try {
                if (!this.c) {
                    c2273791DsU.LIZIZ(videoRecordScene);
                    c2273791DsU.LIZ(this.l);
                    this.l = null;
                    this.c = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.vid13", "biwroosce", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment.LIZLLL(e, 2, null);
                Function0<Unit> function0 = this.f4752m;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void LIZIZ() {
        if (!this.d) {
            return;
        }
        this.d = false;
        try {
            C2273791DsU c2273791DsU = this.j;
            if (c2273791DsU != null) {
                c2273791DsU.d.LIZJ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.vid13", "scepau", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(e, 2, null);
            Function0<Unit> function0 = this.f4752m;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyView() {
        if (this.c) {
            try {
                C2273791DsU c2273791DsU = this.j;
                if (c2273791DsU != null) {
                    c2273791DsU.d.LIZIZ();
                    c2273791DsU.a.b = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.vid13", "odesv", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment.LIZLLL(e, 2, null);
                Function0<Unit> function0 = this.f4752m;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
        this.c = false;
        this.f4752m = null;
        this.k = null;
        this.j = null;
        this.l = null;
        this.a = false;
    }

    public final void LIZJ() {
        if (this.d) {
            return;
        }
        this.d = true;
        try {
            C2273791DsU c2273791DsU = this.j;
            if (c2273791DsU != null) {
                c2273791DsU.d.LIZLLL();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.vid13", "sceres3", "java/lang/IllegalStateException", ProfileManager.VERSION);
            if (this.d) {
                try {
                    C2273791DsU c2273791DsU2 = this.j;
                    if (c2273791DsU2 != null) {
                        c2273791DsU2.d.LIZJ();
                    }
                    C2273791DsU c2273791DsU3 = this.j;
                    if (c2273791DsU3 != null) {
                        c2273791DsU3.d.LIZLLL();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.cam1.vid13", "sceres3", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment.LIZLLL(e2, 2, null);
                    Function0<Unit> function0 = this.f4752m;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.cam1.vid13", "sceres3", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(e3, 2, null);
            Function0<Unit> function02 = this.f4752m;
            if (function02 != null) {
                function02.invoke();
            }
        }
    }

    public final void LIZLLL() {
        if (this.e) {
            return;
        }
        this.e = true;
        try {
            C2273791DsU c2273791DsU = this.j;
            if (c2273791DsU != null) {
                c2273791DsU.d.LJ();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.vid13", "scest", "java/lang/IllegalStateException", ProfileManager.VERSION);
            if (this.d) {
                this.d = false;
                try {
                    C2273791DsU c2273791DsU2 = this.j;
                    if (c2273791DsU2 != null) {
                        c2273791DsU2.d.LIZJ();
                    }
                    C2273791DsU c2273791DsU3 = this.j;
                    if (c2273791DsU3 != null) {
                        c2273791DsU3.d.LJFF();
                    }
                    C2273791DsU c2273791DsU4 = this.j;
                    if (c2273791DsU4 != null) {
                        c2273791DsU4.d.LJ();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.cam1.vid13", "scest", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment.LIZLLL(e2, 2, null);
                    Function0<Unit> function0 = this.f4752m;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.cam1.vid13", "scest", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(e3, 2, null);
            Function0<Unit> function02 = this.f4752m;
            if (function02 != null) {
                function02.invoke();
            }
        }
    }

    public final void LJ() {
        if (!this.e) {
            return;
        }
        this.e = false;
        try {
            C2273791DsU c2273791DsU = this.j;
            if (c2273791DsU != null) {
                c2273791DsU.d.LJFF();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.vid13", "scesto", "java/lang/IllegalStateException", ProfileManager.VERSION);
            if (this.d) {
                this.d = false;
                try {
                    C2273791DsU c2273791DsU2 = this.j;
                    if (c2273791DsU2 != null) {
                        c2273791DsU2.d.LIZJ();
                    }
                    C2273791DsU c2273791DsU3 = this.j;
                    if (c2273791DsU3 != null) {
                        c2273791DsU3.d.LJFF();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.cam1.vid13", "scesto", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment.LIZLLL(e2, 2, null);
                    Function0<Unit> function0 = this.f4752m;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.cam1.vid13", "scesto", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LIZLLL(e3, 2, null);
            Function0<Unit> function02 = this.f4752m;
            if (function02 != null) {
                function02.invoke();
            }
        }
    }

    public final void LJFF(boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint: ");
        sb.append(z);
        C1G59.LIZLLL(c1339120kqJ, "FileDownloader", StringBuilderCache.release(sb));
        if (z == this.g) {
            return;
        }
        this.g = z;
        if (this.g) {
            LIZ();
            if (!this.b) {
                onStart();
                onResume();
                this.b = true;
            }
            if (this.i) {
                LIZLLL();
            }
            if (this.h) {
                LIZJ();
                return;
            }
            return;
        }
        if (this.h) {
            LIZIZ();
        }
        if (!this.i) {
            return;
        }
        LJ();
    }
}
