package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ejb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104320ejb implements InterfaceC1104310eja {
    public static String LIZIZ(String str, Map map) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        if (map != null && !map.isEmpty()) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (Map.Entry entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
                }
                str = builderBuildUpon.build().toString();
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.co.ato2.ope62", "dec8sc", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("OpenSchemaAction", "Exception when decorate schema " + e);
            }
        }
        return str;
    }

    @Override // X.InterfaceC1104310eja
    public final void LIZ(IEventTask task, Map<String, ? extends Object> map) {
        String strLIZJ;
        C1104680ekB c1104680ekBLJI;
        Intrinsics.checkNotNullParameter(task, "task");
        C1104920ekZ mModel = task.getMModel();
        if (mModel != null && (c1104680ekBLJI = mModel.LJI()) != null) {
            strLIZJ = c1104680ekBLJI.LIZJ();
        } else {
            strLIZJ = null;
        }
        try {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(strLIZJ)) {
                String strLIZIZ = LIZIZ(new JSONObject(strLIZJ).optString("f_mole_schema", ""), map);
                if (loaderUtil.isNotNullOrEmpty(strLIZIZ)) {
                    ALog.i("OpenSchemaAction", "open schema " + strLIZIZ);
                    SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), strLIZIZ).open();
                    return;
                }
                ALog.i("OpenSchemaAction", "schema is null or empty");
                return;
            }
            ALog.i("OpenSchemaAction", "schema string is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.co.ato2.ope62", "htafin1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("OpenSchemaAction", "Exception when open schema " + e);
        }
    }
}
