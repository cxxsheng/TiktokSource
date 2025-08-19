package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.Set;

/* renamed from: X.0gOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1168100gOT extends InterfaceC1168110gOU {
    @Override // X.InterfaceC1168110gOU
    String LIZ(String str);

    @Override // X.InterfaceC1168110gOU
    boolean LIZIZ(SearchEnterParam searchEnterParam);

    void LIZJ(FragmentActivity fragmentActivity, String str, View view);

    int LIZLLL();

    boolean LJ(FragmentActivity fragmentActivity);

    C896070Yyo LJFF();

    String LJI();

    boolean LJII();

    boolean LJIIIIZZ();

    IntermediateSettingsHistory LJIIIZ();

    int LJIIJ();

    boolean LJIIJJI();

    boolean LJIIL();

    boolean LJIILIIL();

    boolean LJIILJJIL();

    int LJIILL();

    boolean LJIILLIIL();

    InterfaceC1168590gPG LJIIZILJ();

    Fragment LJIJ();

    String LJIJI();

    void LJIJJ();

    boolean LJIJJLI(SearchEnterParam searchEnterParam);

    FeedModel LJIL();

    Set<String> LJJ(Context context);

    String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam);

    void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup);

    Drawable LJJII(Context context);

    View LJJIII(int i, Context context);

    boolean LJJIIJ();

    SearchResultFragment LJJIIJZLJL();

    InterfaceC1169700gR3 LJJIIZ();

    Fragment getContainerFragment();
}
