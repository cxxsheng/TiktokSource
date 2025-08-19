package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HZ9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZ9 extends C0HBJ<C0HZX> implements C0HZX {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C0HZS LJ;
    public final String LJFF;
    public final C447290HZc LJI;

    @Override // X.C0HZX
    public final String LIZ() {
        return this.LJFF;
    }

    @Override // X.C0HZX
    public final C0HZS LIZIZ() {
        return this.LJ;
    }

    @Override // X.C0HZX
    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C0HZX
    public final boolean isSupport() {
        if (!this.LIZLLL) {
            this.LIZJ = this.LJI.LIZ(this.LJ, this.LIZ);
            this.LIZLLL = true;
        }
        return this.LIZJ;
    }

    @Override // X.C0HBJ
    public final C0HZX create(Object[] objArr) {
        if (!StringUtils.isEmpty(this.LIZIZ)) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(this.LIZIZ).newInstance();
                if (objNewInstance instanceof C0HZS) {
                    this.LJ = (C0HZS) objNewInstance;
                }
                C0HZA.LIZIZ("PushManager", "load PushManagerImpl success: " + this.LIZIZ);
                return this;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushChannel", "c", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("PushManager", "load PushManagerImpl exception: " + this.LIZIZ + " exception is:" + th);
            }
        }
        return this;
    }

    public C0HZ9(int i, String str, String str2, C447290HZc c447290HZc) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LJFF = str2;
        this.LJI = c447290HZc;
    }
}
