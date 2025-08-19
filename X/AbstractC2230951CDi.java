package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1CDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2230951CDi implements IAdInterceptor {
    public final BdpAppContext LIZ;
    public GameAdModel LIZIZ;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final void onAdCreate(GameAdModel adModel) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        this.LIZIZ = adModel;
    }

    public AbstractC2230951CDi(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    public static boolean LIZJ(GameAdModel gameAdModel) {
        String str;
        if (gameAdModel != null) {
            str = gameAdModel.type;
        } else {
            str = null;
        }
        return Intrinsics.areEqual("hide", str);
    }

    public static boolean LIZLLL(GameAdModel gameAdModel) {
        String str;
        if (gameAdModel != null) {
            str = gameAdModel.type;
        } else {
            str = null;
        }
        return Intrinsics.areEqual("show", str);
    }

    public static void LIZIZ(GameAdModel adModel, AdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        adCallback.onSuccess();
    }

    public static void LJ(GameAdModel adModel, AdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        adCallback.onSuccess();
    }

    public static void LIZ(GameAdModel adModel, AdCallback adCallback, int i, int i2, String errorType, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (str == null || str.length() == 0) {
            str = "internal error";
        }
        if (i == 21000) {
            i = 1002;
            str = "The advertisement has triggered fallback, but fallback ad has shown too many times today";
        }
        adCallback.onFailure(i, i2, errorType, str);
        adModel.onAdError(i, i2, errorType, str);
    }
}
