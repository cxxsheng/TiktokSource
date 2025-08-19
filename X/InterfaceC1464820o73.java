package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportDialog;
import com.bytedance.android.live.broadcastgame.opengame.test.OpenGameTestHelper;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.OpenPlatformFeatureIconBehavior;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior;
import com.bytedance.android.live.broadcastgame.view.InteractGameFeedbackDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0o73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1464820o73 {
    void LIZ(Context context, String str, C1464260o69 c1464260o69);

    OpenPlatformFeatureIconBehavior LIZIZ(C1463530o4y c1463530o4y, InterfaceC1462190o2o interfaceC1462190o2o);

    C1465000o7L LIZJ(InterfaceC639450Ovs interfaceC639450Ovs, Context context, DataCenter dataCenter, long j, ViewGroup viewGroup);

    ToolbarOpenPlatformBehavior LIZLLL(Context context, DataCenter dataCenter, Function2 function2, C078A c078a);

    C1465820o8f LJ();

    OpenGameTestHelper LJFF();

    C06QL LJI();

    AudiencePluginManager LJII(Context context, DataCenter dataCenter, long j, ViewGroup viewGroup);

    C06QE LJIIIIZZ();

    void addItemToDataCacheHelper(String str);

    void closeOpenPlatformGame(String str);

    String decryptUserInfo(String str);

    void deleteData(String str);

    List<Class<?>> getAllOpenPlatformActivity();

    void getOpenGameClient();

    void getXplayGlobalService();

    Disposable openCertificatePage(Context context, Function0<Unit> function0);

    void openOpenPlatformGame(String str, Map<String, ? extends Object> map);

    InteractGameFeedbackDialog openOuterGameFeedback(Context context, boolean z);

    OpenGameReportDialog openOuterGameReport(Context context, String str, String str2, String str3, boolean z);

    void preloadOpenPlatformGame(String str);

    Single<Boolean> showOpenGameAuthDialog(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y);
}
