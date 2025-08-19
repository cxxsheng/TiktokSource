package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import com.bytedance.android.ec.window.base.repository.vo.WindowAuthorReputationVO;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609660Nov {
    public static final /* synthetic */ int LJJ = 0;
    public String LIZ;
    public WindowCartEntryConfig LIZIZ;
    public String LIZJ;
    public Boolean LIZLLL;
    public WindowAuthorReputationVO LJ;
    public WindowV3LiveRoomVO LJFF;
    public ECUrlModel LJI;
    public Integer LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;
    public ECUrlModel LJIIL;
    public WindowFansClubInfo LJIILIIL;
    public String LJIILJJIL;
    public Map<String, String> LJIILLIIL;
    public List<C2246508kO> LJIIZILJ;
    public C610290Npw LJIJ;
    public List<C615860Nyv> LJIJI;
    public boolean LJIJJ;
    public C610040NpX LJIJJLI;
    public String LJIIJJI = "的橱窗";
    public Boolean LJIILL = Boolean.FALSE;
    public Map<String, ? extends List<String>> LJIL = MapsKt__MapsKt.emptyMap();

    public final boolean LIZ() {
        String str;
        Map<String, String> map = this.LJIILLIIL;
        if (map != null) {
            str = map.get("header_living_state_optimize");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }
}
