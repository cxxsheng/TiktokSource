package Y;

import X.C1014220cOH;
import X.C1BTA;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import java.lang.reflect.Method;
import java.util.Iterator;

/* loaded from: classes17.dex */
public class ARunnableS153S0000000_23 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() throws NoSuchMethodException, SecurityException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS153S0000000_23(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS153S0000000_23 aRunnableS153S0000000_23) {
        C1BTA.LIZIZ.LJFF("homepage_nearby", false, true);
    }

    public static final void run$0(ARunnableS153S0000000_23 aRunnableS153S0000000_23) throws NoSuchMethodException, SecurityException {
        try {
            Object objLIZ = C1014220cOH.LIZ(ApplicationHolder.getApplication().getResources());
            if (objLIZ != null) {
                Method declaredMethod = C1014220cOH.LJI;
                if (declaredMethod == null) {
                    declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.LongSparseArray").getDeclaredMethod("remove", Long.TYPE);
                    declaredMethod.setAccessible(true);
                    C1014220cOH.LJI = declaredMethod;
                }
                Iterator<Long> it = C1014220cOH.LJFF.keySet().iterator();
                while (it.hasNext()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objLIZ, new Object[]{Long.valueOf(it.next().longValue())});
                }
                C1014220cOH.LJFF.clear();
            }
        } catch (Exception unused) {
        }
    }
}
