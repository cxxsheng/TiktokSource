package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.share.command.ShareCommandApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Maybe;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0es4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109570es4 {
    public static final ShareCommandApi LIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(ShareCommandApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (ShareCommandApi) objCreate;
    }

    public static Maybe LIZ(int i, String schema, String str, String str2, String str3, String str4, HashMap map) {
        String json;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (map == null) {
            json = null;
        } else {
            json = GsonUtil.toJson(map);
        }
        if (SettingsManager.getInstance().getIntValue("enable_share_command_new", 1) == 1 && i == 20) {
            return LIZ.getCommandWithField(schema, str, i, str2, str3, str4, json);
        }
        return LIZ.getCommand(schema, str, i, str2, str3, str4, json);
    }
}
