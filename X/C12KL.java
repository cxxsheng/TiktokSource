package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.microgame.DouyinMicroGameService;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.microgame.IMicroGameService;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12KL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12KL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        IMicroGameService iMicroGameServiceLIZ;
        IMicroGameService.LIZ.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMicroGameService.class, false);
        if (serviceFromMap != null) {
            iMicroGameServiceLIZ = (IMicroGameService) serviceFromMap;
        } else {
            iMicroGameServiceLIZ = DouyinMicroGameService.LIZ();
        }
        if (iMicroGameServiceLIZ != null) {
            iMicroGameServiceLIZ.getScene();
            return "024001";
        }
        return "";
    }

    public static void LIZIZ(Context context, String schema, String location) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(location, "location");
        if (!C710302jC.LIZIZ()) {
            return;
        }
        String strLIZ = LIZ();
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom("chat");
        builder.position(location);
        builder.scene(strLIZ);
        MiniAppServiceProxy.inst().getService().openMiniApp(context, schema, builder.build());
    }
}
