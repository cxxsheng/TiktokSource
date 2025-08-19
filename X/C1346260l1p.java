package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS179S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346260l1p {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(POIModel poiModel, PoiBundle poiBundle, Context context) {
        String str;
        Intrinsics.checkNotNullParameter(poiModel, "poiModel");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            AccountProxyService.showLogin(context, "poi_page", "click_record");
            return;
        }
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("click_dao_dian_entrance");
        builder.shootEnterFrom("poi_page");
        builder.creationId(string);
        String str2 = null;
        if (poiBundle != null) {
            str = poiBundle.sticker;
            str2 = poiBundle.challengeId;
        } else {
            str = null;
        }
        builder.poiSticker(new PoiConfig(poiModel, str, str2));
        Hive hive = Hive.INSTANCE;
        String simpleName = C1346260l1p.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        hive.loadServiceByUser(IExternalService.class, simpleName, new ALambdaS179S1200000_9("PoiOpenShoot", context, builder, 1));
    }
}
