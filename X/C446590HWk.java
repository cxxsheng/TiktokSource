package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446590HWk implements C0HWW {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public Context LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final C0HYX LJFF = new Object() { // from class: X.0HYX
    };

    public final Context LIZ() {
        if (this.LIZLLL == null) {
            synchronized (this) {
                if (this.LIZLLL == null) {
                    this.LIZLLL = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
                }
            }
        }
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getDeviceId]mApplicationContext:");
        sb.append(LIZ());
        C0HTH.LIZ("BasicConfigService", StringBuilderCache.release(sb));
        return Utils.LIZJ(LIZ());
    }

    public final String LIZJ() {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mSelfAid;
                }
            }
        }
        return this.LIZ;
    }

    public final String LIZLLL() {
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            return this.LIZIZ;
        }
        if (LIZ() != null) {
            this.LIZIZ = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(LIZ()).LJJLIIIJLLLLLLLZ();
        }
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            return this.LIZIZ;
        }
        if (TextUtils.isEmpty(this.LIZIZ) && LIZ() != null) {
            this.LIZIZ = LIZ().getApplicationInfo().loadLabel(LIZ().getPackageManager()).toString();
        }
        return this.LIZIZ;
    }

    public final void LJ(C446690HWu c446690HWu) {
        Context contextLIZ = LIZ();
        String str = c446690HWu.LIZ;
        if ((contextLIZ == null || TextUtils.isEmpty(str) || TextUtils.equals(contextLIZ.getPackageName(), str)) && TextUtils.isEmpty(this.LIZIZ)) {
            this.LIZIZ = c446690HWu.LIZLLL;
            ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(LIZ()).LLJLL(this.LIZIZ);
        }
    }
}
