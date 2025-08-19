package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import java.util.List;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.1HIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2359741HIr {
    boolean LIZ(Bundle bundle, String str);

    void LIZIZ(Bundle bundle, JSONObject jSONObject, List<? extends Aweme> list);

    String LIZJ(TextExtraStruct textExtraStruct);

    boolean LIZLLL(Aweme aweme);

    void LJ(C1075790dza c1075790dza, Aweme aweme);

    BottomBarConfig LJFF(JSONObject jSONObject);

    InterfaceC890680Yq7 LJI();

    JSONObject LJII(C1172530gVc c1172530gVc);

    String LJIIIIZZ(Aweme aweme, TextExtraStruct textExtraStruct, String str);

    void LJIIIZ(Bundle bundle, Aweme aweme, ItemMobParam itemMobParam, BottomBarConfig bottomBarConfig);

    Object LJIIJ(FeedParam feedParam, Bundle bundle);

    Iterable<IFlowControlUIAlbum> LJIIJJI(Activity activity, Creation creation);

    void LJIIL(Aweme aweme, FeedParam feedParam, Function2<? super String, ? super String, ? extends Object> function2);

    boolean LJIILIIL(Bundle bundle);
}
