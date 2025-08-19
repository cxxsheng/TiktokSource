package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import java.util.Map;

/* renamed from: X.1INs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2386531INs {
    boolean LIZ(String str, String str2, String str3);

    int LIZIZ();

    C1BVQ LIZJ(String str, String str2);

    void LIZLLL(String str, String str2);

    void LJ(String str, String str2);

    TabRouteConfig LJFF(String str, String str2);

    EventMapBuilder LJI();

    String LJII(String str, String str2);

    String LJIIIIZZ(String str, String str2);

    String LJIIIZ(String str, String str2);

    String LJIIJ(String str, String str2);

    int LJIIJJI(String str, String str2);

    Aweme LJIIL(int i, String str, String str2);

    String LJIILIIL(String str);

    int LJIILJJIL(String str, String str2);

    String LJIILL(String str);

    Map<String, Object> LJIILLIIL(String str);

    int LJIIZILJ(String str, String str2);

    Map<String, Object> LJIJ(Aweme aweme);

    String LJIJI(String str, String str2);

    int LJIJJ(String str, String str2);

    String LJIJJLI(String str, String str2);

    String LJIL(String str, String str2);

    int LJJ(String str);

    int LJJI(String str);

    Integer LJJIFFI(String str, String str2);

    Map<String, Object> LJJII(String str, String str2);

    long LJJIII(String str, String str2);

    String LJJIIJ(String str, String str2, String str3, boolean z);

    String LJJIIJZLJL(String str, String str2, boolean z);

    String LJJIIZ(String str);

    int LJJIIZI(String str, String str2);

    Map<String, Object> LJJIJ(Bundle bundle);

    String LJJIJIIJI(String str, String str2);

    int LJJIJIIJIL(String str);

    long LJJIJIL();

    String LJJIJL(String str);

    long LJJIJLIJ(String str);

    Map<String, String> getExtraMobParams(String str, MainPageMobEvent mainPageMobEvent, C1BKW c1bkw);

    Map<String, String> getExtraWhenTabStayTimeMob(String str, C1BKW c1bkw);
}
