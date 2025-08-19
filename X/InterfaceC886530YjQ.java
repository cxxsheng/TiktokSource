package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0YjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC886530YjQ {
    boolean LIZ();

    ItemMobParam LJJJIL();

    boolean LJJJJ();

    FeedStructModel LJJJJI();

    boolean LJJJJIZL();

    InterfaceC886880Yjz LJJJJJ();

    AbstractC886750Yjm LJJJJJL();

    InterfaceC886490YjM LJJJJL();

    InterfaceC886910Yk2 LJJJJLI();

    SearchCardUiInfo LJJJJLL();

    Data LJJJJZ();

    RecyclerView LJJJJZI();

    int LJJJLIIL();

    String LJJJLL();

    InterfaceC886480YjL LJJJLZIJ();

    SearchResultParam LJJJZ();

    Integer LJJL();

    Map<String, String> LJJLI();

    List<FeedStructModel> LJJLIIIIJ();

    String LJJLIIIJ();

    InterfaceC886860Yjx LJJLIIIJILLIZJL();

    NextLiveData<C886180Yir> LJJLIIIJJI();

    InterfaceC887030YkE LJLJI();

    FragmentActivity getActivity();

    String getAlaSrc();

    Aweme getAweme();

    String getCardId();

    C887790YlS getCardInfo();

    PopularRecommendConfig getConfig();

    Context getContext();

    Object getData();

    Integer getDocType();

    Fragment getFragment();

    C0ZHL getModuleContext();

    C887370Ykm getParentView();

    int getPosition();

    String getSearchPosition();

    AwemeVideoType getVideoType();

    boolean isAd();

    boolean isAttached();
}
