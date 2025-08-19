package X;

import com.bytedance.bdp.appbase.chain.PuppetValue;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HBK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HBK {
    public static final HashMap<Object, C1HBM> LIZ = new HashMap<>();

    @JvmStatic
    public static final PuppetValue LIZ(int i, Object lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        HashMap<Object, C1HBM> map = LIZ;
        synchronized (map) {
            C1HBM c1hbm = map.get(lock);
            if (c1hbm == null) {
                return null;
            }
            if (!c1hbm.LIZIZ.removeFirstOccurrence(Integer.valueOf(i))) {
                return null;
            }
            PuppetValue<Object> puppetValuePollFirst = c1hbm.LIZJ.pollFirst();
            if (puppetValuePollFirst != null) {
                c1hbm.LIZIZ.addLast(Integer.valueOf(puppetValuePollFirst.LIZ.LIZ));
            }
            if (c1hbm.LIZIZ.size() == 0 && c1hbm.LIZJ.size() == 0) {
                map.remove(lock);
            }
            return puppetValuePollFirst;
        }
    }
}
