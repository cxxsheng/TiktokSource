package X;

import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.uimodule.FamiliarFollowActionModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoButtonModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoButtonWaterFallModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoRelationTagWaterFallModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendUserFollowActionModule;
import com.ss.android.ugc.aweme.pineapple.FeedRedPacketModule;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.10s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC19423310s8 {
    C14JH LIZ();

    boolean LIZIZ(Aweme aweme, String str);

    boolean LIZJ();

    RecommendMateVideoButtonModule LIZLLL(String str);

    FeedRedPacketModule LJ(int i);

    void LJFF();

    void LJI(C19423410s9 c19423410s9);

    Map<String, String> LJII(Aweme aweme, String str);

    FamiliarFollowActionModule LJIIIIZZ(String str);

    RecommendUserFollowActionModule LJIIIZ();

    RecommendMateVideoRelationTagWaterFallModule LJIIJ();

    FamiliarFollowActionModule LJIIJJI();

    void LJIIL(String str, String str2);

    RecommendMateVideoButtonWaterFallModule LJIILIIL();

    boolean LJIILJJIL(C19423210s7 c19423210s7);

    C19ZY LJIILL();

    int LJIILLIIL(Aweme aweme, String str, Function0<Boolean> function0);

    void LJIIZILJ(String str, Aweme aweme, RenamedArrayMap<String, Object> renamedArrayMap);

    boolean LJIJ();

    Function0<Boolean> LJIJI(Fragment fragment, Aweme aweme);

    Map<String, Integer> LJIJJ();

    int LJIJJLI(C19423210s7 c19423210s7);

    Set<String> getFeedBottomGroupBarrageModeModuleNameSet();
}
