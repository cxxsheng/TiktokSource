package X;

import android.app.Application;
import android.content.Context;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;

/* renamed from: X.0HCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441470HCs {
    public static volatile C441470HCs LIZJ;
    public final C441110HBi LIZ;
    public C441440HCp LIZIZ;

    public final synchronized C441440HCp LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new C441440HCp(this.LIZ.LJ("monitor_alive_config", ""));
        }
        return this.LIZIZ;
    }

    public C441470HCs(Context context) {
        this.LIZ = PushMultiProcessSharedProvider.getMultiprocessShared(context instanceof Application ? context : context.getApplicationContext());
    }

    public static C441470HCs LIZ(Context context) {
        if (LIZJ == null) {
            synchronized (C441470HCs.class) {
                if (LIZJ == null) {
                    LIZJ = new C441470HCs(context);
                }
            }
        }
        return LIZJ;
    }
}
