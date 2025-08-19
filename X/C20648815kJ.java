package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.android.ug.expore.cleartips.CacheClearTipsView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20648815kJ {
    public static final C20648815kJ LIZ = new C20648815kJ();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final int LIZJ = 1;
    public static final int LIZLLL = -1;
    public static final int LJ = 2;
    public static final int LJFF = 3;
    public static int LJI = 0;

    public static void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        CrashlyticsWrapper.log(4, "StorageAppListener", content);
        Lazy lazy = DebugToastUtils.LIZ;
        DebugToastUtils.LIZ(content, "unInstall_debug_key");
    }

    public static void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJI != LIZJ) {
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            LIZ("is guest mode, return");
            return;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            LIZ("is teenMode, return");
            return;
        }
        if (AppMonitor.INSTANCE.getCurrentActivity() instanceof InterfaceC942810aX6) {
            LIZ("is SplashAdActivity, return");
            return;
        }
        if (C1107090eo4.LIZ() == null) {
            return;
        }
        if (CommonAdDataBaseUtils.LJJJ(aweme)) {
            LIZ("is AdAweme, return");
            return;
        }
        List<String> listLJFF = PopViewManager.LJFF();
        if (listLJFF != null && !listLJFF.isEmpty()) {
            LIZ("is other dialog showing, return");
            return;
        }
        if (C1677560teB.LIZ(aweme)) {
            LIZ("is in antiAddiction mode, return");
            return;
        }
        if (aweme.isAd()) {
            LIZ("is ad mode, return");
            return;
        }
        if (!C1116990f42.LJFF.LJ()) {
            LIZ("gecko UGExploreTask not finish, return");
            return;
        }
        CrashlyticsWrapper.log(3, "StorageAppListener", "goToShowStorageTipDialog");
        FragmentActivity fragmentActivityLIZ = C1107090eo4.LIZ();
        if (fragmentActivityLIZ == null) {
            return;
        }
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivityLIZ, fragmentActivityLIZ), CacheClearTipsView.CacheClearTipsTrigger.LIZ);
        LJI = LJ;
    }
}
