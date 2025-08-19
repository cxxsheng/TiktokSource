package X;

import android.app.Application;
import com.bytedance.platform.ka.KASoLoader;

/* renamed from: X.0HfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C450910HfS {
    public final Application LIZ;
    public final KASoLoader.SoLoader LIZIZ;
    public volatile boolean LIZJ;
    public String LIZLLL;

    public final void LIZIZ() {
        if (!this.LIZJ) {
            synchronized (this) {
                if (!this.LIZJ) {
                    this.LIZJ = this.LIZIZ.loadLibrary(this.LIZ, this.LIZLLL);
                }
            }
        }
    }

    public C450910HfS(Application application, C450870HfO c450870HfO) {
        this.LIZ = application;
        this.LIZIZ = c450870HfO;
    }
}
