package X;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477560IhL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String errMsg, BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 2006);
        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
        C477550IhK c477550IhK2 = new C477550IhK();
        ((ArrayMap) c477550IhK2.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        C486640Ivz.LIZ(bdpAppContext, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
        AppBrandLogger.e("OpenDataUtil", errMsg);
    }
}
