package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ipa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261790ipa {
    public static final C1261660ipN LIZ = new C1261660ipN();

    @JvmStatic
    public static final void LIZIZ() {
        Map<Integer, String> map;
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        LIZ(application);
        C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
        InterfaceC1262660iqz interfaceC1262660iqzLIZ = c1262610iqu.LIZ(1003);
        if (interfaceC1262660iqzLIZ != null && interfaceC1262660iqzLIZ.isOpen()) {
            return;
        }
        C1261800ipb c1261800ipb = c1262610iqu.LIZ;
        if (c1261800ipb != null && (map = c1261800ipb.LJI) != null) {
            C1261820ipd c1261820ipd = new C1261820ipd();
            c1261820ipd.LIZIZ();
            String json = GsonProtectorUtils.toJson(C1261760ipX.LIZ, c1261820ipd);
            Intrinsics.checkNotNullExpressionValue(json, "GsonUtil.getGson().toJson(this)");
            map.put(1003, json);
        }
        c1262610iqu.LJ();
    }

    @JvmStatic
    public static final synchronized void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
        if (c1262610iqu.LIZ == null) {
            String strLIZ = C468000IGt.LIZIZ(context).LIZ("build_timestamp", "0");
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            C1261800ipb c1261800ipb = new C1261800ipb(context, Long.parseLong(strLIZ));
            c1261800ipb.LJFF = C997103oM.LIZ.LJIIIIZZ;
            c1261800ipb.LIZJ = ToolUtils.isMainProcess(ApplicationHolder.getApplication());
            String curProcessName = ToolUtils.getCurProcessName(context);
            Intrinsics.checkNotNullExpressionValue(curProcessName, "getCurProcessName(...)");
            c1261800ipb.LIZLLL = curProcessName;
            c1261800ipb.LJ = AppContextManager.INSTANCE.getUpdateVersionCode();
            c1261800ipb.LJII = new Runnable() { // from class: X.0i7l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RigServiceImpl.LIZLLL().LIZ();
                }
            };
            c1261800ipb.LJIIIIZZ = new InterfaceC1261840ipf() { // from class: X.0ipc
                @Override // X.InterfaceC1261840ipf
                public void onEvent(String eventName, JSONObject params) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    RigServiceImpl.LIZLLL().reportEvent(eventName, params);
                }
            };
            c1261800ipb.LJIIJ = LIZ;
            c1262610iqu.LIZIZ(c1261800ipb);
        }
    }
}
