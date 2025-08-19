package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.1BN7, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1BN7 {
    void LIZ(Bundle bundle);

    Integer LIZIZ();

    @Deprecated(message = "已废弃，参见onEnter")
    void LIZLLL(String str, Map map);

    boolean LJ();

    void LJI(Bundle bundle, String str);

    Class<?> LJIIJ();

    @Deprecated(message = "已废弃，参见onLeave")
    void LJIILIIL(String str, Map map);

    void LJIILL(Bundle bundle);

    void LJIIZILJ();

    void LJIJ(Bundle bundle);

    void LJIL();

    void LJJ(Bundle bundle, String str);

    boolean LJJIFFI();

    void LJJIIJZLJL(C2207191BJy c2207191BJy);

    int LJJIJ();

    Map<String, String> LJJIJIIJI(C1BKW c1bkw);

    Map<String, String> LJLL(MainPageMobEvent mainPageMobEvent, C1BKW c1bkw);

    void LLLILZLLLI(String str, Map map);

    Fragment fragment();

    boolean isDarkMode();

    boolean l3();

    String tabId();

    String title();
}
