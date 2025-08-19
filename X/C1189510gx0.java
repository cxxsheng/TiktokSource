package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.search.guess.SearchGuessSseExp;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.sse.SseNetworkManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;

/* renamed from: X.0gx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189510gx0 implements InterfaceC1189660gxF {
    public static final C1189510gx0 LIZ;
    public static final long LIZIZ;
    public static final long LIZJ;
    public static SuggestWordResponse LIZLLL;
    public static String LJ;
    public static boolean LJFF;
    public static C1189620gxB LJI;
    public static String LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static long LJIILIIL;
    public static final List<InterfaceC1189650gxE> LJIILJJIL;
    public static SseNetworkManager LJIILL;
    public static JSONArray LJIILLIIL;
    public static SearchEnterParam LJIIZILJ;

    static {
        C1189510gx0 c1189510gx0 = new C1189510gx0();
        LIZ = c1189510gx0;
        long jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        long jLongValue2 = 60000;
        LIZJ = 60000L;
        LJI = new C1189620gxB();
        LJIIIIZZ = -1L;
        LJIIIZ = -1L;
        LJIIJ = -1L;
        LJIIJJI = -1L;
        LJIIL = -1L;
        LJIILIIL = -1L;
        LJIILJJIL = new ArrayList();
        Lazy lazy = SearchGuessSseExp.LIZIZ;
        Long lLIZIZ = ((C1189560gx5) lazy.getValue()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        }
        LIZIZ = jLongValue;
        Long lLIZ = ((C1189560gx5) lazy.getValue()).LIZ();
        if (lLIZ != null) {
            jLongValue2 = lLIZ.longValue();
        }
        LIZJ = jLongValue2;
        EventBusWrapper.register(c1189510gx0);
    }

    public static String LIZ(String str) {
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, LJII)) {
            return LJ;
        }
        return null;
    }

    @Subscribe(sticky = true)
    public final void onSearchHistoryChangedEvent(C1167180gMz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SearchEnterParam searchEnterParam = LJIIZILJ;
        if (searchEnterParam != null) {
            LJIILLIIL = SearchAdvanceNetRequestPresenter.LIZJ(searchEnterParam, false);
            C1181130gjU.LIZ("GuessSsePresenter", "更新历史词");
        }
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, SearchEnterParam enterParam) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        C1181130gjU.LIZ("GuessSsePresenter", "initConfig");
        LJIILL = new SseNetworkManager(lifecycleOwner, new C1189940gxh("/aweme/v1/search/inbox_prefetch_guess/", null, LIZIZ, 10));
        LJIIZILJ = enterParam;
        LJIILLIIL = SearchAdvanceNetRequestPresenter.LIZJ(enterParam, false);
        C1181130gjU.LIZ("GuessSsePresenter", "更新历史词");
    }
}
