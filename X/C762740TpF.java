package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.android.rifle.container.RifleContainerActivity;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.main.MainActivity;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762740TpF {
    public static int LIZ;
    public static final HashMap<Integer, Class<? extends FragmentActivity>> LIZIZ = new HashMap<>();
    public static final HashMap<Class<? extends FragmentActivity>, Integer> LIZJ = new HashMap<>();

    static {
        C2317371Fga.LIZJ.getClass();
        LIZ(MainActivity.class);
        C2317371Fga.LIZJ.getClass();
        LIZ(BulletContainerActivity.class);
        C2317371Fga.LIZJ.getClass();
        LIZ(DetailActivity.class);
        C2317371Fga.LIZJ.getClass();
        LIZ(RifleContainerActivity.class);
    }

    public static void LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        HashMap<Class<? extends FragmentActivity>, Integer> map = LIZJ;
        if (map.containsKey(clazz)) {
            Integer num = map.get(clazz);
            if (num != null) {
                num.intValue();
                return;
            }
            return;
        }
        map.put(clazz, Integer.valueOf(LIZ));
        LIZIZ.put(Integer.valueOf(LIZ), clazz);
        LIZ++;
    }
}
