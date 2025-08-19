package X;

import android.text.TextUtils;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.bytedance.vcloud.abrmodule.IABRModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0IKV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKV {
    public static boolean LJFF;
    public static C0IKV LJI;
    public int LIZ;
    public final Lock LIZIZ = new ReentrantLock();
    public final List<IABRModule> LIZJ = new ArrayList();
    public final Map<String, IABRModule> LJ = new HashMap();
    public final List<String> LIZLLL = new ArrayList();

    public static C0IKV LIZJ() {
        if (LJI == null) {
            synchronized (C0IKV.class) {
                if (LJI == null) {
                    LJI = new C0IKV();
                }
            }
        }
        return LJI;
    }

    public final IABRModule LIZ() {
        IABRModule defaultABRModule = null;
        if (!LJFF) {
            return null;
        }
        ((ReentrantLock) this.LIZIZ).lock();
        if (((ArrayList) this.LIZJ).size() > 0) {
            defaultABRModule = (IABRModule) ((ArrayList) this.LIZJ).remove(0);
        } else if (this.LIZ < 8) {
            defaultABRModule = new DefaultABRModule();
            this.LIZ++;
        } else if (((ArrayList) this.LIZLLL).size() >= 6) {
            defaultABRModule = (IABRModule) ((HashMap) this.LJ).remove(((ArrayList) this.LIZLLL).remove(0));
        }
        ((ReentrantLock) this.LIZIZ).unlock();
        return defaultABRModule;
    }

    public final void LIZLLL(IABRModule iABRModule) {
        ((ReentrantLock) this.LIZIZ).lock();
        iABRModule.stop();
        ((ArrayList) this.LIZJ).add(iABRModule);
        ((ReentrantLock) this.LIZIZ).unlock();
    }

    public final IABRModule LIZIZ(String str) {
        if (!LJFF || TextUtils.isEmpty(str)) {
            return null;
        }
        ((ReentrantLock) this.LIZIZ).lock();
        IABRModule iABRModule = (IABRModule) ((HashMap) this.LJ).remove(str);
        ((ArrayList) this.LIZLLL).remove(str);
        ((ReentrantLock) this.LIZIZ).unlock();
        return iABRModule;
    }
}
