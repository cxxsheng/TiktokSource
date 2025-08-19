package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.tt.miniapp.base.path.DirType;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Iqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483540Iqz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext appContext, String type, Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type);
        jSONObject.put("errorMsg", StackUtil.getStackInfoFromThrowable(throwable, 1, 5));
        C486640Ivz.LIZJ(appContext, null, null, "mp_path_service_error", 1001, jSONObject);
    }

    public static void LIZIZ(BdpAppContext appContext, String path, DirType dirType) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dirType, "dirType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        jSONObject.put("dirType", dirType.getValue());
        jSONObject.put("stackTrace", StackUtil.getStackInfoFromThrowable(new Throwable(), 1, 5));
        C486640Ivz.LIZJ(appContext, null, null, "mp_path_service_error", 1002, jSONObject);
    }
}
