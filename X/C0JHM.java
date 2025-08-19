package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JHM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHM {
    public long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final ArrayList<String> LJFF;
    public final ArrayList<String> LJI;

    public final String LIZ(JSONObject jSONObject) {
        Iterator<String> it = this.LJI.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String strOptString = jSONObject.optString(next);
            if (!TextUtils.isEmpty(strOptString) && Pattern.matches("[0-9]+[.][0-9]*", strOptString)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next);
                sb.append('=');
                sb.append(strOptString);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }

    public C0JHM(BdpAppContext context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = 1000L;
        ArrayList<String> arrayList = new ArrayList<>();
        this.LJFF = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.LJI = arrayList2;
        SettingService settingService = (SettingService) context.getService(SettingService.class);
        String string = Settings.BDP_REQUEST_UNSAFE_PARAM.toString();
        Intrinsics.checkNotNullExpressionValue(string, "BDP_REQUEST_UNSAFE_PARAM.toString()");
        JSONObject sDKRootSetting = settingService.getSDKRootSetting(string);
        if (sDKRootSetting != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsafe params settings: ");
            sb.append(sDKRootSetting);
            BdpLogger.i("SecurityCore", StringBuilderCache.release(sb));
            if (sDKRootSetting.optInt(Settings.BdpRequestUnsafeParam.ENABLE.toString()) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.LIZJ = z;
            JSONArray jSONArrayOptJSONArray = sDKRootSetting.optJSONArray(Settings.BdpRequestUnsafeParam.UNSAFE_PARAMS.toString());
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList2.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            JSONArray jSONArrayOptJSONArray2 = sDKRootSetting.optJSONArray(Settings.BdpRequestUnsafeParam.ALLOW_URL_LIST.toString());
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList.add(jSONArrayOptJSONArray2.optString(i2));
                }
            }
            this.LIZIZ = sDKRootSetting.optLong(Settings.BdpRequestUnsafeParam.MAX_INTERVAL.toString());
        }
        this.LJ = (((AuthorizationService) context.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.LOCATION) && ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(context.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
    }
}
